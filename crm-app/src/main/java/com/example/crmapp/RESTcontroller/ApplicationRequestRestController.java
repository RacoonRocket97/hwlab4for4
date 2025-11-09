package com.example.crmapp.RESTcontroller;

import com.example.crmapp.entity.ApplicationRequest;
import com.example.crmapp.service.RequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/requests")
public class ApplicationRequestRestController {

    private final RequestService requestService;

    @GetMapping
    public ResponseEntity<?> getAllRequests() {
        List<ApplicationRequest> requests = requestService.getAllRequests();

        if (requests.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(requests, HttpStatus.OK);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRequestById(@PathVariable Long id) {
        ApplicationRequest request = requestService.getRequestById(id);

        if (Objects.isNull(request)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return ResponseEntity.ok(request);
        }
    }

    @PostMapping
    public ResponseEntity<?> addRequest(@RequestBody ApplicationRequest request) {
        ApplicationRequest createdRequest = requestService.saveRequest(request);
        return new ResponseEntity<>(createdRequest, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRequest(@PathVariable Long id, @RequestBody ApplicationRequest request) {
        ApplicationRequest existingRequest = requestService.getRequestById(id);

        if (Objects.isNull(existingRequest)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        request.setId(id);
        ApplicationRequest updatedRequest = requestService.saveRequest(request);
        return ResponseEntity.ok(updatedRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRequest(@PathVariable Long id) {
        ApplicationRequest request = requestService.getRequestById(id);

        if (Objects.isNull(request)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        requestService.deleteRequest(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}