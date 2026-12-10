package br.com.fullcycle.hexagonal.infra.dtos;

public record NewPartnerDTO(
         Long id,
         String name,
         String document,
         String email
) {
}
