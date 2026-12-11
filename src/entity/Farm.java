
package entity;

import java.util.ArrayList;
import java.util.List;

public class Farm {
    private int farmID;
    private String farmName;
    private String region;
    private String ownerName;
    private List<Produce> listedProduce;

    public Farm() {
        listedProduce = new ArrayList<>();
    }

    public Farm(int farmID, String farmName, String region, String ownerName) {
        this.farmID = farmID;
        this.farmName = farmName;
        this.region = region;
        this.ownerName = ownerName;
        this.listedProduce = new ArrayList<>();
    }

    public void listProduce(Produce produce) {
        produce.setFarm(this);
        listedProduce.add(produce);
    }

    public void delistProduce(int produceId) {
        listedProduce.removeIf(p -> p.getProduceID() == produceId);
    }

    public int getFarmID() { return farmID; }
    public void setFarmID(int farmID) { this.farmID = farmID; }

    public String getFarmName() { return farmName; }
    public void setFarmName(String farmName) { this.farmName = farmName; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public List<Produce> getListedProduce() { return listedProduce; }
    public void setListedProduce(List<Produce> listedProduce) {
        this.listedProduce = listedProduce;
    }
}
