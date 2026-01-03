package com.tka.may7;

public class CheckAge {
	void checkOldYoung(int age1, int age2) {
		if (age1 > age2) {
			System.out.println(age1 + "  is older");
		} else if (age2 > age1) {
			System.out.println(age2 + "  is older");
		} else {
			System.out.println(age2 + " and " + age2 + "  is of same age");
		}
	}

	void checkOlder(int jay, int viru, int basanti) {
		if (jay > viru && jay > basanti) {
			System.out.println(" Jay is older");
		} else if (viru > basanti && viru > jay) {
			System.out.println(" viru is older");
		} else if (basanti > jay && basanti > viru) {
			System.out.println("basanti is older");
		} else {
			System.out.println("they may be of same age");
	}
	}
		void checkYoungest(int jay, int viru, int basanti) {
			if (jay < viru && jay < basanti) {
				System.out.println(" Jay is youngest");
			} else if (viru <basanti && viru < jay) {
				System.out.println(" viru is youngest");
			} else if (basanti < jay && basanti < viru) {
				System.out.println("basanti is youngest");
			} else {
				System.out.println("they may be of same age");
		}
}
}
