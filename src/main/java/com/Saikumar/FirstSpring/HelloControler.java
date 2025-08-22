//package com.Saikumar.FirstSpring;
//
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//// responsible for handling http request and return response in form of restful representation]
//
//public class HelloControler {
//    @GetMapping("/hello/{name}")
//    public HelloResponce hello(@PathVariable String name) { //use to dynamic elements in url
//        return new HelloResponce("Hello backEnd developer"+name);
//    }
//
//
//    @PostMapping("/hello")
//    public String hellos(@RequestBody String name){ //use postbox
//        return "Hello "+name+"!";
//    }
//}
