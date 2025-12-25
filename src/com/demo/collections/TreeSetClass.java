package com.demo.collections;

import java.util.Set;
import java.util.TreeSet;

import com.demo.beans.Pizza;
import com.demo.exceptions.NoPizzaFoundException;
import com.demo.exceptions.PizzaAlreadyExistsException;

public class TreeSetClass {
	 private Set<Pizza> pizzaSet;
	//Default constructor to create TreeSet of pizzas
			public TreeSetClass()
			{
				pizzaSet = new TreeSet<Pizza>();
				pizzaSet.add(new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200));
				pizzaSet.add(new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450));
				pizzaSet.add(new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380));
			}
	//ADD	
			//Function to add a new pizza in case it does not already exist
		
			public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
				if(!this.pizzaSet.add(e))
					throw new PizzaAlreadyExistsException();
			}
	//FIND 
	//RETURN OBJECT
			//Function that returns a single pizza based on its name or throws exception indicating no pizza was found
			
			public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
				for(Pizza pizza:this.pizzaSet)
				{
					if(pizza.getPizzaName().equalsIgnoreCase(pizzaName))
						return pizza;
				}
				throw new NoPizzaFoundException();
			}
	//RETURN ARRAY----TREESET----ARRAY
			//Function that returns pizzas based on their size or throws exception indicating no pizza was found
			
			public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
				Set<Pizza> pizzaDataSet = new TreeSet<Pizza>();
				for(Pizza pizza:this.pizzaSet)
				{
					if(pizza.getSizeInCms() == size)
						pizzaDataSet.add(pizza);
				}
				if(pizzaDataSet.size() == 0)
					throw new NoPizzaFoundException();
				return pizzaDataSet.toArray(new Pizza[pizzaDataSet.size()]);
			}
}
