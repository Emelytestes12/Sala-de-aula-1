+-----------------------------------+
|              Produto              |
+-----------------------------------+
| - nome : String                   |
| - preco : double                  |
+-----------------------------------+
| + Produto(nome : String,          |
|           preco : double)         |
| + getNome() : String              |
| + setNome(nome : String) : void   |
| + getPreco() : double             |
| + setPreco(preco : double) : void |
| + calcularDesconto() : double     |
| + exibirProduto() : void          |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
| ProdutoEle-  |    | ProdutoAli-  |
| tronico      |    | menticio     |
+--------------+    +--------------+
| - garantia-  |    | - dataVali-  |
|     Meses:int|    |     dade:Str |
+--------------+    +--------------+
| + ProdutoEle-|    | + ProdutoAli-|
|   tronico(   |    |   menticio(  |
|   nome:Str,  |    |   nome:Str,  |
|   preco:     |    |   preco:     |
|   double,    |    |   double,    |
|   garantia:  |    |   validade:  |
|   int)       |    |   Str)       |
| + getGaran- |    | + getDataVa- |
|   tiaMeses() |    |   lidade()   |
|     : int    |    |     : String |
| + setGaran-  |    | + setDataVa- |
|   tiaMeses(  |    |   lidade(    |
|   int):void  |    |   Str):void  |
| + @Override  |    | + @Override  |
|   calcular-  |    |   calcular-  |
|   Desconto() |    |   Desconto() |
|     : double |    |     : double |
| + @Override  |    | + @Override  |
|   exibirPro- |    |   exibirPro- |
|   duto()     |    |   duto()     |
|     : void   |    |     : void   |
+--------------+    +--------------+