package com.tnsif.adminservice.service;

import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.repository.Adminrepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class Adminservice {

    private final Adminrepository adminRepository;

    public Adminservice(Adminrepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public Admin getAdminById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }

    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
}