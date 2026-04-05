package com.example.demo.service;

import com.example.demo.dto.AddressDTO;
import com.example.demo.entity.Address;
import com.example.demo.entity.Employee;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AddressRepository;
import com.example.demo.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    private AddressDTO toDTO(Address address) {
        AddressDTO dto = new AddressDTO();
        dto.setId(address.getId());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setProvince(address.getProvince());
        dto.setPostalCode(address.getPostalCode());
        dto.setEmployeeId(address.getEmployee().getId());
        return dto;
    }

    public AddressDTO getByEmployeeId(Long employeeId) {
        log.info("Fetching address for employee id: {}", employeeId);
        Address address = addressRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Address not found for employee id: " + employeeId));
        return toDTO(address);
    }

    public AddressDTO createAddress(AddressDTO dto) {
        log.info("Creating address for employee id: {}", dto.getEmployeeId());
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Employee not found with id: " + dto.getEmployeeId()));
        Address address = new Address();
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setProvince(dto.getProvince());
        address.setPostalCode(dto.getPostalCode());
        address.setEmployee(employee);
        return toDTO(addressRepository.save(address));
    }

    public AddressDTO updateAddress(Long employeeId, AddressDTO dto) {
        log.info("Updating address for employee id: {}", employeeId);
        Address address = addressRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Address not found for employee id: " + employeeId));
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setProvince(dto.getProvince());
        address.setPostalCode(dto.getPostalCode());
        return toDTO(addressRepository.save(address));
    }

    public void deleteAddress(Long employeeId) {
        log.warn("Deleting address for employee id: {}", employeeId);
        Address address = addressRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Address not found for employee id: " + employeeId));
        addressRepository.delete(address);
    }
}