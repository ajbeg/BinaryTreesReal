package BinarySearchTree;

/**
 * Beschreiben Sie hier die Klasse Benutzerverwaltung.
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Benutzerverwaltung
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private BinarySearchTree<Benutzerprofil> benutzerBaum;

    /**
     * Konstruktor für Objekte der Klasse Benutzerverwaltung
     */
    public Benutzerverwaltung()
    {
        // Instanzvariable initialisieren
        benutzerBaum = new BinarySearchTree<Benutzerprofil>();
    }

    public void neuenNutzerAnlegen(String pBenutzername, String pPw)
    {

        Benutzerprofil b= new Benutzerprofil(pBenutzername,pPw);
        benutzerBaum.insert(b);


    }

    public void benutzerLoeschen(String pBenutzername, String pPw)
    {
        Benutzerprofil a = new Benutzerprofil(pBenutzername, pPw);
        benutzerBaum.remove(a);


    }

    public boolean profilVorhanden(String pBenutzername, String pPw)
    {
        Benutzerprofil c= new Benutzerprofil(pBenutzername, pPw);
        benutzerBaum.search(c);
        if(benutzerBaum.getContent()!= null)
        {
            return true;
        }else{
            return false;

        }

    }
}