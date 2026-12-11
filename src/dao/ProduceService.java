
package dao;

import entity.Produce;
import exception.InvalidListingException;
import exception.ProduceExpiredException;
import exception.InsufficientProduceException;
import java.util.ArrayList;
import java.util.List;

public class ProduceService implements IProduceService {
    private List<Produce> produces = new ArrayList<>();

    public Produce getProduceById(int produceId) {
        for (Produce produce : produces) {
            if (produce.getProduceID() == produceId) return produce;
        }
        throw new InvalidListingException("Produce not found");
    }

    public List<Produce> getAllProduces() {
        return new ArrayList<>(produces);
    }

    public void addProduce(Produce produceData) {
        if (produceData == null)
            throw new InvalidListingException("Invalid produce");
        for (Produce produce : produces) {
            if (produce.getProduceID() == produceData.getProduceID())
                throw new InvalidListingException("Produce already exists");
        }
        produces.add(produceData);
    }

    public void updateProduce(Produce produceData) {
        if (produceData == null)
            throw new InvalidListingException("Invalid produce");
        for (int i = 0; i < produces.size(); i++) {
            if (produces.get(i).getProduceID() == produceData.getProduceID()) {
                produces.set(i, produceData);
                return;
            }
        }
        throw new InvalidListingException("Produce not found");
    }

    public void deleteProduce(int produceId) {
        produces.remove(getProduceById(produceId));
    }

    public boolean isNearExpiry(Produce produce, int days) {
        if (produce == null)
            throw new InvalidListingException("Produce is required");
        return produce.isNearExpiry(days);
    }

    public void reduceStock(Produce produce, double kg) {
        if (produce == null)
            throw new InvalidListingException("Produce is required");
        if (produce.getBestBeforeDate() != null &&
                produce.getBestBeforeDate().isBefore(java.time.LocalDate.now()))
            throw new ProduceExpiredException("Produce has expired");
        if (kg <= 0 || kg > produce.getQuantityKg())
            throw new InsufficientProduceException("Insufficient produce stock");
        produce.reduceStock(kg);
    }
}
