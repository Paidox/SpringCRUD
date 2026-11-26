package com.example.lr4_springcrud.controller;

import com.example.lr4_springcrud.entity.Client;
import com.example.lr4_springcrud.service.RESTService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
class Controller
{
  private final RESTService clientService;

  public Controller(RESTService  clientService) {
    this.clientService = clientService;
  }

  @GetMapping
  public ResponseEntity<List<Client>> mainPage() {
    return ResponseEntity.ok().body(clientService.findAll());
  }

  @GetMapping("/search")
  public ResponseEntity<List<Client>> search(@RequestParam("keyword") String keyword) {
    return ResponseEntity.ok().body(clientService.searchByKeyword(keyword));
  }

  @GetMapping("/clients/sort/{name}")
  public ResponseEntity<List<Client>> sortByName(@PathVariable("name") String name) {
    return ResponseEntity.ok().body(clientService.findAllSorted(name));
  }

  @PostMapping("/clients")
  public ResponseEntity<Client> saveClient(@RequestBody Client client) {
    clientService.save(client);
    return ResponseEntity.ok().body(client);
  }

  @DeleteMapping("/clients/delete/{id}")
  public ResponseEntity<Void> deleteClient(@PathVariable int id) {
    clientService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/clients/update/{id}")
  public ResponseEntity<Client> showFormForUpdate(@PathVariable("id") int id) {
    Client client = clientService.findById(id);
    return ResponseEntity.ok().body(client);
  }

}
