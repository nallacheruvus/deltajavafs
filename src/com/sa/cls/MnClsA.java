package com.sa.cls;

import java.text.ListFormat;
import java.text.ListFormat.Style;
import java.text.ListFormat.Type;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;


public class MnClsA {

	public static void main(String[] args) {
		List<String> list=List.of("Missile","Interceptors","Ballistic Missile","Atomic war head","Inter continental ballistic missile");
		ListFormat form=ListFormat.getInstance(Locale.US, Type.STANDARD, Style.SHORT);
		System.out.println(form.format(list));
	}

	public static void methDe() {
		StringBuilder sb=new StringBuilder();
		sb.repeat("Ram", 3);
		sb.repeat(0x1f600,3);
		sb.repeat("Gopal", 5);
		System.out.println(sb);
	}

	public static void methDb() {
		List<String> li=Arrays.asList("First Event","Second Event","Third Event","Fourth Event","Fifth Event");
		ListIterator<String> revIter=li.listIterator(li.size());
		while(revIter.hasPrevious()) {
			System.out.println(revIter.previous());
		}
	}

	public static void methDa() {
		Deque<String> deque=new ArrayDeque<String>();
		deque.addFirst("My New JDK Code First");
		deque.addLast("My New JDK Code Last");
		String a=deque.getFirst();
		String b=deque.getLast();
		System.out.println(a+" "+b);
	}

}
