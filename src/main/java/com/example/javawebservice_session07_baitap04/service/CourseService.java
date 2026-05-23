package com.example.javawebservice_session07_baitap04.service;

import com.example.javawebservice_session07_baitap04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    public String getCourseDetail(Long courseId) {
        if (courseId == 99) {
            throw new ResourceNotFoundException("Không tìm thấy khóa học với ID: " + courseId);
        }
        return "Thông tin khóa học Java Web nâng cao";
    }
}