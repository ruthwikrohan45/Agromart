
package dao;

import entity.Farm;
import entity.Produce;
import java.util.List;

public interface IFarmService {
    Farm getFarmById(int farmId);
    List<Farm> getAllFarms();
    void addFarm(Farm farmData);
    void updateFarm(Farm farmData);
    void deleteFarm(int farmId);

    void listProduce(Farm farm, Produce produce);
    void delistProduce(Farm farm, int produceId);
}
