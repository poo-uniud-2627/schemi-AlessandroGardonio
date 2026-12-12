// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno io = partita.getTurno();
        Mossa vincePiccolo = null;
        Mossa blocca = null;
        Mossa qualunque = null;
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        Mossa mossa = new Mossa(rg, cg, r, c);
                        if (vinceTrisPiccolo(partita, mossa, io)) {
                            if (vincePartita(partita, mossa, io)) return mossa;
                            vincePiccolo = mossa;
                        }
                        if (vinceTrisPiccolo(partita, mossa, io.altro())) blocca = mossa;
                        qualunque = mossa;
                    }
                }
            }
        }
        if (vincePiccolo != null) return vincePiccolo;
        if (blocca != null) return blocca;
        return qualunque;
    }

    /** Vero se segno, giocando quella mossa, farebbe tris nel tris piccolo. Prova su una copia. */
    private boolean vinceTrisPiccolo(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(mossa.rigaGrande(), mossa.colonnaGrande(), r, c);
                if (s != null) copia.metti(r, c, s);
            }
        }
        copia.metti(mossa.riga(), mossa.colonna(), segno);
        return copia.tris() == segno;
    }

    /** Vero se segno, vincendo il tris piccolo di quella mossa, vincerebbe la partita. */
    private boolean vincePartita(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> vincitori = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno v = partita.getVincitore(rg, cg);
                if (v != null) vincitori.metti(rg, cg, v);
            }
        }
        vincitori.metti(mossa.rigaGrande(), mossa.colonnaGrande(), segno);
        return vincitori.tris() == segno;
    }
}
