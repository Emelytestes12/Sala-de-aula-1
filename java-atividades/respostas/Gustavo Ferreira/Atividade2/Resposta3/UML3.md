+-----------------------------------+
|              Veiculo              |
+-----------------------------------+
| - marca : String                  |
| - modelo : String                 |
| - ano : int                       |
+-----------------------------------+
| + Veiculo(marca : String,         |
|           modelo : String,        |
|           ano : int)              |
| + getMarca() : String             |
| + setMarca(marca : String) : void |
| + getModelo() : String            |
| + setModelo(modelo : String)      |
|     : void                        |
| + getAno() : int                  |
| + setAno(ano : int) : void        |
| + ligar() : void                  |
| + exibirInformacoes() : void      |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|    Carro     |    |     Moto     |
+--------------+    +--------------+
| - numeroPor- |    | - cilindradas|
|     tas:int  |    |     : int    |
+--------------+    +--------------+
| + Carro(     |    | + Moto(      |
|   marca:Str, |    |   marca:Str, |
|   modelo:Str,|    |   modelo:Str,|
|   ano:int,   |    |   ano:int,   |
|   numPortas: |    |   cilindra-  |
|   int)       |    |   das:int)   |
| + getNumero- |    | + getCilin-  |
|   Portas():  |    |   dradas()   |
|   int        |    |     : int    |
| + setNumero- |    | + setCilin-  |
|   Portas(int)|    |   dradas(int)|
|   : void     |    |     : void   |
| + @Override  |    | + @Override  |
|   ligar()    |    |   ligar()    |
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   exibirIn-  |    |   exibirIn-  |
|   formacoes()|    |   formacoes()|
|     : void   |    |     : void   |
+--------------+    +--------------+