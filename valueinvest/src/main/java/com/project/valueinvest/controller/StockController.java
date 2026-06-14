package com.project.valueinvest.controller;

import com.project.valueinvest.entity.Stock;
import com.project.valueinvest.repository.StockRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class StockController {

    @Autowired
    private StockRepository stockRepository;

    @GetMapping("/test")
    @ResponseBody
    public Object test() {

        String serviceKey = "-";

        String url =
                "https://apis.data.go.kr/1160100/service/GetStockSecuritiesInfoService/getStockPriceInfo"
                        + "?serviceKey=" + serviceKey
                        + "&numOfRows=1000"
                        + "&pageNo=1"
                        + "&resultType=json"
                        + "&mrktCls=KOSPI";

        RestTemplate rt = new RestTemplate();

        ResponseEntity<Root> response =
                rt.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        Root.class
                );

        Root root = response.getBody();

        ArrayList<Item> items =
                root.getResponse()
                        .getBody()
                        .getItems()
                        .getItem();

        List<Item> kospiItems = items.stream()
                .filter(item -> item.getMrktCtg().equals("KOSPI"))
                .toList();

        List<Item> topKospi = items.stream()
                .filter(item -> item.getMrktCtg().equals("KOSPI"))
                .sorted((a, b) -> Long.compare(
                        Long.parseLong(b.getMrktTotAmt()),
                        Long.parseLong(a.getMrktTotAmt())
                ))
                .limit(100)
                .toList();

        for(Item item : items){
            System.out.println(item.getItmsNm());
            System.out.println(item.getClpr());
            System.out.println(item.getMrktTotAmt());
        }

        for(Item item : topKospi){

            Optional<Stock> optionalStock =
                    stockRepository.findByStockCode(item.getSrtnCd());

            if(optionalStock.isPresent()){
                continue;
            }

            Stock stock = new Stock();

            stock.setStockCode(item.getSrtnCd());
            stock.setStockName(item.getItmsNm());
            stock.setPrice(Long.parseLong(item.getClpr()));
            stock.setMarketCap(Long.parseLong(item.getMrktTotAmt()));
            stock.setListedStockCnt(Long.parseLong(item.getLstgStCnt()));
            stock.setMarketType(item.getMrktCtg());

            stockRepository.save(stock);
        }

        return items;
    }

    @GetMapping("/stocks")
    public String stocks(Model model){

        List<Stock> stocks = stockRepository.findAll();

        model.addAttribute("stocks", stocks);

        return "stocks";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String keyword,
            Model model){

        List<Stock> stocks =
                stockRepository.findByStockNameContaining(keyword);

        model.addAttribute("stocks", stocks);

        return "stocks";
    }
}

@Data
class Body{
    public int numOfRows;
    public int pageNo;
    public int totalCount;
    public Items items;
}
@Data
class Header{
    public String resultCode;
    public String resultMsg;
}
@Data
class Item{
    public String basDt;
    public String srtnCd;
    public String isinCd;
    public String itmsNm;
    public String mrktCtg;
    public String clpr;
    public String vs;
    public String fltRt;
    public String mkp;
    public String hipr;
    public String lopr;
    public String trqu;
    public String trPrc;
    public String lstgStCnt;
    public String mrktTotAmt;
}
@Data
class Items{
    public ArrayList<Item> item;
}
@Data
class Response{
    public Header header;
    public Body body;
}
@Data
class Root{
    public Response response;
}
