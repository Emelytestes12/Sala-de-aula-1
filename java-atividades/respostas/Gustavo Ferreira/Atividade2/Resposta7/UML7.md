+-----------------------------------+
|         MaterialBiblioteca        |
+-----------------------------------+
| - titulo : String                 |
| - anoPublicacao : int             |
+-----------------------------------+
| + MaterialBiblioteca(             |
|     titulo : String,              |
|     anoPublicacao : int)          |
| + getTitulo() : String            |
| + setTitulo(titulo:String) : void |
| + getAnoPublicacao() : int        |
| + setAnoPublicacao(ano:int):void |
| + exibirInformacoes() : void      |
| + calcularPrazoEmprestimo() : int |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|    Livro     |    |   Revista    |
+--------------+    +--------------+
| - autor :    |    | - edicao :   |
|     String   |    |     int      |
+--------------+    +--------------+
| + Livro(     |    | + Revista(   |
|   titulo:Str,|    |   titulo:Str,|
|   ano:int,   |    |   ano:int,   |
|   autor:Str) |    |   edicao:int)|
| + getAutor() |    | + getEdicao()|
|     : String |    |     : int    |
| + setAutor(  |    | + setEdicao( |
|   autor:Str) |    |   edicao:int)|
|     : void   |    |     : void   |
| + @Override  |    | + @Override  |
|   calcular-  |    |   calcular-  |
|   PrazoEm-   |    |   PrazoEm-   |
|   prestimo() |    |   prestimo() |
|     : int    |    |     : int    |
| + @Override  |    | + @Override  |
|   exibirIn-  |    |   exibirIn-  |
|   formacoes()|    |   formacoes()|
|     : void   |    |     : void   |
+--------------+    +--------------+