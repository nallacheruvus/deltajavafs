package com.sa.cls;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ClsMnB {
	public static void main(String[] args) {
		ExecutorService executor=Executors.newSingleThreadExecutor();
		Callable<Integer> task=()->{
			System.out.println("Task started executing.....");
			TimeUnit.SECONDS.sleep(10);
			System.out.println("Task Finished");
			return 1234;
		};
		Future<Integer> future=executor.submit(task);
		try {
			Integer res=future.get();
			System.out.println("Future result is as follows :"+res);
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}finally {
			executor.shutdown();
		}
	}

	public static void methDa() {
		String tt="""
				This is text which is written in multiple lines
							And the formatting is maintained exactly as in the code
				""";
		System.out.println(tt);
		//Memory mapped files=MappedByteBuffer
	}
}
