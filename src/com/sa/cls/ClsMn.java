package com.sa.cls;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ClsMn {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		//async code
		//4
		try(ExecutorService myE=Executors.newVirtualThreadPerTaskExecutor()){
			Future<?> fut=myE.submit(()->{
				System.out.println("Virtual thread executed from executor service");
			});
			fut.get();
			System.out.println("Program execution completed!");
			
		}
	}

	public static void methCa() throws InterruptedException {
		//Stack Chunk Object
		Runnable task=()->{
				System.out.println("Hai from virt thread");
		};
		//1
		Thread.startVirtualThread(task);
		//2
		Thread.ofVirtual().start(task);
//		Thread.ofVirtual().unstarted(task);
		Thread.Builder builder=Thread.ofVirtual().name("My Thread");
		Runnable r=()->{
			System.out.println("Virtual thread running");
		};
		//3
		Thread t=builder.start(r);
		System.out.println("Thread "+t.getName()+" started");
		Thread.sleep(5000);
		t.join();
	}
}
