package com.Service;

import com.Entity.Product;
import com.Entity.StockTransaction;
import com.Repository.ProductRepository;
import com.Repository.StockTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StockTransactionService
{
    @Autowired
    ProductRepository presp;
    @Autowired
    StockTransactionRepository sresp;

    public String stockin(int productid,double quantity,String remark)
    {
        Product p=presp.findById(productid).orElse(null);
        if(p==null)
        {
            return "no matching product found";

        }
        if(quantity<=0)
        {
            return "quantity must be greater than 0";
        }
        p.setQuantity(p.getQuantity()+quantity);
        presp.save(p);

        StockTransaction intrasaction=new StockTransaction();
        intrasaction.setTransactiontype("IN");
        intrasaction.setQuantity(quantity);
        intrasaction.setTransactiondate(LocalDate.now());
        intrasaction.setRemark(remark);
        intrasaction.setProduct(p);
        sresp.save(intrasaction);
        return "stock transaction performed succesfully";
    }
    public String stockout(int productid,double quantity,String remark)
    {
        Product p=presp.findById(productid).orElse(null);
        if(p==null)
        {
            return "no matching product found";

        }
        if(quantity<=0)
        {
            return "quantity must be greater than 0";
        }
        p.setQuantity(p.getQuantity()-quantity);
        presp.save(p);

        StockTransaction outtrasaction=new StockTransaction();
        outtrasaction.setTransactiontype("OUT");
        outtrasaction.setQuantity(quantity);
        outtrasaction.setTransactiondate(LocalDate.now());
        outtrasaction.setRemark(remark);
        outtrasaction.setProduct(p);
        sresp.save(outtrasaction);
        return "stock out transaction performed succesfully";
    }
    public List<StockTransaction> findalltransaction()
    {
        return sresp.findAll();
    }
    public List<StockTransaction> findtransactionbyproductid(int productid)
    {
        return sresp.findByproduct_productid(productid);
    }

}
