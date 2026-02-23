# Sunat-Consulta Microservice

---

## Guia de ejecucion del proyecto

1. **Configurar el Token de Decolecta:**
   - Abre el archivo `src/main/resources/application.properties`.
   - Modifica la propiedad `decolecta.api.token` con tu token válido:
     ```properties
     decolecta.api.token=Bearer TU_TOKEN_AQUI
     ```

2. Asegúrate de que tu base de datos PostgreSQL está corriendo:
   - Base de datos: `sunat_db`
   - Usuario: `tu usuario`
   - Contraseña: `tu contraseña` 
   
3. Ejecuta el microservicio desde tu IDE
  
4. La aplicación estará escuchando en el puerto por defecto: `http://localhost:8080`


## Pruebas en Postman

Abre Postman y crea las siguientes peticiones HTTP para verificar el funcionamiento:

### 1. Consultar y Guardar RUC (Caso de Éxito)
Este endpoint consulta a la Decolecta API, guarda la empresa en tu base de datos local y registra la consulta como exitosa.

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/sunat/ruc/20601030013`

**Evidencia:**
![Evidencia RUC válido (SUCCESS)](evidencias/ruc_valido_success.png)
![Evidencia RUC válido (SUCCESS)](evidencias/ruc_valido_success1.png)


### 2. Validar Error de RUC (Formato Incorrecto)
La API propia rechaza cualquier string que no tenga exactamente 11 dígitos.

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/sunat/ruc/123`

**Evidencia:**
![Evidencia RUC inválido (ERROR)](evidencias/ruc_invalido_error.png)

### 3. Validar Error del Proveedor Externo
Si envías un RUC de 11 dígitos pero que **no existe** en la SUNAT, el proveedor (Decolecta) devolverá un error y nuestra API lo propagará limpiamente.

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/sunat/ruc/00000000000`

**Evidencia:**
![Evidencia RUC inválido (ERROR)](evidencias/error_proveedor.png)

### 4. Consultar Historial de un RUC
Verifica cuántas veces y con qué éxito se ha consultado un RUC específico en la base de datos (se ordenan del más reciente al más antiguo).

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/sunat/ruc/20601030013/consultas`

**Evidencia:**
![Evidencia RUC inválido (ERROR)](evidencias/historial.png)