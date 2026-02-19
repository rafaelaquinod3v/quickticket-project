package sv.com.quickticket.api;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

public class ModulithTest {
    // Cargamos la definición de todos los módulos de la aplicación
    ApplicationModules modules = ApplicationModules.of(ApiApplication.class);

    @Test
    void verifyModules() {
        // 1. Verifica que no haya dependencias cíclicas
        // 2. Verifica que se respeten los NamedInterfaces y paquetes públicos
        modules.verify();
    }

    @Test
    void writeDocumentation() {
        // Opcional: Genera diagramas de componentes y documentación en target/modulith-docs
        new Documenter(modules).writeModulesAsPlantUml()
                .writeIndividualModulesAsPlantUml();
    }
}
