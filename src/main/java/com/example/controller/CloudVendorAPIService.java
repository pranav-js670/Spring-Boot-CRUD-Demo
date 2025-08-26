package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.CloudVendor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIService {

    CloudVendor cloudvendor;

    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(String vendorId) {
        return cloudvendor;
    }

    @PostMapping("/create")
    public String createCloudVendorDetails(@RequestBody CloudVendor cloudvendor) {
        System.out.println("Received Vendor: " + cloudvendor.getVendorName());
        this.cloudvendor = cloudvendor;
        String vendorId = cloudvendor.getVendorId();
        return "Cloud Vendor Details with ID " + vendorId + " successfully created!";
    }

    @PutMapping("/update")
    public String updateCloudVendorDetails(@RequestBody CloudVendor cloudvendor) {
        System.out.println("Vendor details received for updating: " + cloudvendor.getVendorId());
        this.cloudvendor = cloudvendor;
        String vendorId = cloudvendor.getVendorId();
        return "Cloud Vendor Details with ID " + vendorId + " updated successfully!";
    }

    @DeleteMapping("/delete")
    public String deleteCloudVendorDetails(@RequestBody CloudVendor cloudvendor) {
        System.out.println("Vendor details received for deletion: " + cloudvendor.getVendorId());
        this.cloudvendor = cloudvendor;
        String vendorId = cloudvendor.getVendorId();
        return "Cloud Vendor Details with ID " + vendorId + " deleted successfully";
    }

}
