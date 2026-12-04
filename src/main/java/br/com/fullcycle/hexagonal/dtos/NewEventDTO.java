package br.com.fullcycle.hexagonal.dtos;

public record NewEventDTO(
        String name,
        String date,
        Integer totalSpots,
        Long partnerId
) {
}
