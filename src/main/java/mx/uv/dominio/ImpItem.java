package mx.uv.dominio;

import mx.uv.mybatis.MyBatisUtil;
import mx.uv.pojo.Item;
import org.apache.ibatis.session.SqlSession;

import java.util.ArrayList;
import java.util.List;

public class ImpItem {
    public static List<Item> getAllItems() {
        List<Item> items = null;
        SqlSession session = MyBatisUtil.getSqlSessionFactory().openSession();
        if (session != null) {
            try {
                items = session.selectList("ItemMapper.getAllItems");
            } finally {
                session.close();
            }
        }
        return items;
    }

}

