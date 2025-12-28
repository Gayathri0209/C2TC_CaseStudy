package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.Admin;
import com.tns.onlineshopping.application.Repository;

import java.util.Collection;

public class AdminService {
    private final Repository repo;

    public AdminService(Repository repo) {
        this.repo = repo;
    }

    public boolean createAdmin(Admin a) {
        if (repo.getAdmins().containsKey(a.getUserId())) return false;
        repo.getAdmins().put(a.getUserId(), a);
        return true;
    }

    public Collection<Admin> listAdmins() {
        return repo.getAdmins().values();
    }
}
