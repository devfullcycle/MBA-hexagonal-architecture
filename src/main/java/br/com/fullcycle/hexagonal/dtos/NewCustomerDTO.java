package br.com.fullcycle.hexagonal.dtos;

public record NewCustomerDTO(
         String name,
         String document,
         String email
) {
}
