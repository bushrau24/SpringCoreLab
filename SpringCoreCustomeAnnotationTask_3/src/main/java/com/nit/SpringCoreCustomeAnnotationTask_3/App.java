package com.nit.SpringCoreCustomeAnnotationTask_3;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "----- Course Details -----");
        
        Class<Course> course = Course.class;
        CourseInfo info = course.getAnnotation(CourseInfo.class);
        
        System.out.println("Course Name : "+info.courseName());
        System.out.println("Trainer : "+info.trainer());
        System.out.println("Durations : "+info.duration());
    }
}
