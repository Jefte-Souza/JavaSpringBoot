package br.com.jefte.java_spring01.Users;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UserController {

    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "A primeira mensagem dessa rota.";
    }

}
