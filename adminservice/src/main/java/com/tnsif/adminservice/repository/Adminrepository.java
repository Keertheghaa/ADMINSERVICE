package com.tnsif.adminservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.adminservice.entity.Admin;

public interface Adminrepository extends JpaRepository<Admin, Long> {
    Admin findByEmail(String email);
}