package com.project.valueinvest.controller;

import lombok.Data;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;

@Controller
public class DartController {
    @GetMapping("/dart")
    @ResponseBody
    public Object dart() {

        String apiKey = "-";

        String url =
                "https://opendart.fss.or.kr/api/fnlttSinglAcnt.json"
                        + "?crtfc_key=" + apiKey
                        + "&corp_code=00126380"
                        + "&bsns_year=2025"
                        + "&reprt_code=11011";

        RestTemplate rt = new RestTemplate();

        ResponseEntity<DartResponse> response =
                rt.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        DartResponse.class
                );

        DartResponse dartResponse =
                response.getBody();
        ArrayList<DartItem> items =
                dartResponse.getList();

//        for(DartItem item : items){
//
//            System.out.println(item.getAccount_nm());
//
//        }

        for(DartItem item : items){

            if(item.getAccount_nm().equals("자본총계")){
                System.out.println(item.getThstrm_amount());
            }

        }

        return response.getBody();
    }
}

@Data
class DartItem {

    private String rcept_no;
    private String reprt_code;
    private String bsns_year;
    private String corp_code;
    private String stock_code;

    private String fs_div;
    private String fs_nm;

    private String sj_div;
    private String sj_nm;

    private String account_nm;

    private String thstrm_nm;
    private String thstrm_dt;
    private String thstrm_amount;

    private String frmtrm_nm;
    private String frmtrm_dt;
    private String frmtrm_amount;

    private String bfefrmtrm_nm;
    private String bfefrmtrm_dt;
    private String bfefrmtrm_amount;

    private String ord;
    private String currency;

}

@Data
class DartResponse {

    private String status;

    private String message;

    private ArrayList<DartItem> list;

}
