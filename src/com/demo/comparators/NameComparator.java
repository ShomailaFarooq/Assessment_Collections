package com.demo.comparators;

import java.util.Comparator;

import com.demo.beans.Pizza;


public class NameComparator implements Comparator<Pizza>{

	@Override
	public int compare(Pizza o1, Pizza o2) {
		return o1.getPizzaName().compareTo(o2.getPizzaName());
	}

}
/*
Comparable
Comparator
Predicate
Supplier
Consumer
Function
*/