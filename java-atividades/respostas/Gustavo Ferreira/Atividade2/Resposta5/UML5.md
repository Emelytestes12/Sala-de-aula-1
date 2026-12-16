+-----------------------------------+
|           ContaBancaria           |
+-----------------------------------+
| - titular : String                |
| - saldo : double                  |
+-----------------------------------+
| + ContaBancaria(titular : String, |
|                 saldo : double)   |
| + getTitular() : String           |
| + setTitular(titular:String):void |
| + getSaldo() : double             |
| # setSaldo(saldo : double) : void |
| + depositar(valor : double) : void|
| + sacar(valor : double) : void    |
| + exibirSaldo() : void            |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
| ContaCorrente|    | ContaPoupanca|
+--------------+    +--------------+
| - taxaSaque :|    | - taxaRendi- |
|     double   |    |     mento:dbl|
+--------------+    +--------------+
| + ContaCor-  |    | + ContaPou-  |
|   rente(     |    |   panca(     |
|   tit:Str,   |    |   tit:Str,   |
|   saldo:dbl, |    |   saldo:dbl, |
|   taxa:dbl)  |    |   rend:dbl)  |
| + getTaxa-   |    | + getTaxa-   |
|   Saque()    |    |   Rendimento()|
|     : double |    |     : double |
| + setTaxa-   |    | + setTaxa-   |
|   Saque(dbl) |    |   Rendimento(|
|     : void   |    |   dbl):void  |
| + @Override  |    | + @Override  |
|   sacar(     |    |   sacar(     |
|   valor:dbl) |    |   valor:dbl) |
|     : void   |    |     : void   |
+--------------+    +--------------+