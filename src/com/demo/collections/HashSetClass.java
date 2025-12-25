package com.demo.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.demo.beans.Pizza;

import com.demo.exceptions.NoPizzaFoundException;
import com.demo.exceptions.PizzaAlreadyExistsException;

public class HashSetClass {
	 private Set<Pizza> pizzaSet;
	 
	 public HashSetClass() {
	 pizzaSet = new TreeSet<Pizza>();
		pizzaSet.add(new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200));
		pizzaSet.add(new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450));
		pizzaSet.add(new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380));
	 
	 }
	 //ADD
	 public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
			if(!this.pizzaSet.add(e))
				throw new PizzaAlreadyExistsException();
		}
	 //FIND 
	 //RETURN ARRAYLIST
	 public List<Pizza> findByName(String nm) throws NoPizzaFoundException {
			List<Pizza> slist=new ArrayList<>();
			for(Pizza s:pizzaSet) {
				if(s.getPizzaName().equals(nm)) {
					slist.add(s);
				}
			}
			return slist;
		}
	 //RETURN OBJECT
	 public Pizza findById(int size) throws NoPizzaFoundException {
			for(Pizza s:pizzaSet) {
				if(s.getSizeInCms()==size) {
					return s;
				}
			}
			throw new NoPizzaFoundException("Student not found");
		}
	 //sort 
	 public Set<Pizza> sortByName() {
			//TreeSet<Student> ts=new TreeSet<>(new NameComparator());
			TreeSet<Pizza> ts=new TreeSet<>();
			Iterator<Pizza> it=pizzaSet.iterator();
			while(it.hasNext()) {
				Pizza s=it.next();
				ts.add(s);
			}
			return ts;
		}
	 /*DELETE
	  * public boolean deleteById(int id) throws StudentNotFoundException {
		if(sset.remove(new Student(id))) {
			return true;
		}
		throw new StudentNotFoundException("student not found");
	}
//UPDATE
	@Override
	public boolean updateById(int id, float m1, float m2, float m3) throws StudentNotFoundException {
	
			Student s=findById(id);
			s.setM1(m1);
			s.setM2(m2);
			s.setM3(m3);
		    return true;
		
	}*/

}
