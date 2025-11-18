package com.alanacloset.Alana.closet.business;

import com.alanacloset.Alana.closet.infrastructure.exception.ValidacaoException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ValidadorHorarioDeFuncionamento {

    public void validar() {
        var now = LocalDateTime.now();
        var hourCreated = now.getHour();
        var minuteCreated = now.getMinute();

        var isBefore = hourCreated <= 15 && minuteCreated < 15;
        var isAfter = hourCreated >= 22 && minuteCreated > 30;

        if(isBefore || isAfter) {
            throw new ValidacaoException("Os pedidos so poderao ser realizados entre 18:30 and 22:30.");
        }

    }
}
