package com.tka.jun18;

import java.util.function.Predicate;

public class PredicateTestMethod {

	public static void main(String[] args) {
	Predicate<String>checkSize=s->s.length()>5;
	System.out.println(checkSize.test("INSTAGRAM"));
	Predicate<String>checkInitial=s->s.startsWith("B");
	System.out.println(checkInitial.test("Blueberry"));

	}

}
