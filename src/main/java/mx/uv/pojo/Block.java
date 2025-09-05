package mx.uv.pojo;

public class Block {
    private Integer id;
    private String name;
    private String description;
    private float hardness;
    private float blast_resistance;

    public Block() {
    }

    public Block(Integer id, String name, String description, float hardness, float blast_resistance) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.hardness = hardness;
        this.blast_resistance = blast_resistance;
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

    public float getHardness() {
        return hardness;
    }

    public void setHardness(float hardness) {
        this.hardness = hardness;
    }

    public float getBlast_resistance() {
        return blast_resistance;
    }

    public void setBlast_resistance(float blast_resistance) {
        this.blast_resistance = blast_resistance;
    }
}
