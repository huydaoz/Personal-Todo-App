package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        model.addAttribute("todo", new Todo());
        return "todo-list";
    }

    @PostMapping("/add")
    public String createTodo(@Valid @ModelAttribute("todo") Todo todo,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todo-list";
        }
        todoRepository.save(todo);
        return "redirect:/";
    }
}