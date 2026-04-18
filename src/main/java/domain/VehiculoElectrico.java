package domain;

public class VehiculoElectrico extends Vehiculo {
   private double kwhBase;

    public VehiculoElectrico(String patente, Marca marca, String modelo, int anio, double capacidadCarga,
                             Sucursal sucursal, double kwhBase) {
        super(VehiculoTipo.ELECTRICO, patente, marca, modelo, anio, capacidadCarga, sucursal);
        this.kwhBase = kwhBase;
    }

    
    @Override
    public double calcularConsumo(double kilometros) 
    {   
        double total = (this.kwhBase / 100) * kilometros;
        
        if (this.capacidadCarga > 1200) 
        { 
            total += total * 0.15; 
        }
        return total;
    }    
}
