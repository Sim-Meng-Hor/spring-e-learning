package com.menghor.springelearning.features.course;

import com.menghor.springelearning.features.course.dto.CourseResponse;
import com.menghor.springelearning.features.course.dto.CreateCourseRequest;

public interface CourseService {

    // Create a new course
    CourseResponse createCourse(CreateCourseRequest createCourseRequest);

}
