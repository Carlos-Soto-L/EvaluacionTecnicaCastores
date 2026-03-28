package com.castores.gestion.inventario.dto.output;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RespuestaDTO<T>(
    int iCode,
    String sMessage,
    T oData,
    List<ErrorDTO> aErrors
) { }
