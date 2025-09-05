package mx.uv.pojo;

public class Item {
    private Integer id;
    private String name;
    private String description;
    private Integer stack_size;


    public Item() {
    }

    public Item(Integer id, String name, String description, Integer stack_size) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.stack_size = stack_size;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStack_size() {
        return stack_size;
    }

    public void setStack_size(Integer stack_size) {
        this.stack_size = stack_size;
    }
}
