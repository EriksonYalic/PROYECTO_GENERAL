package vallegrandeg.vg.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import vallegrandeg.vg.model.Municipality;
import java.util.UUID;

public interface MunicipalityRepository extends ReactiveCrudRepository<Municipality, UUID> {
    Flux<Municipality> findByMunicipalityType(String municipalityType);
    Flux<Municipality> findByDepartment(String department);
    Flux<Municipality> findByProvince(String province);
}