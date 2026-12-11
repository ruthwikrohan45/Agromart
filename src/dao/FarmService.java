
package dao;

import entity.Farm;
import entity.Produce;
import exception.InvalidListingException;
import java.util.ArrayList;
import java.util.List;

public class FarmService implements IFarmService {
    private List<Farm> farms = new ArrayList<>();

    public Farm getFarmById(int farmId) {
        for (Farm farm : farms) {
            if (farm.getFarmID() == farmId) return farm;
        }
        return null;
    }

    public List<Farm> getAllFarms() {
        return new ArrayList<>(farms);
    }

    public void addFarm(Farm farmData) {
        if (farmData == null || getFarmById(farmData.getFarmID()) != null)
            throw new InvalidListingException("Invalid or duplicate farm");
        farms.add(farmData);
    }

    public void updateFarm(Farm farmData) {
        if (farmData == null || getFarmById(farmData.getFarmID()) == null)
            throw new InvalidListingException("Farm not found");
        for (int i = 0; i < farms.size(); i++) {
            if (farms.get(i).getFarmID() == farmData.getFarmID()) {
                farms.set(i, farmData);
                return;
            }
        }
    }

    public void deleteFarm(int farmId) {
        Farm farm = getFarmById(farmId);
        if (farm == null) throw new InvalidListingException("Farm not found");
        farms.remove(farm);
    }

    public void listProduce(Farm farm, Produce produce) {
        if (farm == null || produce == null || getFarmById(farm.getFarmID()) == null)
            throw new InvalidListingException("Invalid farm or produce");
        farm.listProduce(produce);
    }

    public void delistProduce(Farm farm, int produceId) {
        if (farm == null || getFarmById(farm.getFarmID()) == null)
            throw new InvalidListingException("Farm not found");
        farm.delistProduce(produceId);
    }
}
