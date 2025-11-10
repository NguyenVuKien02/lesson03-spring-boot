package com.nvk.com.nvk.lesson3.service;

import com.nvk.com.nvk.lesson3.entity.MonHoc;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MonHocService {
    private List<MonHoc> list = new ArrayList<>();

    public MonHocService() {
        list.addAll(Arrays.asList(
                new MonHoc("MH01", "Lập trình Java", 45),
                new MonHoc("MH02", "Cơ sở dữ liệu", 60),
                new MonHoc("MH03", "Toán rời rạc", 45),
                new MonHoc("MH04", "Mạng máy tính", 50),
                new MonHoc("MH05", "Cấu trúc dữ liệu", 55)
        ));
    }

    // Lấy toàn bộ danh sách
    public List<MonHoc> getAll() {
        return list;
    }

    // Lấy môn học theo mã
    public MonHoc getById(String mamh) {
        return list.stream()
                .filter(x -> x.getMamh().equalsIgnoreCase(mamh))
                .findFirst()
                .orElse(null);
    }

    // Thêm môn học
    public MonHoc add(MonHoc monHoc) {
        list.add(monHoc);
        return monHoc;
    }

    // Cập nhật môn học
    public MonHoc update(String mamh, MonHoc monHoc) {
        MonHoc old = getById(mamh);
        if (old == null) return null;
        old.setTenmh(monHoc.getTenmh());
        old.setSotiet(monHoc.getSotiet());
        return old;
    }

    // Xóa môn học
    public boolean delete(String mamh) {
        MonHoc monHoc = getById(mamh);
        return list.remove(monHoc);
    }
}
