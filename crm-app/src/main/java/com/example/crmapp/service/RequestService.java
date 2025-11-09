package com.example.crmapp.service;

import com.example.crmapp.entity.ApplicationRequest;
import com.example.crmapp.entity.Operator;
import com.example.crmapp.repository.ApplicationRequestRepository;
import com.example.crmapp.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RequestService {

    @Autowired
    private ApplicationRequestRepository requestRepository;

    @Autowired
    private OperatorRepository operatorRepository;

    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<ApplicationRequest> getRequestsByStatus(boolean handled) {
        return requestRepository.findByHandled(handled);
    }

    @Transactional
    public ApplicationRequest getRequestById(Long id) {
        ApplicationRequest request = requestRepository.findById(id).orElse(null);
        if (request!=null){
            request.getOperators().size();
        }
        return request;
    }

    public ApplicationRequest saveRequest(ApplicationRequest request) {
        requestRepository.save(request);
        return request;
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }

    public List<Operator> getAllOperators() {
        return operatorRepository.findAll();
    }

    @Transactional
    public void assignOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest request = requestRepository.findById(requestId).orElse(null);
        if(request!=null){
            if(operatorIds != null && !operatorIds.isEmpty()){
                List<Operator> operators = operatorRepository.findAllById(operatorIds);
                request.setOperators(operators);
                request.setHandled(true);
            }else{
                request.setOperators(null);
                request.setHandled(true);
            }
            requestRepository.save(request);
        }

    }

    @Transactional
    public void unassignOperators(Long requestId) {
        ApplicationRequest request = requestRepository.findById(requestId).orElse(null);
        if(request!=null) {
            request.setOperators(null);
            request.setHandled(true);
            requestRepository.save(request);
        }

    }
}
