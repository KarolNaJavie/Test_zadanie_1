package org.example;

import java.time.LocalDate;

//Id_lekarza	Id_pacjenta	Data_wizyty
public class Wizyta {
    private long idLekarza;
    private long idPacjenta;
    private LocalDate data;

    public Wizyta(long idLekarza, long idPacjenta, LocalDate data) {
        this.idLekarza = idLekarza;
        this.idPacjenta = idPacjenta;
        this.data = data;
    }

    @Override
    public String toString() {
        return "Wizyta{" +
                "idlekarza=" + idLekarza +
                ", idPacjenta=" + idPacjenta +
                ", data=" + data +
                '}';
    }

    public long getIdLekarza() {
        return idLekarza;
    }

    public void setIdLekarza(long idlekarza) {
        this.idLekarza = idlekarza;
    }

    public long getIdPacjenta() {
        return idPacjenta;
    }

    public void setIdPacjenta(long idPacjenta) {
        this.idPacjenta = idPacjenta;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
