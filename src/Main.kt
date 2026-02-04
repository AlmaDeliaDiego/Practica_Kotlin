fun main() {
    println(mayordetres(5,5,1))
    println(calcularDescuento(45.0, true))
    println(convertirNota(105.0, "Biología"))
}
fun mayordetres(a: Int, b: Int, c: Int): String {
    if (a == b && a == c) {
        return "Los tres números son iguales: $a"

    } else if (a == b && a > c) {
        return "Empate entre $a y $b"
    } else if (a == c && a > b) {
        return "Empate entre $a y $c"
    } else if (b == c && b > a) {
        return "Empate entre $b y $c"

    } else if (a > b && a > c) {
        return "El mayor es $a"
    } else if (b > a && b > c) {
        return "El mayor es $b"
    } else if (c > a && c > b) {
        return "El mayor es $c"

    } else {
        return "error"
    }
}
fun calcularDescuento(mOriginal: Double, clientefrecuente: Boolean): String {
    var pago=0.0
    if (clientefrecuente) {
        if (mOriginal>=500){
            val descuento = mOriginal * 0.25
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal | el Descuento es de 25 % | Total a pagar: $ $pago  "
        }
        if (mOriginal>=200){
            val descuento = mOriginal * 0.15
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal  | el Descuento es de 15 % | Total a pagar: $ $pago  "
        }
        if (mOriginal>=50){
            val descuento = mOriginal * 0.10
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal  | el Descuento es de 10 % | Total a pagar: $ $pago  "
        }
        if (mOriginal<50){
            val descuento = mOriginal * 0.05
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal | el Descuento es de 5 % | Total a pagar: $ $pago  "
        }
    }else if (!clientefrecuente){
        if (mOriginal>=500){
            val descuento = mOriginal * 0.15
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal | el Descuento es de 15 % | Total a pagar: $ $pago  "
        }
        if (mOriginal>=200){
            val descuento = mOriginal * 0.10
            pago = mOriginal - descuento
            return "Monto Original: $ $mOriginal | el Descuento es de 10 % | Total a pagar: $ $pago  "
        }
        if (mOriginal<200){
            return "Monto Original: $ $mOriginal | Sin descuento | Total a pagar: $ $mOriginal "
        }
    }
    return "error"
}
fun convertirNota(nota: Double, curso: String): String {
    if (nota>=90 && nota<=100){
        return "Curso $curso | Nota: $nota | A --> Excelente "
    }else if (nota>=80 && nota<=89.9){
        return "Curso $curso | Nota: $nota | B --> Notable "
    }else if (nota>=70 && nota<=79.9){
        return "Curso $curso | Nota: $nota | C --> Aprobado "
    }else if (nota>=60 && nota<=69.9){
        return "Curso $curso | Nota: $nota | D --> Aprobado minimo "
    }else if (nota>=0 && nota<=59.9){
        return "Curso $curso | Nota: $nota | F --> Reprobado "
    }else{
        return "Error nota no valida $nota. Debe estar entre 0 y 100"
    }
}