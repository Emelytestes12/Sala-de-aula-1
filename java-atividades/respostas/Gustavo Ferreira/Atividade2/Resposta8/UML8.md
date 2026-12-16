+-----------------------------------+
|             Pagamento             |
+-----------------------------------+
| - valor : double                  |
+-----------------------------------+
| + Pagamento(valor : double)       |
| + getValor() : double             |
| + setValor(valor : double) : void |
| + processarPagamento() : void     |
| + exibirComprovante() : void      |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
| PagamentoPix |    | PagamentoCar-|
|              |    | tao          |
+--------------+    +--------------+
| - chavePix : |    | - numeroPar- |
|     String   |    |     celas:int|
+--------------+    +--------------+
| + Pagamento- |    | + Pagamento- |
|   Pix(       |    |   Cartao(    |
|   valor:dbl, |    |   valor:dbl, |
|   chave:Str) |    |   parcelas:  |
| + getChave-  |    |   int)       |
|   Pix()      |    | + getNumero- |
|     : String |    |   Parcelas() |
| + setChave-  |    |     : int    |
|   Pix(Str)   |    | + setNumero- |
|     : void   |    |   Parcelas(  |
| + @Override  |    |   int):void  |
|   processar- |    | + @Override  |
|   Pagamento()|    |   processar- |
|     : void   |    |   Pagamento()|
| + @Override  |    |     : void   |
|   exibirCom- |    | + @Override  |
|   provante() |    |   exibirCom- |
|     : void   |    |   provante() |
|              |    |     : void   |
+--------------+    +--------------+