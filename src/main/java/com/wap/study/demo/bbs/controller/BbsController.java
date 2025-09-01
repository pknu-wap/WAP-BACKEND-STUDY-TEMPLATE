package com.wap.study.demo.bbs.controller;

import com.wap.study.demo.bbs.dto.BbsDto;
import com.wap.study.demo.bbs.service.BbsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BbsController {
    BbsService bbsService;

    public BbsController(BbsService bbsService) {
        this.bbsService = bbsService;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("articles", bbsService.getArticles());
        return "index";
    }

    @GetMapping("/write")
    public String write() {
        return "write";
    }

    @PostMapping("/write")
    public String writeArticle(BbsDto request) {
        bbsService.writeArticle();
        return "redirect:/";
    }
}
