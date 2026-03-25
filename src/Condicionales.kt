fun prueba(opc: Int){
    when (opc){
        1 -> {
            println("Uno");
            println("Texto Extra");
        };
        2 -> println("Dos");
        3 -> println("Tres");
        else -> println("Otra Opción");
    }

}
fun compararWhen(n1: Int, n2: Int){
    when{
        n1 > n2 -> println("$n1 es mayor que $n2");
        n1 == n2 -> println("$n1 es igual que $n2");
        else -> println("$n1 es menor que $n2");
    }
}
fun comparar(n1: Int, n2: Int){
    if (n1 > n2){
        println("$n1 es mayor que $n2");
    }
    else if (n1 == n2){
        println("$n1 es igual que $n2");
    }
    else{
        println("$n1 es menor que $n2");
    }
}

fun mayorEdad(edad: Int){
    if(edad  >= 18){
        println("Eres mayor de edad");
    }
    else{
        println("Eres menor de edad");
    }
}



fun main(){
    mayorEdad(20);
    comparar(6,2);
    prueba(2);

}