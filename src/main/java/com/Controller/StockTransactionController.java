package com.Controller;

import com.Entity.StockTransaction;
import com.Service.StockTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class StockTransactionController
{
    @Autowired
    StockTransactionService service;
    @PostMapping("/stockin")
    public String stockin(@RequestParam int productid,@RequestParam double quantity,@RequestParam String remark)
    {
        return service.stockin(productid,quantity,remark);
    }
    @PostMapping("/stockout")
    public String stockout(@RequestParam int productid,@RequestParam double quantity,@RequestParam String remark)
    {
        return service.stockout(productid,quantity,remark);
    }
    @GetMapping("/findalltrasaction")
    public List<StockTransaction> findalltrasaction()
    {
        return service.findalltransaction();
    }
    @GetMapping("/findtransactionbyproductid")
    public List<StockTransaction> findtransactionbyproductid(@RequestParam int productid)
    {
        return service.findtransactionbyproductid(productid);
    }

}
