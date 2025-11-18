package ua.cn.stu.service;

import jakarta.jws.WebService;
import ua.cn.stu.dao.HibernateDAOFactory;
import ua.cn.stu.domain.Goods;

import java.util.List;

@WebService(endpointInterface = "ua.cn.stu.service.GoodsService",
            serviceName = "goodsservice")
public class GoodsServiceImpl implements GoodsService {

    @Override
    public List<Goods> getAllGoods() {
        return HibernateDAOFactory.getInstance().getGoodsDAO().getAllGoods();
    }

    @Override
    public Goods addGoods(Goods goods) {
        HibernateDAOFactory.getInstance().getGoodsDAO().createGoods(goods);
        return goods;
    }

    @Override
    public Goods updateGoods(Goods goods) {
        HibernateDAOFactory.getInstance().getGoodsDAO().updateGoods(goods);
        return goods;
    }

    @Override
    public void deleteGoods(Long goodsId) {
        HibernateDAOFactory.getInstance().getGoodsDAO().deleteGoodsById(goodsId);
    }
}
