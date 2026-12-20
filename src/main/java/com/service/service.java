package com.service;

import com.dao.dao;
import com.pojo.Student;

public class service {

//	public void insertData(Student std) throws Exception {
//		dao ss = new dao();
//		ss.insertData(std);
//	}
//
//}
//	public void updateData(Student std) throws Exception {
//
//        dao ss = new dao();
//        ss.updateData(std);
//
//    }
//}
	public void deleteData(int id) throws Exception {

        dao ss = new dao();
        ss.deleteData(id);

    }
}