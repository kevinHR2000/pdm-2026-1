fun ciclowhile(){
    var x = 1;
    while (x <= 5){
        println(x);
        x += 1;
    }
}
fun cicloDoWhile(){
    var x = 1;
    do{
        println(x);
        x += 1;
    }while(x <= 5);
}
fun cicloFor(){
    for (i in 1 .. 5){
        println(i);
    }
}
fun main(){
    ciclowhile();
    cicloDoWhile();
    cicloFor();
}