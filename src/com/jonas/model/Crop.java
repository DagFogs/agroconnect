import java.util.ArrayList;
import java.util.List;

public class Crop {

    private String name;
    private Integer id;
    private List<Tip> tips ;
    
    public Crop(String name, Integer id) {
        this.tips = new ArrayList<>();
        this.name = name;
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void addTip(Tip tip) {
        tips.add(tip);
    }

    public List<Tip> listTips() {
        return tips;
    }

}
