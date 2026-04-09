package edu.missouristate.controller;

import edu.missouristate.model.Assignment;
import edu.missouristate.repository.AssignmentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AssignmentController {

    private final AssignmentRepository assignmentRepository;

    public AssignmentController(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping("/")
    public String showHomePage() {
        return "index";
    }

    @GetMapping("/assignments")
    public String showAssignments(Model model) {
        model.addAttribute("assignments", assignmentRepository.findAll());
        return "assignments";
    }

    @GetMapping("/assignments/form")
    public String showAssignmentForm(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            Assignment assignment = assignmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Assignment not found with ID: " + id));
            model.addAttribute("assignment", assignment);
            return "edit-assignment";
        } else {
            model.addAttribute("assignment", new Assignment());
            return "add-assignment";
        }
    }

    @PostMapping("/assignments/save")
    public String saveOrUpdateAssignment(@ModelAttribute Assignment assignment) {
        if (assignment.getId() == null) {
            System.out.println("Creating new assignment");
        } else {
            if (!assignmentRepository.existsById(assignment.getId())) {
                throw new IllegalArgumentException("Invalid assignment ID");
            }
            System.out.println("Updating assignment");
        }
        assignmentRepository.save(assignment);
        return "redirect:/assignments";
    }

    @GetMapping("/assignments/delete/{id}")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentRepository.deleteById(id);
        return "redirect:/assignments";
    }
}