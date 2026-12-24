package org.itheima.uniapp.cotroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontroller {
    @RequestMapping("/hello")
    public String hello(){
        int a = 5;
        System.out.println(a);
        return "hello";
    }

    @RequestMapping("/welcome")
    public String welcome(){
        return "welcome to uniapp";
    }
}
