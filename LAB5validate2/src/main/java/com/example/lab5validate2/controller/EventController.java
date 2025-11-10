package com.example.lab5validate2.controller;

import com.example.lab5validate2.Api.ApiResponse;
import com.example.lab5validate2.moudle.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/events")
public class EventController {

    ArrayList<Event> eventsarr = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Event> getEvents(){
        return eventsarr;
    }
    @PostMapping("/add")
    public ResponseEntity<?> addevents(@RequestBody @Valid Event event , Errors error){
        if(error.hasErrors()){
            String meesage = error.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(meesage));
        }
        event.setStartdate(LocalDate.now());
        eventsarr.add(event);
        return  ResponseEntity.status(200).body(new ApiResponse("event add succfuly"));
    }
    @PutMapping("/update/{index}")
    public ResponseEntity<?> UpdateEvents(@PathVariable int index , @RequestBody @Valid Event event , Errors errors){
        if(errors.hasErrors()){
            String meesage =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(meesage));
        }
        event.setStartdate(LocalDate.now());
        eventsarr.set(index,event);
        return ResponseEntity.status(200).body(new ApiResponse("updated succfully"));
    }
    @DeleteMapping("/remove/{index}")
    public ResponseEntity<?> Removeevents(@PathVariable int index , Errors errors){
        if(errors.hasErrors()){
            String meesage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(meesage));
        }
        eventsarr.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("deleted succfully"));
    }
    @PutMapping("/capacity/{index}/{capacity}")
    public ResponseEntity<?> ChangeCapacity(@PathVariable int index , @PathVariable int capacity ,Errors errors){
        if(errors.hasErrors()){
            String meesage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(meesage));
        }
        eventsarr.get(index).setCapacity(capacity);
        return ResponseEntity.status(200).body("capacity changed");
    }
    @GetMapping("/findbyid/{index}")
    public Event findbyid(@PathVariable String index){
        for(Event e : eventsarr){
            if(e.getId().equals(index)){
                return e;
            }
        }
        return null;
    }



}