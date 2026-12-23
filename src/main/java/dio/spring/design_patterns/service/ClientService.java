package dio.spring.design_patterns.service;

import dio.spring.design_patterns.model.Client;

public interface ClientService {
    public Iterable<Client> findAll();
    public Client FindById(Long id);
    public void create(Client client);
    public void update(Client client);
    public void delete(Client client);


}
