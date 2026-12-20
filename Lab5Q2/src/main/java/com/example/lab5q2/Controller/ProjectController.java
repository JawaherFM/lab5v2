package com.example.lab5q2.Controller;

import com.example.lab5q2.Api.ApiResponse;
import com.example.lab5q2.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projectArrayList = new ArrayList<>();

    // get
    @GetMapping("/get")
    public ArrayList<Project> getProject(){
        return projectArrayList;
    }

    //post
    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project project){
        projectArrayList.add(project);
        return new ApiResponse("New Project added successfully");
    }

    // put update
    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index,@RequestBody Project project){
        projectArrayList.set(index,project);
        return new ApiResponse("Update Done successfully");
    }

    // delete
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index){
        projectArrayList.remove(index);
        return new ApiResponse("Delete Done successfully");
    }

    // Change the project status as done or not done
    @PutMapping("/change-status/{index}/{status}")
    public ApiResponse changeStatus(@PathVariable int index,@PathVariable boolean status){
        projectArrayList.get(index).setStatus(status);
        return new ApiResponse("Change Done successfully");
    }

    // Search for a project by given title
    @GetMapping("/search/{title}")
    public Project searchProject(@PathVariable String title){

        for(int i = 0 ; i<projectArrayList.size();i++){
            if(  projectArrayList.get(i).getTitle().equalsIgnoreCase(title) ){
                return projectArrayList.get(i);
            }
        }
        return null;
    }

    // Display All project for one company by companyName.
    @GetMapping("/display-project-company/{companyName}")
    public ArrayList<Project> displayProject(@PathVariable String companyName){
        ArrayList<Project> projects = new ArrayList<>();

        for(Project pro: projectArrayList){
            if(pro.getCompanyName().equalsIgnoreCase(companyName)){
                projects.add(pro);
            }
        }

        return projects;
    }


}
