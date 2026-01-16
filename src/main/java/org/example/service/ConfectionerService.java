package org.example.service;

import org.example.dao.ConfectionerDao;
import org.example.model.Confectioner;

import java.util.List;


public class ConfectionerService {
    
    private ConfectionerDao confectionerDao;


    public ConfectionerService() {
        this.confectionerDao = new ConfectionerDao();
    }
    

    public List<Confectioner> getAll() {
        return confectionerDao.findAll();
    }

    public Confectioner getById(Long id) {
        return confectionerDao.findById(id);
    }
}


