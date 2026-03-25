fun presentacion(){
    println("Programa de prueba");
    println("Muestra caracteristicas de kotlin");
}
fun suma(num1: Int, num2: Int):Int {
    return num1 + num2;
}
fun sumaSimplificada(num1: Int,num2: Int):Int = num1 + num2;


fun main() {
    val pi: Float = 3.14f;
    var edad: Int = 20;
    val lenguaje: String? = null;

    presentacion();
    println("Edad: $edad");
    println("Mi edad el proximo año es: ${edad + 1}");

    println("Resultado suma: ${sumaSimplificada(3,4)}");

}