package services;

public interface Iservice<T> {
    void add(T t);
    void modify(T t);
    void delete(T t);
    void getall(T t);

}
