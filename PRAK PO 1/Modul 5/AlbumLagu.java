public class AlbumLagu {
    String judul;
    String artis;
    int TahunRilis;

    //Konstruktor
    public AlbumLagu(String judul, String artis, int TahunRilis) {
        this.judul = judul;
        this.artis = artis;
        this.TahunRilis = TahunRilis;
    }
    
    public String infoJudul() {
        return (judul);
        }

    public String infoArtis() {
        return (artis);
        }
    
        public int infoTahunRilis() {
            return (TahunRilis);
            }

        public static void main (String [] args) {
            AlbumLagu album = new AlbumLagu("Sigma Boy", "Setya Ganteng", 2026);
            System.out.println("Judul Album = " + album.infoJudul());
            System.out.println("Artisnya = " + album.infoArtis());
            System.out.println("Tahun Rilisnya = " + album.infoTahunRilis());
        }
}
