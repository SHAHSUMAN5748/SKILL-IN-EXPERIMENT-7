package com.example;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public List<Course> getAll() {
        return courses;
    }

    public Course getById(int id) {
        return courses.stream().filter(c -> c.getCourseId()==id).findFirst().orElse(null);
    }

    public String add(Course c) {
        courses.add(c);
        return "Course added";
    }

    public String update(int id, Course c) {
        Course existing = getById(id);
        if(existing==null) return "Not Found";
        existing.setTitle(c.getTitle());
        existing.setDuration(c.getDuration());
        existing.setFee(c.getFee());
        return "Updated";
    }

    public String delete(int id) {
        Course c = getById(id);
        if(c==null) return "Not Found";
        courses.remove(c);
        return "Deleted";
    }

    public List<Course> search(String title) {
        List<Course> result = new ArrayList<>();
        for(Course c: courses){
            if(c.getTitle().toLowerCase().contains(title.toLowerCase())){
                result.add(c);
            }
        }
        return result;
    }
}
