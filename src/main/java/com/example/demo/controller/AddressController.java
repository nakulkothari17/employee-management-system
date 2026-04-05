package com.example.demo.controller;

import com.example.demo.dto.AddressDTO;
import com.example.demo.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<AddressDTO> getByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(addressService.getByEmployeeId(employeeId));
    }

    @PostMapping
    public ResponseEntity<AddressDTO> create(@RequestBody AddressDTO dto) {
        return ResponseEntity.ok(addressService.createAddress(dto));
    }

    @PutMapping("/employee/{employeeId}")
    public ResponseEntity<AddressDTO> update(@PathVariable Long employeeId,
                                              @RequestBody AddressDTO dto) {
        return ResponseEntity.ok(addressService.updateAddress(employeeId, dto));
    }

    @DeleteMapping("/employee/{employeeId}")
    public ResponseEntity<String> delete(@PathVariable Long employeeId) {
        addressService.deleteAddress(employeeId);
        return ResponseEntity.ok("Address deleted successfully");
    }
}