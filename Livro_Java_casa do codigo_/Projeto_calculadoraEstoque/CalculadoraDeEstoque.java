package Projeto_calculadoraEstoque;

class CalculadoraDeEstoque {

    public static void main(String[] args) {
        /**
         * pg 22
         * precisamos armazenar dentro do metodo MAIN o valor de nossos livros
         */
        
        // estamos pedidndo ao java para reserva regioes da memoria para futuramente armazenar
        // variaveis do tipo DOUBLE (numero com ponto flutuantes)
        // double livroJava8 = 59.90;
       // double livroTDD = 59.90;

        double livroJava8;
        double livroTDD;
        livroJava8 = 59.90;
        livroTDD = 59.90;

        // agora que temos valores, vamos calcular a soma e armazenar em uma nova VARIAVEL

        double soma = livroJava8+livroTDD;

        System.out.println("o total em estoque e"+soma);
        // resultado -> o total e 119.8
 
        // pg 24
        // Tipos primitivos
        /**
         * usamos o DOUBLE - para ponto flutuante mas existe outras maneiras
         * para representar um numero inteiro
         * tipo -> byte,short,int ou long
         * exemplos do usando o codigo acima
         * 
         * byte inteiro1 = 10;
         * short inteiro2 = 10;
         * int inteiro3 = 10;
         * long inteiro4 = 10;
         * 
         * mas devo usar! a diferença esta na capacidade de cade um
         * short = 2 bytes
         * long  = 8 bytes
         * 
         * raramente vai encontrar um SHORT
         * No lugar de um LONG uso um INT
         * 
         * 
         */

        /**
         * tipos de primitivos
         * operador-Tamanho
         * BOOLEAN  1 bit
         * BYTE     1 byte
         * SHORT    2 byte
         * CHAR     2 byte
         * INT      4 byte
         * FLOAT    8 byte
         * LONG     8 byte
         * DOUBLE   8 byte
         */

         // LEMBRE SE , QUE QUANDO VOCE ATRIBUI A UMA VARIAVEL UM VALOR E COPIA NOVAMENTE A VARIAVEL. ELA ACRESCENTA O VALOR DELA ATRIBUIDO + O VALOR DIGITADO,EXEMPLO:

         /**
          * int N = 4;
          * int OutroN = N;
          * N = N + 5;
          * System.out.println(N); -> 9
          * System.out.println(OutroN); -> 4 // este e o valor no memento da atribuição
          * a variavel OutroN guardou uma copia do valor 
          */

          // Tipos nas primitivos PG 26
          /***
           * texto e uma string
           * declarar uma string
           * - String texto = "eu sou a lenda";
           * System.out.prinln(texto);
           */
          /**
           * um INT nao pode guardar um numero com ponto flutuante (virgula) 
           * mas DOUBLE pode guarda
           * assim:
           *  double livroJava8 = 60
           *  int numeroInteiro = livroJava8
           * 
           * estamos tentando atribuir um double que e um tipo de tamaho mior em um INT
           * 
           */
          /**
           * recurso CASTING
           * conversao de tipo
           *  assim - 
           *  - int numeroInteiro = (int) livroJava8;
           * vai compilar sem problema e a veriavel NUMEROINTEIRO tera uma copia do 
           * valor 60
           * Se o valor do livroJava8 fosse 59.90 ou seja com ponto flutuante e voce
           * fizesse o CASTING haveria perda de precisao, iria aparecer apenas 59
           */
          // 28-01 - pg 28
          
        



       


        
        
    }
}