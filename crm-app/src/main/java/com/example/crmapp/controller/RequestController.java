package com.example.crmapp.controller;

import com.example.crmapp.entity.ApplicationRequest;
import com.example.crmapp.entity.Course;
import com.example.crmapp.repository.CourseRepository;
import com.example.crmapp.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/requests")
public class RequestController {

    @Autowired
    private RequestService requestService;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping
    public String getAllRequests(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "index";
    }

    @GetMapping("/new")
    public String getNewRequests(Model model) {
        model.addAttribute("requests", requestService.getRequestsByStatus(false));
        return "new-requests";
    }

    @GetMapping("/handled")
    public String getHandledRequests(Model model) {
        model.addAttribute("requests", requestService.getRequestsByStatus(true));
        return "handled-requests";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("courses", courseRepository.findAll());
        return "add-request";
    }

    @PostMapping("/add")
    public String addRequest(@ModelAttribute ApplicationRequest request,
                             @RequestParam("courseId") Long courseId) {
        request.setHandled(false);
        Course course = courseRepository.findById(courseId).orElse(null);
        request.setCourse(course);
        requestService.saveRequest(request);
        return "redirect:/requests";
    }

    @GetMapping("/details/{id}")
    public String getRequestDetails(@PathVariable Long id, Model model) {
        ApplicationRequest request = requestService.getRequestById(id);
        if (request == null) {
            return "redirect:/requests";
        }
        model.addAttribute("request", request);
        model.addAttribute("operators", requestService.getAllOperators());
        return "request-details";
    }

    @PostMapping("/assign-operators")
    public String assignOperators(@RequestParam Long requestId,
                                  @RequestParam(required = false) List<Long> operatorIds) {
        requestService.assignOperators(requestId, operatorIds);
        return "redirect:/requests/details/" + requestId;
    }

    @PostMapping("/unassign/{id}")
    public String unassignOperators(@PathVariable Long id) {
        requestService.unassignOperators(id);
        return "redirect:/requests/details/" + id;
    }

    @PostMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        requestService.deleteRequest(id);
        return "redirect:/requests";
    }
}