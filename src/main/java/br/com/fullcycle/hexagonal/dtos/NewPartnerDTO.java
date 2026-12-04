package br.com.fullcycle.hexagonal.dtos;

public record NewPartnerDTO(
         Long id,
         String name,
         String document,
         String email
) {
}
