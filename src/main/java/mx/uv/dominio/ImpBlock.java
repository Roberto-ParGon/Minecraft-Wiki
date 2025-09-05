package mx.uv.dominio;

import java.util.List;

import mx.uv.mybatis.MyBatisUtil;
import mx.uv.pojo.Block;
import org.apache.ibatis.session.SqlSession;

public class ImpBlock {

    public static List<Block> getAllBlocks() {
        List<Block> blocks = null;
        SqlSession session = MyBatisUtil.getSqlSessionFactory().openSession();
        if (session != null) {
            try {
                blocks = session.selectList("BlockMapper.getAllBlocks");
            } finally {
                session.close();
            }
        }
        return blocks;
    }
}
