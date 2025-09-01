package com.ids.demo_project.services;

import com.ids.demo_project.repository.StatusRepository;
import com.ids.demo_project.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ApiService {

    private final TransactionRepository transactionRepository;
    private final StatusRepository statusRepository;

    public ApiService(TransactionRepository transactionRepository, StatusRepository statusRepository) {
        this.transactionRepository = transactionRepository;
        this.statusRepository = statusRepository;
    }

    public Map<String, Object> getAllData() {
        Map<String, Object> response = new HashMap<>();
        response.put("data", transactionRepository.findAll());
        response.put("status", statusRepository.findAll());
        return response;
    }
}
