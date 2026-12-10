package br.com.fullcycle.hexagonal.infra.dtos;

public record NewCustomerDTO(
         String name,
         String document,
         String email
) {
}
