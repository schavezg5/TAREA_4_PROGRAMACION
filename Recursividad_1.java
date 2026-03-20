public class Recursividad_1 {
    void imprimir(int x) {
if (x>0) {
imprimir(x-1);
System.out.println(x);
}
}
public static void main(String[] ar) {
Recursividad_1 re=new Recursividad_1();
re.imprimir(5);
}
}
