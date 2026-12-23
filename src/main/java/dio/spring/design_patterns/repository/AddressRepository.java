package dio.spring.design_patterns.repository;

import dio.spring.design_patterns.model.Client;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends CrudRepository<Client, Long> {
}
