+-----------------------------------+
|             Transporte            |
+-----------------------------------+
| - modelo : String                 |
| - capacidadePassageiros : int     |
+-----------------------------------+
| + Transporte(modelo : String,     |
|              capacidade : int)    |
| + getModelo() : String            |
| + setModelo(modelo : String)      |
|     : void                        |
| + getCapacidadePassageiros() : int|
| + setCapacidadePassageiros(       |
|     cap : int) : void             |
| + mover() : void                  |
| + exibirInformacoes() : void      |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|    Onibus    |    |  Bicicleta   |
+--------------+    +--------------+
| - tarifa :   |    | - tipo :     |
|     double   |    |     String   |
+--------------+    +--------------+
| + Onibus(    |    | + Bicicleta( |
|   modelo:Str,|    |   modelo:Str,|
|   cap:int,   |    |   cap:int,   |
|   tarifa:dbl)|    |   tipo:Str)  |
| + getTarifa()|    | + getTipo()  |
|     : double |    |     : String |
| + setTarifa( |    | + setTipo(   |
|   tarifa:dbl)|    |   tipo:Str)  |
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   mover()    |    |   mover()    |
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   exibirIn-  |    |   exibirIn-  |
|   formacoes()|    |   formacoes()|
|     : void   |    |     : void   |
+--------------+    +--------------+