package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.TransactionDto.CustomerDto;
import com.homestay.reservation.entity.Customer;
import com.homestay.reservation.entity.User;
import com.homestay.reservation.exception.BadRequestException;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.CustomerRepository;
import com.homestay.reservation.repository.UserRepository;
import com.homestay.reservation.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<CustomerDto> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        return convertToDto(customer);
    }

    @Override
    public CustomerDto getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with email: " + email));
        return convertToDto(customer);
    }

    @Override
    @Transactional
    public CustomerDto createCustomer(CustomerDto customerDto) {
        if (customerRepository.findByEmail(customerDto.getEmail()).isPresent()) {
            throw new BadRequestException("Customer with email " + customerDto.getEmail() + " already exists!");
        }

        User user = null;
        if (customerDto.getUserId() != null) {
            user = userRepository.findById(customerDto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + customerDto.getUserId()));
        }

        Customer customer = convertToEntity(customerDto, user);
        Customer saved = customerRepository.save(customer);
        return convertToDto(saved);
    }

    @Override
    @Transactional
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

        // Check email uniqueness if email changed
        if (!customer.getEmail().equals(customerDto.getEmail()) &&
                customerRepository.findByEmail(customerDto.getEmail()).isPresent()) {
            throw new BadRequestException("Customer with email " + customerDto.getEmail() + " already exists!");
        }

        User user = null;
        if (customerDto.getUserId() != null) {
            user = userRepository.findById(customerDto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + customerDto.getUserId()));
        }

        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());
        customer.setAddress(customerDto.getAddress());
        customer.setGovernmentId(customerDto.getGovernmentId());
        customer.setEmergencyContact(customerDto.getEmergencyContact());
        customer.setUser(user);

        Customer updated = customerRepository.save(customer);
        return convertToDto(updated);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    private CustomerDto convertToDto(Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .governmentId(customer.getGovernmentId())
                .emergencyContact(customer.getEmergencyContact())
                .userId(customer.getUser() != null ? customer.getUser().getId() : null)
                .build();
    }

    private Customer convertToEntity(CustomerDto dto, User user) {
        return Customer.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .governmentId(dto.getGovernmentId())
                .emergencyContact(dto.getEmergencyContact())
                .user(user)
                .build();
    }
}
