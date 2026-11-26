package com.example.lr4_springcrud.service;

import com.example.lr4_springcrud.entity.Client;
import com.example.lr4_springcrud.repository.ClientRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RESTService
{
  private final ClientRepository clientRepository;

  public RESTService(ClientRepository clientRepository) {
    this.clientRepository = clientRepository;
  }

  public List<Client> findAll() {
    return clientRepository.findAll();
  }

  public List<Client> searchByKeyword(String keyword) {
    return clientRepository.findByFullNameContainingIgnoreCase(keyword);
  }

  public List<Client> findAllSorted(String name) {
    return clientRepository.findAll(Sort.by(Sort.Direction.ASC, name));
  }

  public Client save(Client client) {
    return clientRepository.save(client);
  }

  public void deleteById(int id) {
    clientRepository.deleteById(id);
  }

  public Client findById(int id) {
    return clientRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid client Id: " + id));
  }
}
