package com.project.valueinvest.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String stockCode;      // srtnCd
    private String stockName;      // itmsNm
    private Long price;            // clpr
    private Long marketCap;        // mrktTotAmt
    private Long listedStockCnt;   // lstgStCnt
    private String marketType;     // KOSPI/KOSDAQ
}
