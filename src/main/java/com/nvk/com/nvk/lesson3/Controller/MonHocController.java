package com.nvk.com.nvk.lesson3.Controller;

import com.nvk.com.nvk.lesson3.entity.MonHoc;
import com.nvk.com.nvk.lesson3.service.MonHocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/monhoc")
public class MonHocController {

    @Autowired
    private MonHocService monHocService;

    // Lấy toàn bộ danh sách môn học
    @GetMapping
    public List<MonHoc> getAll() {
        return monHocService.getAll();
    }

    // Lấy môn học theo mã
    @GetMapping("/{mamh}")
    public MonHoc getById(@PathVariable String mamh) {
        return monHocService.getById(mamh);
    }

    // Thêm môn học mới
    @PostMapping
    public MonHoc add(@RequestBody MonHoc monHoc) {
        return monHocService.add(monHoc);
    }

    // Cập nhật thông tin môn học
    @PutMapping("/{mamh}")
    public MonHoc update(@PathVariable String mamh, @RequestBody MonHoc monHoc) {
        return monHocService.update(mamh, monHoc);
    }

    // Xóa môn học
    @DeleteMapping("/{mamh}")
    public boolean delete(@PathVariable String mamh) {
        return monHocService.delete(mamh);
    }
}

