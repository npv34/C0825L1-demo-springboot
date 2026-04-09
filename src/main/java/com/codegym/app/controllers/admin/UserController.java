package com.codegym.app.controllers.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.codegym.app.dto.CreateUserDTO;
import com.codegym.app.dto.ResponUserList;
import com.codegym.app.dto.UserDTO;
import com.codegym.app.services.UserService;


@Controller
@RequestMapping("/admin/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String index(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        ResponUserList data = userService.findAll(page, size);
        model.addAttribute("users", data.getUsers());
        model.addAttribute("page", data.getPage());
        model.addAttribute("size", data.getSize());
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("totalElements", data.getTotalElements());
        return "admin/users/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("user", new CreateUserDTO());
        return "admin/users/create";
    }

    @PostMapping("/create")
    public String create(CreateUserDTO userDTO) {
        userService.create(userDTO);
        return "redirect:/admin/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        userService.deleteById(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword,
             Model model,
             @RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "5") int size) {
        ResponUserList data = userService.findUserByKeyword(keyword, page, size);
        model.addAttribute("users", data.getUsers());
        model.addAttribute("page", data.getPage());
        model.addAttribute("size", data.getSize());
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("totalElements", data.getTotalElements());
        model.addAttribute("keyword", keyword);
        return "admin/users/index";
    }
        
}
