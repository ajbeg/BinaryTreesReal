package BinarySearchTree;

import static java.lang.StringUTF16.compareTo;

/**
 * Beschreiben Sie hier die Klasse Benutzerprofil.
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Benutzerprofil implements ComparableContent<Benutzerprofil>
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private String benutzername;
    private String passwort;

    /**
     * Konstruktor für Objekte der Klasse Benutzerprofil
     */
    public Benutzerprofil(String pBenutzername, String pw)
    {
        benutzername= pBenutzername;
        passwort= pw;

        // Instanzvariable initialisieren

    }

    public boolean isGreater(Benutzerprofil pk)
    {
        return benutzername.compareTo(pk.benutzername)>0;
    }

    public boolean isLess(Benutzerprofil pk)
    {
        return benutzername.compareTo(pk.benutzername)<0;
    }

    public boolean isEqual(Benutzerprofil pk)
    {
        return benutzername.compareTo(pk.benutzername)==0;
    }

    public String gibBenutzername()
    {
        // tragen Sie hier den Code ein
        return benutzername;
    }
}