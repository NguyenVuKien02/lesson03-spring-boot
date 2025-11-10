package com.nvk.com.nvk.lesson3.Controller;

import com.nvk.com.nvk.lesson3.entity.Khoa;
import com.nvk.com.nvk.lesson3.service.KhoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/khoa")
public class KhoaController {

    @Autowired
    private KhoaService khoaService;

    @GetMapping
    public List<Khoa> getAll() { return khoaService.getAll(); }

    @GetMapping("/{makh}")
    public Khoa getById(@PathVariable String makh) { return khoaService.getById(makh); }

    @PostMapping
    public Khoa add(@RequestBody Khoa khoa) { return khoaService.add(khoa); }

    @PutMapping("/{makh}")
    public Khoa update(@PathVariable String makh, @RequestBody Khoa khoa) {
        return khoaService.update(makh, khoa);
    }

    @DeleteMapping("/{makh}")
    public boolean delete(@PathVariable String makh) { return khoaService.delete(makh); }
}
