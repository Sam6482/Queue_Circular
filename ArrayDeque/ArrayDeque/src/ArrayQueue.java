public class ArrayQueue<T> implements IQueue<T> {

    private Object[] data;
    private int front; //primero en la pila
    private int rear; //para saber en que posicion va en el siguiente dato
    private int size; // tamaño de la queue

    
    public ArrayQueue(){
          this(10);
    }

    public ArrayQueue(int tam){
           
        this.data = new Object[tam];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    @Override
    public T poll() {
        
        if (isEmpty()) {
            
            System.out.println("La queue esta vacia");

            return null;
        }

        T result = (T) data[front]; //Elemento a retirar
        data[front] = null; //Limpiamos elemento en la posicion front
        front = (front+1) %data.length; //Calculamos el nuevo frente
        size--; //Reducimos el tamaño de la queue
        return result; // Devolver el elemento eliminado

       
    }

    @Override
    public void offer(T element) {
      //validar si el arreglo esta lleno, lo vamos a incrementar

      this.data[rear] = element;
      this.rear = (rear+1) % data.length;
      size++;
    }

    @Override
    public T peek() {
        
        if (isEmpty()) {
            
            System.out.println("La queue esta vacia");
            return null;
        }

        return (T) data[front];
    }

    @Override
    public void print() {
        
        StringBuilder st = new StringBuilder();
        st.append("[");

        for(int i = 0; i < size ; i++){

              st.append(data[(front + i) %data.length]);
              st.append("-->");

        }

        st.append("]");
        System.out.println(st.toString());
    }

    @Override
    public boolean isEmpty() {
        
        return size == 0;
    }

    @Override
    public int size() {
        
        return this.size;
    }

}
