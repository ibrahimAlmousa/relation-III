package inspringboot.schoolmanagement.Repository;

import inspringboot.schoolmanagement.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address,Integer> {
    
    Address findAddressById(Integer id);
}
