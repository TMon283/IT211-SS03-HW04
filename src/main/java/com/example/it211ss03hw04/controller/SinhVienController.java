package com.example.it211ss03hw04.controller;

import com.example.it211ss03hw04.entity.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getAllSinhVien() {
        return Arrays.asList(
                new SinhVien("SV001", "Hoàng Thái Minh", 8.5),
                new SinhVien("SV002", "Nguyễn Doanh Tuấn", 7.8),
                new SinhVien("SV003", "Lê Trung Chiến", 9.0)
        );
    }
}
