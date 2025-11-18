package ua.cn.stu.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import ua.cn.stu.domain.Goods;

import java.util.List;

@WebService
public interface GoodsService {

    @WebMethod
    @WebResult(name = "Goods")
    List<Goods> getAllGoods();

    @WebMethod
    @WebResult(name = "Goods")
    Goods addGoods(@WebParam(name = "Goods") Goods goods);

    @WebMethod
    @WebResult(name = "Goods")
    Goods updateGoods(@WebParam(name = "Goods") Goods goods);

    @WebMethod
    @WebResult(name = "Goods")
    void deleteGoods(@WebParam(name = "Goods") Long goodsId);

}
