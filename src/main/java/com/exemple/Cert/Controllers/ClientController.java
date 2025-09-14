package com.exemple.Cert.Controllers;

import com.exemple.Cert.Entites.Client;
import com.exemple.Cert.Services.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private IClientService clientService;


    @PostMapping
    public Client createClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }


    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client client) {
        return clientService.updateClient(id, client);
    }


    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }


    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }


    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }


    @GetMapping("/{id}/produits")
    public List<?> getProduitsByClient(@PathVariable Long id) {
        return clientService.getClientById(id).getProduits();
    }
}
