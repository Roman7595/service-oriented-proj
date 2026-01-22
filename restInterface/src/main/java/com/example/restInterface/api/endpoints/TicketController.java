package com.example.restInterface.api.endpoints;



import com.example.restInterface.api.dtos.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "tickets", description = "API для работы с ticket")
@RequestMapping("/api/tickets")
public interface TicketController {
    @Operation(summary = "Получить Ticket по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ticket найден"),
            @ApiResponse(responseCode = "404", description = "Ticket не найден",
                    content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    })
    @GetMapping("/{id}")
    EntityModel<ResponseTicketDTO> getTicket(@PathVariable("id") Long id);

    @Operation(summary = "Обновить ticket")
    @ApiResponse(responseCode = "200", description = "Ticket обновлен")
    @ApiResponse(responseCode = "404", description = "Ticket не найден", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PutMapping("/{id}")
    EntityModel<ResponseTicketDTO> updateTicket(@PathVariable Long id, @Valid @RequestBody RequestTicketDTO request);

    @Operation(summary = "Удалить ticket")
    @ApiResponse(responseCode = "204", description = "Ticket удален")
    @ApiResponse(responseCode = "404", description = "Ticket не найден")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteTicket(@PathVariable Long id);

    @Operation(summary = "Создать новый Ticket")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ticket успешно создан"),
            @ApiResponse(responseCode = "400", description = "Невалидный запрос",
                    content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<ResponseTicketDTO>> createTicket(@Valid @RequestBody RequestTicketDTO request);

    @Operation(summary = "Получить список всех ticket с фильтрацией и пагинацией")
    @ApiResponse(responseCode = "200", description = "Список ticket-ов")
    @GetMapping
    PagedModel<EntityModel<ResponseTicketDTO>> getAllTickets(
//            @Parameter(description = "Фильтр по ID автора") @RequestParam(required = false) Long authorId,
            @Parameter(description = "Номер страницы (0..N)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size
    );
}
