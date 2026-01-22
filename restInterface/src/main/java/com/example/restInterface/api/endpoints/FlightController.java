package com.example.restInterface.api.endpoints;


import com.example.restInterface.api.dtos.FlightResponseDTO;
import com.example.restInterface.api.dtos.FlightRequestDTO;
import com.example.restInterface.api.dtos.StatusResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "flights", description = "API для работы с flight")
@RequestMapping("/api/flights")
public interface FlightController {
    @Operation(summary = "Получить Flight по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Flight найден"),
            @ApiResponse(responseCode = "404", description = "Flight не найден",
                    content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    })
    @GetMapping("/{id}")
    EntityModel<FlightResponseDTO> getFlight(@PathVariable("id") Long id);

    @Operation(summary = "Обновить flight")
    @ApiResponse(responseCode = "200", description = "Flight обновлен")
    @ApiResponse(responseCode = "404", description = "Flight не найден", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PutMapping("/{id}")
    EntityModel<FlightResponseDTO> updateFlight(@PathVariable Long id, @Valid @RequestBody FlightRequestDTO request);

    @Operation(summary = "Удалить flight")
    @ApiResponse(responseCode = "204", description = "Flight удален")
    @ApiResponse(responseCode = "404", description = "Flight не найден")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteFlight(@PathVariable Long id);

    @Operation(summary = "Создать новый Flight")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Flight успешно создан"),
            @ApiResponse(responseCode = "400", description = "Невалидный запрос",
                    content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<FlightResponseDTO>> createFlight(@Valid @RequestBody FlightRequestDTO request);

    @Operation(summary = "Получить список всех flight с фильтрацией и пагинацией")
    @ApiResponse(responseCode = "200", description = "Список flight-ов")
    @GetMapping
    PagedModel<EntityModel<FlightResponseDTO>> getAllFlights(
            @Parameter(description = "Номер страницы (0..N)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size
    );
}
