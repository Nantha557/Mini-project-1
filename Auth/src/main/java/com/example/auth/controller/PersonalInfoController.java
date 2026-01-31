package com.example.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.auth.model.PersonalInfo;
import com.example.auth.repository.PersonalInfoRepository;

@Controller
public class PersonalInfoController {

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @PostMapping("/personal-info")
    public String savePersonalInfo(@ModelAttribute PersonalInfo personalInfo, RedirectAttributes redirectAttrs) {
        personalInfoRepository.save(personalInfo);
        redirectAttrs.addAttribute("message", "Personal info saved!");
        redirectAttrs.addAttribute("type", "success");
        return "redirect:/personal-info.html";
    }
}