package mx.uv.ws;

import mx.uv.dominio.ImpBlock;

import java.util.List;
import mx.uv.pojo.Block;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("blocks")
public class BlockResource {

    public BlockResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Block> getAllBlocks() {
        return ImpBlock.getAllBlocks();
    }
}
