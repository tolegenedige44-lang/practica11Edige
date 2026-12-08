package com.example.prac7restapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.AssertTrue;

public record TransferRequest(
        @NotNull(message = "ID отправителя обязателен")
        @Positive(message = "ID отправителя должен быть положительным")
        Long fromAccountId,

        @NotNull(message = "ID получателя обязателен")
        @Positive(message = "ID получателя должен быть положительным")
        Long toAccountId,

        @NotNull(message = "Сумма обязательна")
        @Positive(message = "Сумма перевода должна быть больше нуля")
        Long amountGrams
) {
    @AssertTrue(message = "Счета отправителя и получателя не должны совпадать")
    public boolean isDifferentAccounts() {
        return fromAccountId == null || toAccountId == null
                || !fromAccountId.equals(toAccountId);
    }
}