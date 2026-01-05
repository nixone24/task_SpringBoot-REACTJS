package asek.shongo.asekshongo.Controllers;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TaskController {

    @GetMapping("/list-task")
    public String listTask() {
        return "views/list-task";
    }
    
    @GetMapping("/add-task")
       public String addTask(){
        return "views/add-task";
       }
}
