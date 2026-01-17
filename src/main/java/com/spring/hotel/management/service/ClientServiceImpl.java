package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Client;
import com.spring.hotel.management.repository.ClientRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class ClientServiceImpl implements ClientService{

    private final ClientRepository clientRepository;

    public Client addClient(Client client){
       return clientRepository.save(client);
   }
}
