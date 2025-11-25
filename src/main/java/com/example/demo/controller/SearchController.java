package com.example.demo.controller;

import com.example.demo.model.SanPham;
import com.example.demo.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
public class SearchController {
    @Autowired
    private SanPhamService sanPhamService;

    @GetMapping("/search")
    public String TimKiemSanPham(@RequestParam String keyword, Model model) {
        List<SanPham> listSanPham = sanPhamService.TimKiemSanPham(keyword);
        model.addAttribute("list", listSanPham);
        return "home/search";
    }
}
