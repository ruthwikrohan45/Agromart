
package dao;

import entity.Produce;
import java.util.List;

public interface IProduceService {
    Produce getProduceById(int produceId);
    List<Produce> getAllProduces();
    void addProduce(Produce produceData);
    void updateProduce(Produce produceData);
    void deleteProduce(int produceId);

    boolean isNearExpiry(Produce produce, int days);
    void reduceStock(Produce produce, double kg);
}
