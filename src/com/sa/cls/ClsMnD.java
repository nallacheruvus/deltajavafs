package com.sa.cls;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface Calc {
	int addNums(int a, int b);
}

public class ClsMnD {
	public static void main(String[] args) throws IOException, ParseException {
		var val="MON";
		var res=switch(val) {
		case "MON","TUE","WED","THU","FRI":
			yield "Week day";
		case "SAT","SUN":
			yield "Week end";
			default:
				yield "Not a valid day";
		};
		
		System.out.println("it is "+res);
		
	}

	public static void methGhbad() {
		String empDets="""
				Employee Details:
				-----------------	
				Employee Number:%d
				Employee Name:%s
				Employee Salary:%.2f
				Employee Address:%s
				""";
		System.out.println(empDets.formatted(112,"Satish N",25000.50,"New Delhi"));
	}

	public static void methDghab() {
		double mean=Stream.of(1,2,3,4,5,6,7,8,9,10)
				.collect(Collectors.teeing(Collectors.summingDouble(x->x),
				Collectors.counting(),
				(sum,count)->sum/count));
		System.out.println("Mean is "+mean);
		String j="     hai there";
		System.out.println(j.indent(-5));
		String jj=j.indent(-5).transform(n->n.toUpperCase());
		System.out.println(jj);
	}

	public static void methDhgba() throws ParseException {
		NumberFormat shortForm=NumberFormat
				.getCompactNumberInstance(new Locale("en","US"),NumberFormat.Style.SHORT);
		NumberFormat longForm=NumberFormat
				.getCompactNumberInstance(new Locale("en","US"),NumberFormat.Style.LONG);
		System.out.println(shortForm.format(1000));
		System.out.println(longForm.format(1000));
		System.out.println(longForm.parse("10 thousand"));
		System.out.println(shortForm.parse("1k"));
	}

	public static void methDgha() throws IOException {
		Path file1=Paths.get("c:\\","\\delhiofficefiles\\","firstfilea.txt");
		Path file2=Paths.get("c:\\","\\delhiofficefiles\\","secondfilea.txt");
		Files.writeString(file1, "First file content");
		Files.writeString(file2, "First file content");
		long val=Files.mismatch(file1, file2);
		System.out.println(val);
		if(val==-1L) {
			System.out.println("Files content matches with each other");
		}else {
			System.out.println("Files content doesnt match");
		}
	}

	public static void methDgb() throws IOException {
		var day = "";
		var dayType = "";
		try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
			System.out.println("Enter the day of the week ");
			day = br.readLine().toUpperCase();
			dayType = switch (day) {
			case "MON", "TUE", "WED", "THU", "FRI" -> day + "is a weekday";
			case "SAT", "SUN" -> day + "is a weekend";
			default -> day + "is an invalid day";
			};
			System.out.println(dayType);
		}
	}

	public static void methDha() {
		var i = 10;
		var res = switch (i) {
		case 5 -> "Five";
		case 10 -> "Ten";
		case 20 -> "Twenty";
		default -> throw new IllegalStateException();
		};
		System.out.println(res);
	}

	public static void methDg() {
		Function<Integer, String> funa = (var a) -> {
			return a + "100";
		};
		System.out.println(funa.apply(10));
		Calc c = (var a, var b) -> a + b;
	}

	public static void methDf() {
		String stra = new String(
				"There was time when water was pure\n water was supporting life\n water was the back bone of the country's economy\n but now\nwe have water wars");
		Stream<String> s = stra.lines();
		List<String> li = s.collect(Collectors.toList());
		li.stream().forEach(System.out::println);
	}

	public static void methDe() {
		StringBuilder sb = new StringBuilder();
		sb.repeat(0x1f605, 5);
		System.out.println(sb);
	}

	public static void methDc() {
		String str = "There we go we need to find a way out now its too dark";
		String[] arr = str.splitWithDelimiters(" ", 5);
		Arrays.asList(arr).stream().forEach(System.out::println);
	}

	public static void methDb() throws MalformedURLException {
		URL url = new URL("http://www.google.com");
		var urla = URI.create("http://www.google.com");
		System.out.println(urla);
	}

	public static void methDa() {
		LocalDate now = LocalDate.now();
		DateTimeFormatter f = DateTimeFormatter.ofPattern("y:MM:dd");
		System.out.println(f.withLocale(Locale.US).format(now));
		System.out.println(f.withLocale(Locale.GERMANY).format(now));
		System.out.println(f.withLocale(Locale.JAPAN).format(now));
	}
}
