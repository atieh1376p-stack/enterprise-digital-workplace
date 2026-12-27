package ir.fava.enterprisedigitalworkplace.module.ws.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DataUpdateService {

    @Autowired
    ServiceUtil serviceUtil;

//    @Autowired
//    GoodsDao goodsDao;
//
//    public ApiResponse updateGoods(UpdateGoods goods) {
//        if (goods.getGoods() != null) {
//
//            Map<String, Goods> goodsMap = new HashMap<>();
//            for (List<UpdateGoods.GoodsData> goodsList : ListUtils.partition(goods.getGoods(), 1000)) {
//                List<Goods> beforeCreatedList = goodsDao.findAll(FilterEntity.and(FilterEntity.in("id", goodsList.stream().map(UpdateGoods.GoodsData::getGuid).collect(Collectors.toList()))).getSpecification());
//                goodsMap.putAll(beforeCreatedList.stream().collect(Collectors.toMap(Goods::getId, goods1 -> goods1)));
//            }
//
//            List<Goods> createGoodsList = new LinkedList<>();
//            List<Goods> removeGoodsList = new LinkedList<>();
//            for (UpdateGoods.GoodsData good : goods.getGoods()) {
//                createGoodsList.add(goodsMap.getOrDefault(good.getGuid(), new Goods())
//                        .setId(good.getGuid())
//                        .setCode(good.getGoodsCode())
//                        .setTitle(good.getTitle())
//                        .setMainUnit(good.getMetrics() != null ? good.getMetrics().stream().filter(metric -> metric.getIsBase()).findFirst().orElse(new UpdateGoods.Metric()).getId() : null)
//                        .setSubUnit(good.getMetrics() != null ? good.getMetrics().stream().filter(metric -> Boolean.FALSE.equals(metric.getIsBase())).findFirst().orElse(new UpdateGoods.Metric()).getId() : null)
//                        .setSubUnitCoefficient(good.getMetrics() != null ? good.getMetrics().stream().filter(metric -> Boolean.FALSE.equals(metric.getIsBase())).findFirst().orElse(new UpdateGoods.Metric()).getMetricCoefficientOfBase() : null)
//                );
//            }
//
//            goodsDao.saveAll(createGoodsList);
//        }
//        return ApiResponse.success();
//    }

//    public ApiResponse updateGoods() {
//        updateGoods(serviceUtil.getGoodsData());
//        return ApiResponse.success();
//    }
}
