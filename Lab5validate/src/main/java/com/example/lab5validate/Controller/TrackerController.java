package com.example.lab5validate.Controller;


import com.example.lab5validate.API.APIResponse;
import com.example.lab5validate.moudle.Tracker;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/trackersystem")
public class TrackerController {

    public ArrayList<Tracker> tasksarr = new ArrayList<>();


    @GetMapping("/gettasks")
    public ArrayList<Tracker> gettasks() {

        return tasksarr;
    }

    @PostMapping("/addtask")
    public ResponseEntity<?> addtasks(@RequestBody @Valid Tracker task , Errors errors) {
        if(errors.hasErrors()){
            String meesage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new APIResponse(meesage));
        }
        tasksarr.add(task);
        return ResponseEntity.status(200).body(new APIResponse("add task secussfully"));

    }

    @PutMapping("/updatetask/{index}")
    public ResponseEntity<?> updatetask(@PathVariable int index, @RequestBody @Valid Tracker task , Errors errors) {
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new APIResponse(message));
        }
        tasksarr.set(index, task);
        return ResponseEntity.status(200).body(new APIResponse("update succfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deletetask(@PathVariable int index, Errors errors) {
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new APIResponse(message));
        }
        tasksarr.remove(index);
        return ResponseEntity.status(200).body("deleted succfully");
    }

    @PutMapping("/changestatus/{index}")
    public ResponseEntity<?> changestatus(@PathVariable int index,@RequestBody @Valid String status, Errors errors) {
        if(errors.hasErrors()){
            String meesage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new APIResponse(meesage));
        }
        tasksarr.get(index).setStatus(status);
        return ResponseEntity.status(200).body("change status succfully");

    }

    @GetMapping("/find-by-title/{title}")
    public Tracker findbytitle(@PathVariable String title) {

        for (Tracker t : tasksarr) {
            if (t.getTitle().equals(title)) {
                return t;
            }

        }
        return null;
    }

    @GetMapping("/findbycompany/{companyname}")
    public ArrayList<Tracker> allProjectByCompanyName(@PathVariable String companyname) {
        ArrayList<Tracker> allprojects = new ArrayList<>();
        for (Tracker t : tasksarr) {
            if (t.getCompanyname().equals(companyname)) {
                allprojects.add(t);
            }
        }
        return allprojects;

    }
}
