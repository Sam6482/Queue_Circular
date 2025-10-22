public interface IQueue<T> {
    
    T poll(); //Devuelve el primero y lo quita
    void offer(T data); //Añadir
    T peek(); //Atender el primero
    void print(); //Imprimir
    boolean isEmpty();
    int size();


}
