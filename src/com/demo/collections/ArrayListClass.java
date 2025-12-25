package com.demo.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.demo.beans.Pizza;

import com.demo.comparators.NameComparator;

import com.demo.exceptions.NoPizzaFoundException;
import com.demo.exceptions.PizzaAlreadyExistsException;

public class ArrayListClass //implements PizzaStoreInterface
{
	private List<Pizza> pizzaList; //instance variable declaration
	

	//Default constructor to create ArrayList of pizzas
	public ArrayListClass()
	{
		pizzaList = new ArrayList<Pizza>(); //initialization
		//hard coded values 
		pizzaList.add(new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200));
		pizzaList.add(new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450));
		pizzaList.add(new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380));
	}
	
	//add  find sort display
	
//Function to ADD a new pizza in case it does not already exist
		
	//method 1
	public void addNewPizza1(Pizza e) throws PizzaAlreadyExistsException {
			for(Pizza pizza:pizzaList)
			{
				if(pizza.compareTo(e)==0)
					throw new PizzaAlreadyExistsException();
			}
			this.pizzaList.add(e);
		}
	//method 2
		public void addNewPizza2(Pizza e) throws PizzaAlreadyExistsException {
			if(pizzaList.contains(e))
				  throw new PizzaAlreadyExistsException("Pizza Already Exists!");
			pizzaList.add(e);
			//System.out.println("Added in Array List");
		}

		
//  FIND //INDEXING
		//RETURN TYPE OBJECT
		public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
			int position = this.pizzaList.indexOf(new Pizza(pizzaName));//INDEX OF THE PARAMETER
			if(position==-1)
				throw new NoPizzaFoundException();
			return this.pizzaList.get(position);//OBJECT AT THAT INDEX
		}
	//RETURN TYPE ARRAY
		public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
			List<Pizza> pizzaArray = new ArrayList<Pizza>(); //NEW LIST
			for(Pizza pizza:this.pizzaList)
			{
				if(pizza.getSizeInCms() == size)
					pizzaArray.add(pizza);
			}
			if(pizzaArray.size()==0)
				throw new NoPizzaFoundException();
			else
				return pizzaArray.toArray(new Pizza[pizzaArray.size()]);
		}
		//RETURN TYPE LIST
		public List<Pizza> findByName(String nm) throws NoPizzaFoundException {
			List<Pizza> slist1=new ArrayList<>();
			for(Pizza s:pizzaList) {
				if(s.getPizzaName().equals(nm)) {
					slist1.add(s);
				}
			}
			if(slist1.size()>0)
				  return slist1;
			throw new NoPizzaFoundException("Student not found by name");
			}
			
		
/*SORT on basis of some field compare
		public List<Pizza> sortByName() {
			//List<Pizza> copySlist=new ArrayList<>(100);
			Collections.sort(pizzaList,new NameComparator());
			return pizzaList;
			}
		

		
//DISPLAY
		for(Pizza p: pizzaList)   
		{System.out.println(p);}
		
// DELETE
 * public boolean deleteById(int id) throws StudentNotFoundException {
		if(slist.remove(new Student(id)))
			return true;
		throw new StudentNotFoundException("Student not found");
	}

//UPDATE 
	@Override
	public boolean updateById(int id, float m1, float m2, float m3) throws StudentNotFoundException {
		int pos=slist.indexOf(new Student(id));
		if(pos!=-1) {
			Student s=slist.get(pos);
			s.setM1(m1);
			s.setM2(m2);
			s.setM3(m3);
			return true;
			
		}
		throw new StudentNotFoundException("Student not found");
	}
*/
}
		

		

