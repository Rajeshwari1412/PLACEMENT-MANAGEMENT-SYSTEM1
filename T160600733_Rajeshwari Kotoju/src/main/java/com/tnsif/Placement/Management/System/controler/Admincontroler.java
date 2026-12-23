
package com.tnsif.Placement.Management.System.controler;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.Placement.Management.System.entity.Admin;
import com.tnsif.Placement.Management.System.service.Adminservice;

@RestController
@RequestMapping("/api/admin")
public class Admincontroler {

    private final Adminservice service;

    public Admincontroler(Adminservice service) {
        this.service = service;
    }

    // Insert Admin
    @PostMapping
    public Admin addAdmin(@RequestBody Admin admin) {
        return service.addAdmin(admin);
    }

    // Get all Admins
    @GetMapping
    public List<Admin> getAllAdmins() {
        return service.getAllAdmins();
    }

    // Get Admin by ID
    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable Long id) {
        return service.getAdminById(id);
    }

    // Update Admin
    @PutMapping("/{id}")
    public Admin updateAdmin(
            @PathVariable Long id,
            @RequestBody Admin admin) {

        return service.updateAdmin(id, admin);
    }

    // Delete Admin
    @DeleteMapping("/{id}")
    public String deleteAdmin(@PathVariable Long id) {

        Admin existing = service.getAdminById(id);

        if (existing == null) {
            return "Admin not found";
        }

        service.deleteAdmin(id);

        return "Admin deleted successfully";
    }

    // Admin Login
    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {

        boolean result = service.login(
                admin.getName(),
                admin.getPassword()
        );

        if (result) {
            return "Admin login successful";
        }

        return "Invalid username or password";
    }
}
