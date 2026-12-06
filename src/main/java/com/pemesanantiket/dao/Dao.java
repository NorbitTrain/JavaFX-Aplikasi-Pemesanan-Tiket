package com.pemesanantiket.dao;

import java.util.List;

public interface Dao<T, ID> {
  List<T> ambilSemua();

  T ambilById(ID id);

  void save(T entity);

  void update(T entity);

  void delete(ID id);
}
