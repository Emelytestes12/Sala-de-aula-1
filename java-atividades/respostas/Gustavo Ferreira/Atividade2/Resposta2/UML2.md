+-----------------------------------+
|              Animal               |
+-----------------------------------+
| - nome : String                   |
| - idade : int                     |
+-----------------------------------+
| + Animal(nome : String,           |
|          idade : int)             |
| + getNome() : String              |
| + setNome(nome : String) : void   |
| + getIdade() : int                |
| + setIdade(idade : int) : void    |
| + emitirSom() : void              |
| + exibirDados() : void            |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|   Cachorro   |    |     Gato     |
+--------------+    +--------------+
| - raca :     |    | - cor :      |
|     String   |    |     String   |
+--------------+    +--------------+
| + Cachorro(  |    | + Gato(      |
|   nome:Str,  |    |   nome:Str,  |
|   idade:int, |    |   idade:int, |
|   raca:Str)  |    |   cor:Str)   |
| + getRaca()  |    | + getCor()   |
|     : String |    |     : String |
| + setRaca(   |    | + setCor(    |
|   raca:Str)  |    |   cor:Str)   |
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   emitirSom()|    |   emitirSom()|
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   exibirDa-  |    |   exibirDa-  |
|   dos()      |    |   dos()      |
|     : void   |    |     : void   |
+--------------+    +--------------+