package com.demo.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import com.demo.beans.Pizza;


import com.demo.exceptions.NoPizzaFoundException;
import com.demo.exceptions.PizzaAlreadyExistsException;

public class HashMapClass //implements PizzaStore 
{
	private Map<String,Pizza> pizzaDataMap; //declare

	public HashMapClass() {
		 pizzaDataMap=new HashMap<String,Pizza>(); //initialize
		 Pizza pizza1 = new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200);
	     Pizza pizza2 = new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450);
	     Pizza pizza3 = new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380);
			pizzaDataMap.put(pizza1.getPizzaName(), pizza1); //key,object
			pizzaDataMap.put(pizza2.getPizzaName(), pizza2);
			pizzaDataMap.put(pizza3.getPizzaName(), pizza3);
	}
	
	//add find sort display delete
//ADD
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		if(this.pizzaDataMap.containsKey(e.getPizzaName()))
			throw new PizzaAlreadyExistsException();
		this.pizzaDataMap.put(e.getPizzaName(),e);
	}
	
//find
//return object
	//Function that returns a single pizza based on its name or throws exception indicating no pizza was found
		public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
			Pizza pizza = this.pizzaDataMap.get(pizzaName);
			if(pizza!=null)
				return pizza;
			throw new NoPizzaFoundException();
		}
		/*Set<String> keys = map.keySet();
		for(String p: keys) {
			if(p.equals(pizzaName)) {
				return map.get(p);
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	}*/
//return array
		public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
			List<Pizza> pizzaList = new ArrayList<Pizza>();
			Set<String> keys = this.pizzaDataMap.keySet();
			for(String key:keys)
			{
				Pizza pizza = this.pizzaDataMap.get(key);
				if(pizza.getSizeInCms() == size)
					pizzaList.add(pizza);
			}
			if(pizzaList.size()==0)
				throw new NoPizzaFoundException();
			return pizzaList.toArray(new Pizza[pizzaList.size()]);
		}
//RETURN LIST		
		public List<Pizza> findByName(String nm) throws NoPizzaFoundException {
		Set<String> keys=pizzaDataMap.keySet(); //keyset
		List<Pizza> slist=new ArrayList<>();//arraylist new
		for(String key:keys) {
			Pizza s=pizzaDataMap.get(key);
			if(s.getPizzaName().equals(nm)) {
				slist.add(s);
			}
			
		}
		if(slist.size()>0) {
			return slist;
		}
		throw new NoPizzaFoundException("not found");
	}
//SORTING IN HASHMAP ---TREE MAP
		public Map<String,Pizza> sortByName(){
			Map<String,Pizza> tm=new TreeMap<>(); //create tree map
			Set<Map.Entry<String,Pizza>> keys=pizzaDataMap.entrySet();//keyentryset
			for(Map.Entry<String,Pizza> entry:keys) {
				Pizza s=entry.getValue();
				tm.put(s.getPizzaName(),s);
			}
			return tm;
			
		}
	//DISPLAY MAP AS ARRAY
		public Pizza[] getAll() {
			Pizza[] re=new Pizza[pizzaDataMap.size()];
			Set<Map.Entry<String,Pizza>> keys=pizzaDataMap.entrySet();
			int i=0;
			for(Map.Entry<String,Pizza> entry:keys) {
				re[i]=entry.getValue();
				i++;}
			return re;
		}
	/*UPDATE
		public boolean updateById(int id, float m1, float m2, float m3) throws StudentNotFoundException {
			Pizza s=hm.get(id);
			if(s!=null) {
			s.setM1(m1);
			s.setM2(m2);
			s.setM3(m3);
			return true;
			}
			throw new StudentNotFoundException("not found");
			
		}
		//DELETE
		 * public boolean deleteById(int id) throws StudentNotFoundException {
		if(hm.remove(id)!=null) {
			return true;
		}
		throw new StudentNotFoundException("not found")
	}*/
}
