package org.example.service;

import org.example.dao.CakeDao;
import org.example.model.Cake;

import java.util.List;


public class CakeService {
    
    private CakeDao cakeDao;

    public CakeService() {
        this.cakeDao = new CakeDao();
    }


    public List<Cake> getByConfectionerId(Long confectionerId) {
        return cakeDao.findByConfectionerId(confectionerId);
    }
}

