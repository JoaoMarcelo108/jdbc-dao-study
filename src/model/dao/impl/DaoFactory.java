package model.dao.impl;

import db.DB;
import model.dao.DepartmentDao;
import model.dao.SellerDao;

public class DaoFactory {
	
	private static SellerDao sellerDao;
	private static DepartmentDao departmentDao;
	
	public static SellerDao getSellerDaoJDBC() {
		if(sellerDao == null)
			sellerDao = new SellerDaoJDBC(DB.getConnection());
		return sellerDao;
	}
	
	public static DepartmentDao getDepartmentDaoJDBC() {
		if(departmentDao == null)
			departmentDao = new DepartmentDaoJDBC(DB.getConnection());
		return departmentDao;
	}
}
