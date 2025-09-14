package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Client;
import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    Client updateClient(Long id, Client client);
    void deleteClient(Long id);
    List<Client> getAllClients();
    Client getClientById(Long id);
}
