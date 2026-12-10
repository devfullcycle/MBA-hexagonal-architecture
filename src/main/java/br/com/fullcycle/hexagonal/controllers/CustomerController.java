package br.com.fullcycle.hexagonal.controllers;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.usecases.customer.CreateCustomerUseCase;
import br.com.fullcycle.hexagonal.application.usecases.customer.GetCustomerByIdUseCase;
import br.com.fullcycle.hexagonal.infra.dtos.NewCustomerDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping(value = "customers")
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final GetCustomerByIdUseCase getCustomerByIdUseCase;

    public CustomerController(CreateCustomerUseCase createCustomerUseCase,  GetCustomerByIdUseCase getCustomerByIdUseCase) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.getCustomerByIdUseCase = getCustomerByIdUseCase;
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody NewCustomerDTO dto) {
       try {
           final CreateCustomerUseCase.Input input = new CreateCustomerUseCase.Input(
                   dto.document(),
                   dto.email(),
                   dto.name()
           );
           final CreateCustomerUseCase.Output output = createCustomerUseCase.execute(input);

           return ResponseEntity.created(URI.create("/customers/" + output.id())).body(output);
       } catch (ValidationException e) {
           return ResponseEntity.unprocessableEntity().body(e.getMessage());
       }
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable String id) {
        final GetCustomerByIdUseCase.Input input = new GetCustomerByIdUseCase.Input(id);

        return getCustomerByIdUseCase.execute(input)
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }
}