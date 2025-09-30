package co.com.crediyarequests.r2dbc;

import co.com.crediyarequests.model.loantype.LoanType;
import co.com.crediyarequests.model.loantype.gateways.LoanTypeRepository;
import co.com.crediyarequests.r2dbc.entity.LoanTypeEntity;
import co.com.crediyarequests.r2dbc.helper.ReactiveAdapterOperations;
import lombok.extern.slf4j.Slf4j;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Slf4j
@Repository
public class LoanTypeRepositoryAdapter extends ReactiveAdapterOperations<
        LoanType,
        LoanTypeEntity,
        Long,
        LoanTypeReactiveRepository
   > implements LoanTypeRepository {
    public LoanTypeRepositoryAdapter(LoanTypeReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanType.class));
    }

    @Override
    public Mono<LoanType> findById(Long id){
        return super.findById(id)
                //.map(entity -> mapper.map(entity, LoanType.class))
                .doOnSuccess(u -> {
                    if (u != null) {
                        log.trace("Tipo de préstamo encontrado: {}",  u);
                    } else {
                        log.trace("No se encontró tipo prestamo: {}", id);
                    }
                })
                .doOnError(e -> log.error("Error al buscar tipo de prestamo {}: {}", id, e.getMessage(), e));
    }

}
