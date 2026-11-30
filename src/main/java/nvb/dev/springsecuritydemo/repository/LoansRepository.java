package nvb.dev.springsecuritydemo.repository;

import nvb.dev.springsecuritydemo.model.LoansEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoansRepository extends CrudRepository<LoansEntity, Long> {

    @PreAuthorize(value = "hasRole('USER')")
    List<LoansEntity> findByCustomerIdOrderByStartDtDesc(long customerId);

}
