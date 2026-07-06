package com.example.GetController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.RequestUser;
import com.example.GetService.ReadService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
public class GetMethod {


     
    private final ReadService readService;
  

    // public   GetService ServiceLayer ;s
    // public GetMethod(){
    //     System.out.println("CONTROLLER CREATED");
    //     // this.readService=readService;
    // }


    @GetMapping("/api/v1/user")
    public String getUser(@RequestParam(name="param") String param) {
        System.out.println("CONTROLLER CREATED hitted ");
        return readService.getUserDetails(param);
    

    
}

@GetMapping("/api/v1/details")
public String getMethodName(@RequestBody RequestUser details) {
    System.out.println(details.getAddress());
    return readService.printUserDetails(details);
}

@PostMapping("/api/v1/data")
public String addData(@RequestBody RequestUser data){

    readService.savingData(data);
    return "done";


}

@GetMapping("/api/v1/value/{id}")
public String getName(@PathVariable("id") long id){
    return readService.getName(id);
}



}
