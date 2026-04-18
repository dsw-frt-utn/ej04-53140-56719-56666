package domain;

import java.time.LocalDate;

public class VehiculoCombustible extends Vehiculo {
   private double kilometrosPorLitro;
    private double litrosExtra;

    public VehiculoCombustible(String patente, Marca marca, String modelo, int anio, double capacidadCarga,
                               Sucursal sucursal, double kilometrosPorLitro, double litrosExtra) {
        super(VehiculoTipo.COMBUSTIBLE, patente, marca, modelo, anio, capacidadCarga, sucursal);
        this.kilometrosPorLitro = kilometrosPorLitro;
        this.litrosExtra = litrosExtra;
    }
    
     public double getKilometrosPorLitro() {
        return kilometrosPorLitro;
    }

    public double getLitrosExtra() {
        return litrosExtra;
    }

    @Override
    public double calcularConsumo(double kilometros) 
    {
        double consumoBase = kilometros / this.kilometrosPorLitro;
        double consumoExtra = 0;
        
        if (this.anio <= 2021) 
        { 
            consumoExtra = (kilometros / 15) * this.litrosExtra;
        }
        return consumoBase + consumoExtra;
    }
}
