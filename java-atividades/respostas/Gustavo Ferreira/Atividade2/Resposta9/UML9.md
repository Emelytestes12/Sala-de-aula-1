+-----------------------------------+
|            Dispositivo            |
+-----------------------------------+
| - marca : String                  |
| - ligado : boolean                |
+-----------------------------------+
| + Dispositivo(marca : String)     |
| + getMarca() : String             |
| + setMarca(marca : String) : void |
| + isLigado() : boolean            |
| # setLigado(ligado:boolean):void |
| + ligar() : void                  |
| + desligar() : void               |
| + exibirEstado() : void           |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|  Televisao   |    |  Computador  |
+--------------+    +--------------+
| - canal :    |    | - sistemaOpe-|
|     int      |    |     racional:|
|              |    |     String   |
+--------------+    +--------------+
| + Televisao( |    | + Computador(|
|   marca:Str, |    |   marca:Str, |
|   canal:int) |    |   so:String) |
| + getCanal() |    | + getSistema-|
|     : int    |    |   Operacional|
| + setCanal(  |    |     : String |
|   canal:int) |    | + setSistema-|
|     : void   |    |   Operacional|
| + @Override  |    |   (Str):void |
|   ligar()    |    | + @Override  |
|     : void   |    |   ligar()    |
| + @Override  |    |     : void   |
|   exibirEs-  |    | + @Override  |
|   tado()     |    |   exibirEs-  |
|     : void   |    |   tado()     |
|              |    |     : void   |
+--------------+    +--------------+