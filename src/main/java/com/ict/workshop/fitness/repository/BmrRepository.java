package com.ict.workshop.fitness.repository;

import com.ict.workshop.fitness.model.BmrRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface BmrRepository extends JpaRepository<BmrRecord, Integer> {
    // Spring จะเดาจากชื่อ Method แล้วสร้าง SQL: SELECT * FROM bmr_record WHERE gender = ? ให้
    List<BmrRecord> findByGender(String gender);

    // ค้นหาตามอายุที่มากกว่าที่ระบุุ
    List<BmrRecord> findByAgeGreaterThan(int age);
}
