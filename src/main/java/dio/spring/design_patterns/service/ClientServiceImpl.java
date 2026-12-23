package dio.spring.design_patterns.service;

import dio.spring.design_patterns.model.Client;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl implements ClientService{
    @Override
    public Iterable<Client> findAll() {
        return null;
    }

    @Override
    public Client FindById(Long id) {
        return null;
    }

    @Override
    public void create(Client client) {

    }

    @Override
    public void update(Client client) {

    }

    @Override
    public void delete(Client client) {

    }
}
