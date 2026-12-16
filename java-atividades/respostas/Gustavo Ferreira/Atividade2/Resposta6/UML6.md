+-----------------------------------+
|      <<abstract>> FormaGeometrica |
+-----------------------------------+
|                                   |
+-----------------------------------+
| + {abstract} calcularArea()       |
|     : double                      |
| + exibirResultado() : void        |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|   Circulo    |    |  Retangulo   |
+--------------+    +--------------+
| - raio :     |    | - base :     |
|     double   |    |     double   |
|              |    | - altura :   |
|              |    |     double   |
+--------------+    +--------------+
| + Circulo(   |    | + Retangulo( |
|   raio:dbl)  |    |   base:dbl,  |
| + getRaio()  |    |   altura:dbl)|
|     : double |    | + getBase()  |
| + setRaio(   |    |     : double |
|   raio:dbl)  |    | + setBase(   |
|     : void   |    |   base:dbl)  |
| + @Override  |    |     : void   |
|   calcularA- |    | + getAltura()|
|   rea()      |    |     : double |
|     : double |    | + setAltura( |
|              |    |   altura:dbl)|
|              |    |     : void   |
|              |    | + @Override  |
|              |    |   calcularA- |
|              |    |   rea()      |
|              |    |     : double |
+--------------+    +--------------+