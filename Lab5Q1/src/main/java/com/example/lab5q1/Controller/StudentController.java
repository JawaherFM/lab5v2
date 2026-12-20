package com.example.lab5q1.Controller;

import com.example.lab5q1.Api.ApiResponse;
import com.example.lab5q1.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> studentArrayList = new ArrayList<>();

    // get
    @GetMapping("/get")
    public ArrayList<Student> getStudent(){
        return studentArrayList;
    }

    //post
    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student){
        studentArrayList.add(student);
        return new ApiResponse("new student added successfully");
    }

    // put update
    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index,@RequestBody Student student){
        studentArrayList.set(index,student);
        return new ApiResponse("Update Done successfully");
    }

    // delete
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        studentArrayList.remove(index);
        return new ApiResponse("Delete Done successfully");
    }


//    public ArrayList<Student> getHonorsCategory(){
//        ArrayList<Student> firstHonors = new ArrayList<>();
//        ArrayList<Student> secondHonors = new ArrayList<>();
//
//        for(Student s: studentArrayList){
//            if(s.getGpa() >= 4.75){
//                firstHonors.add(s);
//            }else if(s.getGpa() >= 4.25){
//                secondHonors.add(s);
//            }
//        }
//        return firstHonors;
//    }

    // Based on GPA, classify students into honors categories.
    @GetMapping("/get-honors/{gpa}")
    public ApiResponse getHonorsCategory(@PathVariable double gpa){

            if( gpa>= 4.75){
                return new ApiResponse("First Honors");
            }else if(gpa >= 4.25){
                return new ApiResponse("Second Honors");
            }else{
                return new ApiResponse("Student");
            }
    }

    // Display a group of students whose GPA is greater than the average
    //GPA.
    @GetMapping("/display")
    public ArrayList<Student> displayStudent(){
        double average = 0;
        ArrayList<Student> studentGreaterAverage = new ArrayList<>();

        for (Student s : studentArrayList){
            average = average + s.getGpa();
        }

        average =( average /studentArrayList.size() );

        for (Student s : studentArrayList){
            if(s.getGpa() > average ){
                studentGreaterAverage.add(s);
            }
        }
        return studentGreaterAverage;
    }


}
