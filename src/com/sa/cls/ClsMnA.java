package com.sa.cls;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

public class ClsMnA {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		CompletableFuture<Integer> resFuture=CompletableFuture.supplyAsync(()->10/0).exceptionally(ex->0);
		System.out.println(resFuture.get());
	}

	public static void methCc() throws InterruptedException, ExecutionException {
		CompletableFuture<String> hFuture=CompletableFuture.supplyAsync(()->"Welcome to async coding in Java");
		CompletableFuture<String> fFuture=CompletableFuture.supplyAsync(()->"Welcome to async coding in Java new meth");
		CompletableFuture<String> nFuture=hFuture.thenCombine(fFuture, (m1,m2)->m1.toUpperCase()+" "+m2);
		System.out.println(nFuture.get());
	}

	public static void methCb() throws InterruptedException, ExecutionException {
		Supplier<String> t=()->{
			String str="";
			for (int i = 0; i < 100; i++) {
				str+="Log("+i+")="+Math.log(i)+";";
			}
			return str;
		};
		CompletableFuture<String> helloFuture=CompletableFuture.supplyAsync(t);
		System.out.println(helloFuture.get());
//		helloFuture.thenAccept(System.out::println);
	}

}
