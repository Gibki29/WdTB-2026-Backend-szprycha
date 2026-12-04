package pl.wsb.szprycha.inventory.repository;

/** Projekcja dla P3: jeden wiersz zestawienia zużycia części. */
public interface PartUsage {
    String getPartName();   // nazwa części
    long getOrders();       // w ilu zleceniach użyto części (count → long)
    Long getPieces();       // łączna liczba sztuk (sum po polu Integer → Long)
}
