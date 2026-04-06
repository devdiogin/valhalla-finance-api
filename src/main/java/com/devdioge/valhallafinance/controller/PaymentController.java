package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.payment.PaymentRequestDto;
import com.devdioge.valhallafinance.dto.payment.PaymentResponseDto;
import com.devdioge.valhallafinance.model.enums.PaymentMethod;
import com.devdioge.valhallafinance.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@Tag(name = "3 - Pagamentos", description = "Operações de Pagamento")
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(summary = "Cadastrar pagamento pelo Id da cobrança")
    @ApiResponse(responseCode = "201", description = "Pagamento criado com sucesso!")
    @ApiResponse(responseCode = "404", description = "Cobrança não encontrada", content = @Content)
    @PostMapping
    public ResponseEntity<PaymentResponseDto> createPayment(@RequestBody @Valid PaymentRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(dto));
    }

    @Operation(summary = "Buscar todos pagamentos")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping
    public ResponseEntity<Page<PaymentResponseDto>> findAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(paymentService.findAll(pageable));
    }

    @Operation(summary = "Buscar pagamento pelo Id")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.findById(id));
    }

    @Operation(summary = "Buscar pagamento pelo valor")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/amount/{amount}")
    public ResponseEntity<List<PaymentResponseDto>> findByAmount(@PathVariable BigDecimal amount) {
        return ResponseEntity.ok(paymentService.findByAmount(amount));
    }

    @Operation(summary = "Buscar pagamento pela data de vencimento")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/paymentDate/{paymentDate}")
    public ResponseEntity<List<PaymentResponseDto>> findByPaymentDate(@PathVariable LocalDate paymentDate) {
        return ResponseEntity.ok(paymentService.findByPaymentDate(paymentDate));
    }

    @Operation(summary = "Buscar pagamento pelo dia e mês")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/day-month/{day}/{month}")
    public ResponseEntity<List<PaymentResponseDto>> findByDayAndMonth(@PathVariable Integer day, @PathVariable Integer month) {
        return ResponseEntity.ok(paymentService.findByDayAndMonth(day, month));
    }

    @Operation(summary = "Buscar pagamento pelo mês")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/month/{month}")
    public ResponseEntity<List<PaymentResponseDto>> findByMonth(@PathVariable Integer month) {
        return ResponseEntity.ok(paymentService.findByMonth(month));
    }

    @Operation(summary = "Buscar pagamento pelo metodo de pagamento")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @GetMapping("/payment-method/{payment}")
    public ResponseEntity<List<PaymentResponseDto>> findByPaymentMethod(@PathVariable PaymentMethod paymentMethod) {
        return ResponseEntity.ok(paymentService.findByPaymentMethod(paymentMethod));
    }

    @Operation(summary = "Atualizar dados de pagamento")
    @ApiResponse(responseCode = "200", description = "Pagamento encontrado")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @PutMapping("{id}")
    public ResponseEntity<PaymentResponseDto> updatePayment(@PathVariable Long id, @RequestBody PaymentRequestDto dto) {
        return ResponseEntity.ok(paymentService.updatePayment(id, dto));
    }

    @Operation(summary = "Deletar pagamento")
    @ApiResponse(responseCode = "204", description = "Pagamento deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Pagamento não encontrada", content = @Content)
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

}
