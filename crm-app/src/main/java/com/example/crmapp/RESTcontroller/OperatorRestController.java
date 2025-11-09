package com.example.crmapp.RESTcontroller;

import com.example.crmapp.entity.ApplicationRequest;
import com.example.crmapp.entity.Operator;
import com.example.crmapp.repository.ApplicationRequestRepository;
import com.example.crmapp.repository.OperatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operators")
public class OperatorRestController {

    private final OperatorRepository operatorRepository;
    private final ApplicationRequestRepository requestRepository;

    @GetMapping
    public ResponseEntity<?> getAllOperators() {
        List<Operator> operators = operatorRepository.findAll();
        if (operators.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(operators, HttpStatus.OK);
        }
    }

    @PostMapping
    public ResponseEntity<?> addOperator(@RequestBody Operator operator) {
        Operator createdOperator = operatorRepository.save(operator);
        return new ResponseEntity<>(createdOperator, HttpStatus.CREATED);
    }

    @PutMapping("/{opId}/assign/{requestId}")
    public ResponseEntity<?> assignOperatorToRequest(
            @PathVariable Long opId,
            @PathVariable Long requestId) {

        Operator operator = operatorRepository.findById(opId).orElse(null);
        if (Objects.isNull(operator)) {
            return new ResponseEntity<>("Operator not found", HttpStatus.NOT_FOUND);
        }

        ApplicationRequest request = requestRepository.findById(requestId).orElse(null);
        if (Objects.isNull(request)) {
            return new ResponseEntity<>("Request not found", HttpStatus.NOT_FOUND);
        }

        List<Operator> operators = request.getOperators();
        if (operators == null) {
            operators = new ArrayList<>();
        }

        if (!operators.contains(operator)) {
            operators.add(operator);
            request.setOperators(operators);
            request.setHandled(true);

            ApplicationRequest updatedRequest = requestRepository.save(request);
            return ResponseEntity.ok(updatedRequest);
        } else {
            return new ResponseEntity<>("operator is already assigned to this request", HttpStatus.BAD_REQUEST);
        }
    }
}