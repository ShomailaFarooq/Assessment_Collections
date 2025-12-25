package com.demo.service;

import com.demo.dao.Dao;
import com.demo.dao.MyFactory;

public class ServiceImpl implements Service {

	private Dao objectDao;
	
	public ServiceImpl(int factory) {
		objectDao = (Dao) MyFactory.getDao(factory);
		
	}

}
