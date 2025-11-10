package com.nvk.com.nvk.lesson3.service;

import com.nvk.com.nvk.lesson3.entity.Khoa;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class KhoaService {
    private List<Khoa> list = new ArrayList<>();

    public KhoaService() {
        list.addAll(Arrays.asList(
                new Khoa("KH01", "Công nghệ thông tin"),
                new Khoa("KH02", "Kế toán"),
                new Khoa("KH03", "Ngôn ngữ Anh"),
                new Khoa("KH04", "Marketing"),
                new Khoa("KH05", "Tài chính - Ngân hàng")
        ));
    }

    public List<Khoa> getAll() { return list; }
    public Khoa getById(String makh) {
        return list.stream().filter(x -> x.getMakh().equalsIgnoreCase(makh)).findFirst().orElse(null);
    }
    public Khoa add(Khoa khoa) { list.add(khoa); return khoa; }
    public Khoa update(String makh, Khoa khoa) {
        Khoa old = getById(makh);
        if (old == null) return null;
        old.setTenkh(khoa.getTenkh());
        return old;
    }
    public boolean delete(String makh) {
        Khoa khoa = getById(makh);
        return list.remove(khoa);
    }
}