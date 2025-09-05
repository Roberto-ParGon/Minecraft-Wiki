package mx.uv.ws;

import mx.uv.dominio.ImpItem;
import mx.uv.pojo.Item;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("items")
public class ItemResource {
    public ItemResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Item> getAllItems() {
        return ImpItem.getAllItems();
    }

}
