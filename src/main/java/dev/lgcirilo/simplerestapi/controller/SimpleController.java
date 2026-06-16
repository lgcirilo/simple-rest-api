package dev.lgcirilo.simplerestapi.controller;

import dev.lgcirilo.simplerestapi.SimpleService;
import dev.lgcirilo.simplerestapi.dto.MyObj;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class SimpleController {
    @GetMapping("test")
    public MyObj getTest() {
        MyObj obj = new MyObj();
        obj.setName(SimpleService.getRandomName());
        obj.setAge(SimpleService.getAge(75));
        return obj;
    }
}
