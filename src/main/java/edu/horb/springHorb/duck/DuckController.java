package edu.horb.springHorb.duck;/*
  @author Bogdan
  @project springHorb
  @class DuckControllet
  @version 1.0.0
  @since 29.09.2025 - 21.09
*/


import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ducks")
public class DuckController {

    private final DuckService duckService;

    public DuckController(DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping
    public List<Duck> getDuck(){
        return duckService.getAll();
    }

    @GetMapping("/{id}")
    public Duck getOneDuck(@PathVariable String id){
        return duckService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable String id){
        duckService.deleteById(id);
    }

    @PostMapping
    public ResponseEntity<Duck> create(@RequestBody Duck duck) {
        Duck saved = duckService.createDuck(duck);
        return ResponseEntity.ok(saved);
    }

    @PutMapping
    public ResponseEntity<Duck> update(@RequestBody Duck duck){
        Duck existing = duckService.getById(duck.getId());
        if(existing == null) {
            return ResponseEntity.notFound().build();
        }

        // оновлюємо поля
        existing.setName(duck.getName());
        existing.setDescription(duck.getDescription());

        Duck updated = duckService.updateDuck(existing);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/admin")
    public String helloAdmin(){
        return "Hello Admin";
    }

    @GetMapping("/user")
    public String helloUser(){
        return "Hello User";
    }

    @GetMapping("/guest")
    public String helloUnknown(){
        return "Hello no-name";
    }

}
