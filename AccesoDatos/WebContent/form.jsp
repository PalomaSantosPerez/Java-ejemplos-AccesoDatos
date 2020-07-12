<html>
    <head>
        <title>Calculadora</title>
    </head>

    <body>
        <h1>Operaciones básicas</h1>
        <hr>

        <form action="resultado.jsp" method="POST">
            <p>Introduzca el primer valor:
                <input type="text" name="num1" size="25"></p>
            <br>
            <p>Introduzca el segundo valor:
                <input type="text" name="num2" size="25"></p>
            <br>

            <b>Seleccione una opción</b><br>
            <input type="radio" name="operacion" value ="add">Suma<br>
            <input type="radio" name="operacion" value ="sub">Resta<br>
            <input type="radio" name="operacion" value ="multi">Multiplicación<br>
            <input type="radio" name="operacion" value ="div">División<br>
            <p>
                <input type="submit" value="Enviar">
                <input type="reset" value="Borrar"></p>

        </form>
    </body>
</html>