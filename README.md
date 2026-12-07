PREGUNTAS DE REPASO


a) Si quita throws SaldoInsuficienteException de la interface OperacionesBancarias pero lo deja en CuentaAhorros, ¿el código compila? ¿Por qué?

El código no compilara. Porque SaldoInsuficienteException hereda de Exception, siendo una excepción verificada que debe declararse mediante throws. Al quitarla de la interfaz, el método retirar ya no contempla esa excepción. Por eso, cuando CuentaAhorros intenta incluirla nuevamente al sobrescribir el método, Java detecta que no coincide con lo establecido en la interfaz y genera un error de compilación.

b)¿Por qué depositar un monto negativo no obliga a usar try-catch y retirar sí?

Al depositar un monto negativo se lanza MontoInvalidoException, que hereda de RuntimeException (unchecked): Java no obliga a manejarla con try-catch, porque se considera un fallo de lógica o de uso incorrecto por parte del programador que puede evitarse validando el dato antes de invocar el método. Por eso, basta con utilizar throw dentro de depositar().

Al retirar dinero se puede generar SaldoInsuficienteException, que hereda de Exception (checked). Como quedarse sin saldo es una situación normal del negocio que puede pasar aunque los datos enviados estén bien escritos, Java obliga a controlar esta excepción para prevenir fallos durante una operación bancaria. Por eso, el método retirar() usa la palabra throws para advertir que el dinero puede no alcanzar, y quien lo invoque debe usar un bloque try-catch para atrapar el problema y como mostrar un aviso en pantalla en lugar de dejar que el sistema se detenga de golpe.

c)	Si en el main coloca catch (Exception e) antes de catch (SaldoInsuficienteException e), ¿qué ocurre?

El programa presentará un error de compilación y no podrá ejecutarse, ya que Java evalúa los bloques catch de forma secuencial de arriba hacia abajo. Debido a que Exception es la clase general que abarca y captura cualquier tipo de error —incluido RuntimeException—, ubicarla al inicio provoca que acapare todas las excepciones, dejando al segundo bloque completamente inalcanzable y sin posibilidad de ejecutarse jamás; por esta razón, la regla en Java exige ordenar las capturas desde la excepción más específica hasta la más general.

d)	¿Por qué la clase no debe tener un método setSaldo()?

Para proteger los datos de la cuenta mediante el encapsulamiento. Si existiera un setSaldo(), cualquier parte del programa podría modificar el saldo sin respetar las reglas bancarias, como validar montos positivos, comprobar si hay dinero suficiente, cobrar la comisión de $5 cuando el saldo baja de $100 y respetar el límite de sobregiro de -$500. Por eso, el saldo solo debe modificarse mediante depositar(), retirar() y transferir().

e)	Cuando el constructor lanza IllegalArgumentException, ¿la variable del main queda con un objeto a medio crear? Explique qué pasa con la expresión new.

No, la variable del main conserva el valor que tenía antes de intentar la creación. Esto sucede porque, si el constructor lanza IllegalArgumentException, la creación del objeto se interrumpe y la asignación nunca se realiza. El espacio reservado en memoria queda disponible para que Java lo libere mediante el recolector de basura.
