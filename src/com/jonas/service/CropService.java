import java.util.ArrayList;
import java.util.List;

public class CropService {

    private List<Crop> crops;

    public CropService() {
        this.crops = new ArrayList<>();
    }

    public Crop createNewCrop(String name) {
        Crop crop = new Crop(name, crops.size() + 1);
        crops.add(crop);
        return crop;
    }
    public Crop removeCrop(Integer id) {
        for(Crop crop : listCrops()) {
            if(crop.getId().equals(id)) {
                crops.remove(crop);
                return crop;
            }
            break;
        }
        return null;
    }

    public Crop getCropByQuantityOfTips(Integer quantity) {
        for(Crop crop : crops) {
            if(crop.listTips().size() == quantity) {
                return crop;
            }
        }
        return null;
    }

    public List<Crop> listCrops() {
        return crops;
    }
    
}
