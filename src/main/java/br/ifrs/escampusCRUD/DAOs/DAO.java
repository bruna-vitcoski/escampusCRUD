package br.ifrs.escampusCRUD.DAOs;

import java.util.List;

public interface DAO<T> {
    boolean insert(T t);
    T get(int id);
    List<T> list(int limit, int offset);
    boolean update(T t);
    boolean delete(int id);
}
