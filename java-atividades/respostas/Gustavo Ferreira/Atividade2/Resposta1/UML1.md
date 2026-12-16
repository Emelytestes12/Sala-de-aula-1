+-----------------------------------+
|            Funcionario            |
+-----------------------------------+
| - nome : String                   |
| - salario : double                |
+-----------------------------------+
| + Funcionario(nome : String,      |
|               salario : double)   |
| + getNome() : String              |
| + setNome(nome : String) : void   |
| + getSalario() : double           |
| + setSalario(salario : double)    |
|     : void                        |
| + calcularSalario() : double      |
| + exibirDados() : void            |
+-----------------------------------+
                 ^
                 | (herança / extends)
       +---------+---------+
       |                   |
+--------------+    +--------------+
|   Gerente    |    |   Vendedor   |
+--------------+    +--------------+
| - bonus :    |    | - comissao : |
|     double   |    |     double   |
+--------------+    +--------------+
| + Gerente(   |    | + Vendedor(  |
|   nome:Str,  |    |   nome:Str,  |
|   sal:double,|    |   sal:double,|
|   bonus:     |    |   comissao:  |
|   double)    |    |   double)    |
| + getBonus() |    | + getComis-  |
|     : double |    |   sao()      |
| + setBonus(  |    |     : double |
|   bonus:     |    | + setComis-  |
|   double)    |    |   sao(comis- |
|     : void   |    |   sao:double)|
| + @Override  |    |     : void   |
|   calcularSa-|    | + @Override  |
|   lario()    |    |   calcularSa-|
|     : double |    |   lario()    |
| + @Override  |    |     : double |
|   exibirDa-  |    | + @Override  |
|   dos()      |    |   exibirDa-  |
|     : void   |    |   dos()      |
|              |    |     : void   |
+--------------+    +--------------+