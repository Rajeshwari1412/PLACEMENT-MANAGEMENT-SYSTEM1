
package com.tnsif.Placement.Management.System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Placement.Management.System.entity.Admin;
import com.tnsif.Placement.Management.System.Repository.AdminRepository;

@Service
public class Adminservice {

    @Autowired
    private AdminRepository repository;

    // Add Admin
    public Admin addAdmin(Admin admin) {
        return repository.save(admin);
    }

    // Get all Admins
    public List<Admin> getAllAdmins() {
        return repository.findAll();
    }

    // Get Admin by ID
    public Admin getAdminById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Admin
    public Admin updateAdmin(Long id, Admin admin) {

        Admin existing = getAdminById(id);

        if (existing == null) {
            return null;
        }

        existing.setName(admin.getName());
        existing.setPassword(admin.getPassword());

        return repository.save(existing);
    }

    // Delete Admin
    public void deleteAdmin(Long id) {
        repository.deleteById(id);
    }

    // Admin Login
    public boolean login(String name, String password) {

        return repository.findAll().stream()
                .anyMatch(admin ->
                    admin.getName().equals(name) &&
                    admin.getPassword().equals(password)
                );
    }
}
