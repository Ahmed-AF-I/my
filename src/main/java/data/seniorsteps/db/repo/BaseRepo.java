package data.seniorsteps.db.repo;

import java.util.List;

public class BaseRepo {

    public int insert(Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int update(Object obj) {
        Class clazz = obj.getClass();

        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int delete(Class clazz, Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Object select(Class clazz, Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


    public List<Object> selectAll(Class clazz) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
