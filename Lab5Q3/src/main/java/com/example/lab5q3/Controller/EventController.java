package com.example.lab5q3.Controller;


import com.example.lab5q3.Api.ApiResponse;
import com.example.lab5q3.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> eventArrayList = new ArrayList<>();


    // get
    @GetMapping("/get")
    public ArrayList<Event> getEvent(){
        return eventArrayList;
    }

    // post
    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event){
        eventArrayList.add(event);
        return new ApiResponse("Event Added successfully");
    }

    // put update
    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index,@RequestBody Event event){
        eventArrayList.set(index, event);
        return new ApiResponse("Update event successfully");
    }

    // delete
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        eventArrayList.remove(index);
        return new ApiResponse("Delete Done successfulle");
    }

    // Change capacity
    @PutMapping("/change-capacity/{index}/{capacity}")
    public ApiResponse changeCapacity(@PathVariable int index,@PathVariable int capacity){
        eventArrayList.get(index).setCapacity(capacity);
        return new ApiResponse("Capacity changed successfully");
    }

    // Search for a event by given id
    @GetMapping("/search-event/{id}")
    public Event searchEvent(@PathVariable String id){
        for(Event e  : eventArrayList){
            if(e.getId().equals(id)){
                return e;
            }
        }
        return null;
    }





}
