package views;

import data.Persistencia;
import domain.Vehiculo;
import domain.VehiculoTipo;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

public class Controlador {
    
    public static ArrayList<VehiculoViewModel> getVehiculos(){
        ArrayList<VehiculoViewModel> vehiculos = new ArrayList<>();
        for(Vehiculo vehiculo : Persistencia.getVehiculos()) {
            vehiculos.add(new VehiculoViewModel(vehiculo));
        }
        return vehiculos;
    }
    
    public static double[] calcularConsumos(Map<String, Double> vehiculos){
        double consumoElectricos = 0;
        double consumoCombustible= 0;
        for(Map.Entry<String, Double> entry : vehiculos.entrySet()){
            if (entry.getKey() == null || entry.getKey().isEmpty()) continue;

            Optional<Vehiculo> vOpt = Persistencia.getVehiculo(entry.getKey());

            if(vOpt.isPresent()){ 
                Vehiculo v = vOpt.get();
                double consumo = v.calcularConsumo(entry.getValue());

                if(v.esDe(VehiculoTipo.ELECTRICO)) consumoElectricos += consumo;
                if(v.esDe(VehiculoTipo.COMBUSTIBLE)) consumoCombustible += consumo;
            }
        }
        return new double[] {consumoElectricos, consumoCombustible};
    }
}
