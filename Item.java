import java.io.Serializable;

public class Item implements Serializable {
    private int id;
    private String name;
    private String place;
    private Date foundDate;
    private ItemStatus status;

    public Item(int id, String name, String place,
                Date foundDate, ItemStatus status) {
        this.id = id;
        this.name = name;
        this.place = place;
        this.foundDate = foundDate;
        this.status = status;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPlace() { return place; }
    public Date getFoundDate() { return foundDate; }
    public ItemStatus getStatus() { return status; }
}