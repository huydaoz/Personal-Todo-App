package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping
    public String index(Model model, HttpSession session) {
        if (session.getAttribute("ownerName") == null) {
            return "redirect:/";
        }
        model.addAttribute("todos", todoRepository.findAll());
        if (!model.containsAttribute("todo")) {
            model.addAttribute("todo", new Todo());
        }
        return "todo-list";
    }

    @PostMapping("/save")
    public String saveTodo(@Valid @ModelAttribute("todo") Todo todo,
                           BindingResult result,
                           Model model,
                           HttpSession session) {
        if (session.getAttribute("ownerName") == null) {
            return "redirect:/";
        }
        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todo-list";
        }
        todoRepository.save(todo);
        return "redirect:/todos";
    }

    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable("id") Long id, Model model, HttpSession session) {
        if (session.getAttribute("ownerName") == null) {
            return "redirect:/";
        }
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
        model.addAttribute("todo", todo);
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable("id") Long id, HttpSession session) {
        if (session.getAttribute("ownerName") == null) {
            return "redirect:/";
        }
        todoRepository.deleteById(id);
        return "redirect:/todos";
    }
}