package org.example.session10.controller;

import jakarta.validation.Valid;
import org.example.session10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> taskList = new ArrayList<>();

    public TaskController() {
        taskList.add(new TaskItem("TASK1", "Học Spring MVC", LocalDate.now().plusDays(7), "HIGH"));
        taskList.add(new TaskItem("TASK2", "Làm bài tập Java", LocalDate.now().plusDays(3), "MEDIUM"));
    }

    @GetMapping("/tasks")
    public String showTaskList(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showAddForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String addTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                          BindingResult bindingResult,
                          Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("taskItem", taskItem);
            return "task-form";
        }

        if (taskItem.getId() == null || taskItem.getId().trim().isEmpty()) {
            taskItem.setId("TASK" + (taskList.size() + 1));
        }

        taskList.add(taskItem);

        return "redirect:/tasks";
    }
}