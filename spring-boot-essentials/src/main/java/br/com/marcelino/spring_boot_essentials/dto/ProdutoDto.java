package br.com.marcelino.spring_boot_essentials.dto;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ProdutoDto {

    private String nome;
    private BigDecimal preco;
    private Integer quantidade;

}