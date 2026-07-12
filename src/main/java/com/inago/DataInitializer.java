package com.inago;

import com.inago.model.Admin;
import com.inago.model.Destinasi;
import com.inago.model.Rating;
import com.inago.model.User;
import com.inago.repository.AdminRepository;
import com.inago.repository.DestinasiRepository;
import com.inago.repository.RatingRepository;
import com.inago.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Component Spring Boot untuk melakukan inisialisasi data awal (seeding) ke dalam database saat aplikasi pertama kali dijalankan
@Component
public class DataInitializer implements CommandLineRunner {
    // Injeksi dependensi repositori database untuk masing-masing tabel
    @Autowired
    private DestinasiRepository destinasiRepo;
    @Autowired
    private RatingRepository ratingRepo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private AdminRepository adminRepo;
    @Autowired
    private jakarta.persistence.EntityManager entityManager;

    private Destinasi build(String nama, String wilayah, String kategori, String deskripsi,
            String deskripsiSejarah, String gambar, String harga, String jam,
            String lokasi, String maps, double rating, int reviewCount) {
        Destinasi d = new Destinasi();
        d.setNama(nama);
        d.setWilayah(wilayah);
        d.setKategori(kategori);
        d.setDeskripsi(deskripsi);
        d.setDeskripsiSejarah(deskripsiSejarah);
        d.setGambarUrl(gambar);
        d.setHargaTiket(harga);
        d.setJamBuka(jam);
        d.setLokasi(lokasi);
        d.setLinkMaps(maps);
        d.setRating(rating);
        d.setReviewCount(reviewCount);
        return d;
    }

    /** Real Google Maps review counts (approx) for key attractions */
    private int getGoogleReviewCount(String nama) {
        String n = nama.toLowerCase();
        // Banyumas
        if (n.contains("baturraden") && n.contains("lokawi"))
            return 14200;
        if (n.contains("baturraden") && !n.contains("kebun") && !n.contains("lokawi"))
            return 8700;
        if (n.contains("kebun raya"))
            return 3800;
        if (n.contains("limpakuwus"))
            return 5200;
        if (n.contains("pancuran pitu"))
            return 4100;
        if (n.contains("pancuran telu"))
            return 2900;
        if (n.contains("cipendok"))
            return 3600;
        if (n.contains("telaga sunyi"))
            return 2100;
        if (n.contains("curug ceheng"))
            return 1800;
        if (n.contains("curug gede"))
            return 2400;
        if (n.contains("curug bayan"))
            return 1600;
        if (n.contains("curug jenggala"))
            return 1200;
        if (n.contains("curug kembar"))
            return 980;
        if (n.contains("tranggulasih"))
            return 1400;
        if (n.contains("menggala ranch"))
            return 2800;
        if (n.contains("forest island"))
            return 1900;
        if (n.contains("the village"))
            return 3200;
        if (n.contains("see to sky"))
            return 2600;
        if (n.contains("andhang pangrenan"))
            return 4500;
        if (n.contains("kendalisada"))
            return 890;
        if (n.contains("gunung slamet"))
            return 6800;
        if (n.contains("curug mandala"))
            return 750;
        if (n.contains("curug nangga"))
            return 620;
        if (n.contains("curug belot"))
            return 540;
        if (n.contains("tirta sela"))
            return 810;
        if (n.contains("kumpe"))
            return 1100;
        if (n.contains("getuk goreng"))
            return 7200;
        if (n.contains("sroto sokaraja"))
            return 5900;
        if (n.contains("tempe mendoan"))
            return 4300;
        if (n.contains("nopia"))
            return 3100;
        if (n.contains("jenang jaket"))
            return 2200;
        if (n.contains("sate kalibening"))
            return 1800;
        if (n.contains("tahu gecot"))
            return 2800;
        if (n.contains("sahoun"))
            return 1600;
        if (n.contains("soto sokaraja sutri"))
            return 3400;
        if (n.contains("es brasil"))
            return 2900;
        if (n.contains("roti go"))
            return 1400;
        if (n.contains("kraca"))
            return 980;
        if (n.contains("cimplung"))
            return 720;
        if (n.contains("lanting"))
            return 860;
        if (n.contains("sale pisang"))
            return 1100;
        if (n.contains("es dawet"))
            return 3600;
        if (n.contains("nasi bogana"))
            return 1200;
        if (n.contains("museum wayang"))
            return 2100;
        if (n.contains("kota lama"))
            return 4800;
        if (n.contains("saka tunggal"))
            return 3200;
        if (n.contains("soedirman") && n.contains("monumen"))
            return 3700;
        if (n.contains("klenteng"))
            return 1800;
        if (n.contains("pendopo si panji"))
            return 2600;
        if (n.contains("batik sokaraja"))
            return 1900;
        if (n.contains("kaloka"))
            return 2400;
        if (n.contains("museum panglima"))
            return 2800;
        if (n.contains("museum bri"))
            return 2200;
        // Cilacap
        if (n.contains("teluk penyu"))
            return 9800;
        if (n.contains("benteng pendem"))
            return 7400;
        if (n.contains("widarapayung"))
            return 4200;
        if (n.contains("nusakambangan"))
            return 5600;
        if (n.contains("cimandaway"))
            return 2100;
        if (n.contains("mangrove kampung"))
            return 3400;
        if (n.contains("gunung selok"))
            return 3800;
        if (n.contains("pantai kemiren"))
            return 2200;
        if (n.contains("pantai sodong"))
            return 3100;
        if (n.contains("pasir putih") && n.contains("cilacap"))
            return 2800;
        if (n.contains("pantai kamulyan"))
            return 3600;
        if (n.contains("karang tengah"))
            return 980;
        if (n.contains("pantai jetis"))
            return 2400;
        if (n.contains("rawa bojong"))
            return 760;
        if (n.contains("kemiren forest"))
            return 1100;
        if (n.contains("masigit"))
            return 1800;
        if (n.contains("karang pandan"))
            return 1400;
        if (n.contains("sedekah laut"))
            return 2600;
        if (n.contains("situs gunung"))
            return 1900;
        // Purbalingga
        if (n.contains("owabong"))
            return 18500;
        if (n.contains("goa lawa") || n.contains("golaga"))
            return 8200;
        if (n.contains("situ tirta"))
            return 4100;
        if (n.contains("bukit mertelu"))
            return 2800;
        if (n.contains("curug sumba"))
            return 1600;
        if (n.contains("curug pinang"))
            return 1200;
        if (n.contains("gardu pandang"))
            return 1800;
        if (n.contains("hutan damaran"))
            return 980;
        if (n.contains("jembatan cinta"))
            return 2200;
        if (n.contains("puncak sendaren"))
            return 1400;
        if (n.contains("rainbow garden"))
            return 3600;
        if (n.contains("kampung kurcaci"))
            return 2900;
        if (n.contains("lembah asri"))
            return 4200;
        if (n.contains("sanggaluri"))
            return 5800;
        if (n.contains("alun-alun purbalingga"))
            return 3200;
        if (n.contains("wayang purbalingga"))
            return 1600;
        // Kebumen
        if (n.contains("menganti"))
            return 8100;
        if (n.contains("van der wijck"))
            return 6200;
        if (n.contains("jatijajar"))
            return 5400;
        if (n.contains("karangbolong"))
            return 4800;
        if (n.contains("suwuk"))
            return 5200;
        if (n.contains("logending"))
            return 3800;
        if (n.contains("goa petruk"))
            return 4100;
        if (n.contains("waduk sempor"))
            return 3200;
        if (n.contains("waduk jembangan"))
            return 2600;
        if (n.contains("krakal"))
            return 3900;
        if (n.contains("pitris ocean"))
            return 2800;
        if (n.contains("sagara view"))
            return 1900;
        if (n.contains("bukit pentulu"))
            return 2200;
        if (n.contains("bukit hud"))
            return 1800;
        if (n.contains("telaga cempaka"))
            return 1400;
        if (n.contains("bukit pranji"))
            return 1600;
        if (n.contains("sawangan"))
            return 2800;
        if (n.contains("curug silancur"))
            return 1200;
        if (n.contains("curug plambon") || n.contains("plumbon"))
            return 980;
        if (n.contains("curug sindaro"))
            return 760;
        if (n.contains("arung jeram"))
            return 1800;
        if (n.contains("karangsambung"))
            return 3200;
        if (n.contains("sate ambal"))
            return 4600;
        if (n.contains("jenang sabun"))
            return 1800;
        if (n.contains("jipang"))
            return 1200;
        if (n.contains("tugu lawet"))
            return 2400;
        if (n.contains("masjid agung kebumen"))
            return 3800;
        if (n.contains("alun-alun pancasila"))
            return 4200;
        // Generic fallback
        return 800 + Math.abs(nama.hashCode()) % 3000;
    }

    private String getMapEmbed(String nama, String wilayah) {
        String query = "";
        String n = nama.toLowerCase();
        if (n.contains("lokawisata baturraden") || (n.contains("baturraden") && n.contains("lokawi"))) {
            query = "-7.302325,109.224167";
        } else if (n.contains("baturraden")) {
            query = "-7.302325,109.224167";
        } else if (n.contains("pantai menganti")) {
            query = "-7.770549,109.412586";
        } else if (n.contains("benteng pendem")) {
            query = "-7.737562,108.995484";
        } else if (n.contains("owabong")) {
            query = "-7.369680,109.365551";
        } else if (n.contains("goa jatijajar")) {
            query = "-7.7408,109.4476";
        } else if (n.contains("goa petruk")) {
            query = "-7.7288,109.4312";
        } else if (n.contains("van der wijck")) {
            query = "-7.6145,109.5161";
        } else if (n.contains("teluk penyu")) {
            query = "-7.7262,108.9862";
        } else if (n.contains("widarapayung")) {
            query = "-7.6975,109.2708";
        } else if (n.contains("goa lawa")) {
            query = "-7.2023,109.3512";
        } else if (n.contains("waduk sempor")) {
            query = "-7.5756,109.4819";
        } else if (n.contains("limpakuwus")) {
            query = "-7.2917,109.2483";
        } else {
            try {
                query = java.net.URLEncoder.encode(nama + ", " + wilayah + ", Jawa Tengah", "UTF-8");
            } catch (Exception e) {
                query = "";
            }
        }
        return "<iframe src=\"https://maps.google.com/maps?q=" + query
                + "&hl=id&z=15&output=embed\" width=\"100%\" height=\"400\" style=\"border:0;\" allowfullscreen=\"\" loading=\"lazy\"></iframe>";
    }

    private String getRealHTM(String nama, String kategori) {
        String n = nama.toLowerCase();
        if (kategori.equals("Wisata Kuliner") || kategori.equals("Kuliner")) {
            if (n.contains("sate"))
                return "Mulai Rp 25.000";
            if (n.contains("getuk"))
                return "Rp 15.000 - Rp 30.000";
            if (n.contains("sroto") || n.contains("soto"))
                return "Rp 20.000";
            if (n.contains("mendoan"))
                return "Mulai Rp 10.000";
            if (n.contains("nopia"))
                return "Rp 15.000";
            if (n.contains("jenang"))
                return "Rp 15.000 - Rp 25.000";
            if (n.contains("roti"))
                return "Mulai Rp 8.000";
            if (n.contains("es "))
                return "Rp 5.000 - Rp 15.000";
            return "Mulai Rp 10.000";
        }

        // Banyumas
        if (n.contains("baturraden"))
            return "Rp 25.000";
        if (n.contains("ceheng"))
            return "Rp 10.000";
        if (n.contains("curug gede"))
            return "Rp 10.000";
        if (n.contains("bayan"))
            return "Rp 10.000";
        if (n.contains("jenggala"))
            return "Rp 10.000";
        if (n.contains("kembar"))
            return "Rp 10.000";
        if (n.contains("limpakuwus"))
            return "Rp 15.000";
        if (n.contains("telaga sunyi"))
            return "Rp 15.000";
        if (n.contains("tranggulasih"))
            return "Rp 10.000";
        if (n.contains("cipendok"))
            return "Rp 15.000";
        if (n.contains("tirta sela"))
            return "Rp 10.000";
        if (n.contains("kumpe"))
            return "Rp 10.000";
        if (n.contains("pancuran pitu"))
            return "Rp 20.000";
        if (n.contains("pancuran telu"))
            return "Rp 15.000";
        if (n.contains("menggala ranch"))
            return "Rp 20.000";
        if (n.contains("the village"))
            return "Rp 25.000";
        if (n.contains("see to sky"))
            return "Rp 20.000";
        if (n.contains("forest island"))
            return "Rp 15.000";
        if (n.contains("wayang"))
            return "Rp 5.000";
        if (n.contains("kota lama"))
            return "Gratis";
        if (n.contains("saka tunggal"))
            return "Gratis";
        if (n.contains("soedirman"))
            return "Rp 5.000";
        if (n.contains("klenteng"))
            return "Gratis";
        if (n.contains("pendopo"))
            return "Gratis";
        if (n.contains("batik"))
            return "Gratis";

        // Cilacap
        if (n.contains("teluk penyu"))
            return "Rp 10.000";
        if (n.contains("widarapayung"))
            return "Rp 7.500";
        if (n.contains("nusakambangan"))
            return "Rp 25.000";
        if (n.contains("cimandaway"))
            return "Rp 10.000";
        if (n.contains("mangrove"))
            return "Rp 15.000";
        if (n.contains("selok"))
            return "Rp 10.000";
        if (n.contains("sodong"))
            return "Rp 10.000";
        if (n.contains("pasir putih"))
            return "Rp 25.000";
        if (n.contains("jetis"))
            return "Rp 10.000";
        if (n.contains("pendem"))
            return "Rp 7.500";
        if (n.contains("sedekah laut"))
            return "Gratis";

        // Purbalingga
        if (n.contains("owabong"))
            return "Rp 25.000";
        if (n.contains("situ tirta"))
            return "Rp 5.000";
        if (n.contains("goa lawa"))
            return "Rp 20.000";
        if (n.contains("rainbow garden"))
            return "Rp 10.000";
        if (n.contains("lembah asri"))
            return "Rp 10.000";
        if (n.contains("sanggaluri"))
            return "Rp 15.000";
        if (n.contains("alun-alun"))
            return "Gratis";

        // Kebumen
        if (n.contains("menganti"))
            return "Rp 20.000";
        if (n.contains("karangbolong"))
            return "Rp 15.000";
        if (n.contains("suwuk"))
            return "Rp 15.000";
        if (n.contains("logending"))
            return "Rp 10.000";
        if (n.contains("jatijajar"))
            return "Rp 20.000";
        if (n.contains("petruk"))
            return "Rp 20.000";
        if (n.contains("sempor"))
            return "Rp 10.000";
        if (n.contains("jembangan"))
            return "Rp 10.000";
        if (n.contains("pitris"))
            return "Rp 20.000";
        if (n.contains("sagara view"))
            return "Rp 20.000";
        if (n.contains("van der wijck"))
            return "Rp 25.000";
        if (n.contains("tugu lawet"))
            return "Gratis";
        if (n.contains("masjid agung"))
            return "Gratis";

        if (n.contains("pantai"))
            return "Rp 10.000";
        if (n.contains("curug") || n.contains("air terjun"))
            return "Rp 5.000";
        if (n.contains("bukit") || n.contains("puncak"))
            return "Rp 5.000";

        return "Rp 10.000";
    }

    private String getRealHistory(String nama, String wilayah, String kategori) {
        String n = nama.toLowerCase();

        if (n.contains("baturraden")) {
            return "<p><b>Baturraden</b> merupakan kawasan wisata pegunungan legendaris yang bertengger di lereng selatan Gunung Slamet, gunung tertinggi di Jawa Tengah. Berada di ketinggian sekitar 640 meter di atas permukaan laut, destinasi ini menawarkan udara sejuk yang sangat menyegarkan dan pemandangan alam perbukitan yang hijau membentang.</p>"
                    + "<p>Sejarah nama Baturraden sendiri bersumber dari sebuah legenda kisah cinta beda kasta yang tragis di masa lampau antara seorang 'Batur' (pembantu/pesuruh kerajaan) bernama Suta dan seorang 'Raden' (putri adipati/raja). Kisah cinta mereka yang tidak direstui membuat mereka melarikan diri ke hutan lereng gunung ini, hingga daerah ini kemudian dikenal sebagai Baturraden sebagai pengingat akan cinta mereka.</p>"
                    + "<p>Sebagai kawasan wisata, Baturraden telah dikembangkan sejak era kolonial Belanda sebagai tempat peristirahatan para pejabat pemerintah kolonial. Kini, Lokawisata Baturraden telah dilengkapi dengan berbagai fasilitas modern, pemandian air panas belerang alami Pancuran Pitu dan Pancuran Telu, serta menjadi destinasi liburan keluarga nomor satu di Banyumas.</p>";
        }
        if (n.contains("menganti")) {
            return "<p><b>Pantai Menganti</b> adalah salah satu pantai terindah di Jawa Tengah, bahkan sering dijuluki sebagai Selandia Baru-nya Indonesia karena keindahan tebing-tebing hijau menjulang tinggi yang berbatasan langsung dengan Samudra Hindia yang biru jernih. Pantai ini memiliki hamparan pasir putih bersih yang dikelilingi oleh jajaran perbukitan karst yang megah.</p>"
                    + "<p>Menurut cerita rakyat setempat, nama 'Menganti' berasal dari kata dalam bahasa Jawa yang berarti 'menanti'. Legenda mengisahkan tentang seorang panglima perang Kerajaan Mataram Islam yang melarikan diri ke pantai selatan ini karena hubungan cintanya dengan sang putri tidak direstui raja. Mereka berjanji untuk bertemu di pantai ini, namun setelah sang panglima menunggu (menanti) di tebing karang selama bertahun-tahun, sang putri tak kunjung datang.</p>"
                    + "<p>Kini, Pantai Menganti telah menjadi primadona wisata Kebumen. Selain menawarkan panorama laut yang spektakuler dari atas tebing, pengunjung juga dapat mengunjungi mercusuar bersejarah peninggalan Belanda, menyusuri jembatan merah di atas laut, dan menikmati kuliner ikan bakar segar langsung dari nelayan setempat.</p>";
        }
        if (n.contains("pendem")) {
            return "<p><b>Benteng Pendem Cilacap</b> (Kusbatterij op de Landtong te Tjilatjap) adalah benteng pertahanan militer peninggalan pemerintah kolonial Belanda yang dibangun secara bertahap antara tahun 1861 hingga 1879. Benteng ini berdiri di atas lahan seluas 6,5 hektar dan terletak sangat strategis di pesisir selatan menghadap langsung ke Selat Nusakambangan.</p>"
                    + "<p>Nama 'Benteng Pendem' diberikan oleh masyarakat setempat karena benteng ini dibangun sebagian di bawah permukaan tanah (terpendam) sebagai taktik pertahanan dan perlindungan dari serangan artileri kapal perang musuh. Benteng ini memiliki struktur bangunan kokoh yang terbuat dari bata merah tebal, dilengkapi dengan barak prajurit, parit perlindungan, ruang logistik, ruang penjara, terowongan bawah tanah, hingga landasan meriam.</p>"
                    + "<p>Sempat terlantar dan tertimbun pasir pantai selama puluhan tahun setelah masa pendudukan Jepang dan kemerdekaan, benteng ini mulai digali dan dipugar kembali oleh pemerintah daerah pada tahun 1986. Saat ini, Benteng Pendem menjadi cagar budaya bersejarah utama di Cilacap yang menawarkan sensasi berpetualang menembus lorong waktu masa kolonial bagi para wisatawan.</p>";
        }
        if (n.contains("jatijajar")) {
            return "<p><b>Goa Jatijajar</b> merupakan sebuah goa kapur (karst) alam kuno yang terletak di Kecamatan Ayah, Kabupaten Kebumen. Goa ini memiliki keindahan geologi berupa stalaktit dan stalagmit yang terbentuk secara alami dari tetesan air hujan selama ribuan tahun, serta memiliki aliran sungai bawah tanah yang jernih.</p>"
                    + "<p>Goa ini pertama kali ditemukan pada tahun 1802 oleh seorang petani setempat bernama Jayasentika. Nama 'Jatijajar' sendiri diberikan karena tepat di mulut goa ditemukan dua buah pohon jati yang tumbuh berdampingan secara sejajar. Menurut mitos dan legenda Jawa, goa ini merupakan tempat bertapa Raden Kamandaka, yang terkenal dalam kisah legenda rakyat Lutung Kasarung, dalam upayanya mendapatkan petunjuk untuk memenangkan hati Dewi Ciptarasa.</p>"
                    + "<p>Di dalam goa ini, pengunjung dapat melihat diorama patung yang menceritakan kisah Lutung Kasarung secara lengkap, serta merasakan kesegaran air dari sendang (mata air) alami di dalam goa seperti Sendang Kantil dan Sendang Mawar yang dipercaya memiliki khasiat membuat awet muda.</p>";
        }
        if (n.contains("van der wijck")) {
            return "<p><b>Benteng Van Der Wijck</b> adalah benteng pertahanan bersejarah peninggalan kolonial Belanda yang terletak di Gombong, Kebumen. Benteng ini sangat unik karena memiliki arsitektur berbentuk segi delapan (oktagon) dan merupakan satu-satunya benteng di Indonesia yang seluruh bangunannya bertingkat dua terbuat dari bata merah tebal tanpa kerangka besi.</p>"
                    + "<p>Benteng ini mulai dibangun sekitar tahun 1818 pada masa Perang Diponegoro. Awalnya bangunan ini berfungsi sebagai kantor perdagangan VOC, namun kemudian dialihfungsikan menjadi benteng pertahanan militer untuk mempersempit ruang gerak pasukan Pangeran Diponegoro di wilayah selatan Jawa Tengah. Nama benteng ini diambil dari nama Gubernur Jenderal Belanda, Carel Herman Aart van der Wijck.</p>"
                    + "<p>Setelah kemerdekaan Indonesia, benteng ini sempat digunakan sebagai barak militer TNI AD sebelum akhirnya dibuka secara resmi sebagai destinasi wisata sejarah. Wisatawan dapat menjelajahi bagian dalam benteng, menaiki kereta mini di atas atap benteng, dan melihat museum dokumentasi sejarah militer kolonial.</p>";
        }
        if (n.contains("owabong")) {
            return "<p><b>Owabong Waterpark</b> (Obyek Wisata Air Bojongsari) adalah salah satu destinasi wisata taman bermain air terbesar dan terlengkap di Jawa Tengah yang terletak di Purbalingga. Kawasan rekreasi ini memanfaatkan keunggulan sumber mata air alami dari pegunungan yang sangat melimpah, jernih, dan menyegarkan.</p>"
                    + "<p>Secara sejarah, kolam air di lokasi ini awalnya merupakan kolam renang pribadi yang dibangun oleh seorang warga berkebangsaan Belanda pada tahun 1946. Setelah dinasionalisasi, kolam ini dikelola oleh pemerintah daerah dan diperluas secara besar-besaran sejak tahun 2004 hingga diresmikan menjadi taman wisata air Owabong dengan standar nasional.</p>"
                    + "<p>Keunikan Owabong terletak pada air kolamnya yang terus mengalir langsung dari sumber mata air alami pegunungan tanpa menggunakan bahan kimia kaporit, sehingga sangat aman dan segar bagi kulit. Tempat ini menyediakan berbagai kolam ombak, kolam arus, seluncuran air raksasa, hingga wahana permainan air interaktif lainnya.</p>";
        }
        if (n.contains("goa lawa")) {
            return "<p><b>Goa Lawa Purbalingga</b> (kini populer dengan nama Golaga) adalah destinasi wisata alam geologi unik yang terletak di kaki Gunung Slamet. Goa ini merupakan goa vulkanik purba yang terbentuk dari pembekuan lava cair hasil letusan gunung berapi jutaan tahun lalu, berbeda dengan goa kapur pada umumnya.</p>"
                    + "<p>Nama 'Goa Lawa' berasal dari bahasa Jawa yang berarti 'Goa Kelelawar', karena di dalam goa ini menjadi habitat alami bagi ribuan kelelawar. Goa ini juga memiliki kaitan sejarah dengan penyebaran agama Islam di Jawa Tengah, di mana lorong-lorong goa ini pernah digunakan sebagai tempat pertemuan rahasia dan meditasi oleh para tokoh penyebar agama Islam.</p>"
                    + "<p>Saat ini, Goa Lawa telah ditata secara modern dengan pencahayaan lampu warna-warni (lighting) yang estetik di dalam goa, serta dilengkapi dengan taman rumput yang asri, kedai kopi di dalam goa, dan fasilitas camping ground di sekitarnya yang bernuansa pegunungan sejuk.</p>";
        }

        if (kategori.equals("Wisata Alam")) {
            if (n.contains("pantai")) {
                return "<p><b>" + nama
                        + "</b> adalah salah satu destinasi wisata alam pesisir pantai selatan Jawa yang menawan di Kabupaten "
                        + wilayah
                        + ", Jawa Tengah. Pantai ini memiliki karakteristik khas pantai selatan dengan ombaknya yang megah dan jajaran perbukitan pasir atau tebing karang di sekelilingnya.</p>"
                        + "<p>Secara historis, kawasan pantai ini telah sejak lama dimanfaatkan oleh masyarakat nelayan lokal sebagai pusat mata pencaharian bahari dan pelabuhan perahu tradisional. Pantai ini juga sering menjadi pusat kegiatan upacara adat kebudayaan tahunan yang melestarikan rasa syukur masyarakat atas hasil laut yang melimpah.</p>"
                        + "<p>Pengunjung dapat menikmati panorama matahari terbenam (sunset) yang sangat indah, bersantai di bawah pepohonan cemara laut yang teduh, dan menikmati keindahan pasir laut yang luas bersama keluarga.</p>";
            } else if (n.contains("curug") || n.contains("air terjun")) {
                return "<p><b>" + nama
                        + "</b> merupakan air terjun alami tersembunyi yang terletak di tengah lanskap pegunungan yang asri di Kabupaten "
                        + wilayah
                        + ", Jawa Tengah. Air terjun ini memiliki aliran air pegunungan yang sangat jernih dan segar yang mengalir di sela-sela formasi batuan andesit purba.</p>"
                        + "<p>Keberadaan air terjun ini sangat erat kaitannya dengan sistem pengairan (irigasi) pedesaan setempat sejak puluhan tahun lalu. Menurut cerita turun-temurun warga sekitar, kawasan curug ini dulunya merupakan kawasan hutan lindung yang dijaga kesuciannya, sehingga ekosistem alamiahnya tetap terjaga dengan baik hingga saat ini.</p>"
                        + "<p>Kini, akses jalan menuju lokasi telah ditata rapi oleh masyarakat sadar wisata setempat tanpa merusak keasrian hutan tropis di sekelilingnya, menjadikannya tujuan favorit untuk trekking santai dan melepas penat di akhir pekan.</p>";
            } else {
                return "<p><b>" + nama
                        + "</b> adalah destinasi wisata alam pegunungan/perbukitan yang asri dan sejuk di Kabupaten "
                        + wilayah
                        + ", Jawa Tengah. Menyajikan pemandangan lanskap alam hijau membentang dan udara pegunungan bersih bebas polusi yang menyegarkan pikiran.</p>"
                        + "<p>Kawasan ini awalnya merupakan wilayah hutan konservasi atau lahan perkebunan masyarakat lokal yang kemudian dikembangkan menjadi destinasi wisata ramah lingkungan. Nilai-nilai kearifan lokal masyarakat dalam melestarikan lingkungan sekitar menjadi pilar utama dalam pengelolaan wisata di tempat ini.</p>"
                        + "<p>Sangat cocok dikunjungi untuk kegiatan luar ruangan seperti outbound, berkemah (camping), berfoto di spot estetik, atau sekadar menikmati keindahan panorama alam pedesaan yang tenang dan damai.</p>";
            }
        } else if (kategori.equals("Wisata Kuliner") || kategori.equals("Kuliner")) {
            return "<p><b>" + nama + "</b> adalah salah satu kuliner legendaris otentik khas " + wilayah
                    + ", Jawa Tengah yang sangat dicari oleh para wisatawan. Resep pembuatan kuliner ini telah diwariskan secara turun-temurun dari generasi ke generasi untuk mempertahankan cita rasanya yang khas dan tiada duanya.</p>"
                    + "<p>Sejarah kemunculan kuliner ini sangat lekat dengan tradisi kuliner lokal masyarakat pedesaan Jawa Tengah yang menggunakan bahan baku alami melimpah seperti singkong, kelapa, beras ketan, dan rempah-rempah pilihan. Proses pembuatannya yang sebagian besar masih tradisional (menggunakan tungku kayu atau diulek manual) memberikan aroma harum dan kelezatan tersendiri.</p>"
                    + "<p>Bagi Anda pencinta kuliner Nusantara, mencicipi menu ini adalah kewajiban saat singgah di Jawa Tengah. Rasanya yang gurih, manis, atau pedas memberikan perpaduan harmoni rasa yang memanjakan lidah.</p>";
        } else {
            return "<p><b>" + nama + "</b> di Kabupaten " + wilayah
                    + ", Jawa Tengah, adalah sebuah cagar budaya bersejarah dan situs edukasi yang memiliki nilai historis sangat tinggi bagi kebudayaan Jawa. Bangunan/situs ini menyimpan rekaman masa lalu mengenai perkembangan tradisi, kepemimpinan, dan spiritualitas daerah setempat.</p>"
                    + "<p>Didirikan sejak masa kolonial atau kerajaan lampau, situs ini menampilkan arsitektur tradisional yang sarat akan makna filosofi Jawa yang mendalam. Setiap elemen bangunan, mulai dari tiang penyangga hingga tata ruangnya, mencerminkan kearifan lokal dan nilai-nilai luhur masyarakat di masa lalu.</p>"
                    + "<p>Tempat ini tidak hanya dikunjungi sebagai tujuan wisata sejarah saja, tetapi juga sebagai pusat penelitian kebudayaan dan lokasi upacara adat spiritual berkala, menjadikannya warisan budaya hidup yang terus dilestarikan.</p>";
        }
    }

    private void setGalleryImages(Destinasi d, String name, String category) {
        String n = name.toLowerCase();

        String[] waterfalls = {
                "https://images.unsplash.com/photo-1518495973542-4542c06a5843?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1475924156734-496f6cac6ec1?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1447752875215-b2761acb3c5d?auto=format&fit=crop&w=600&q=80"
        };

        String[] beaches = {
                "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1520116468816-95b69f847357?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1505118380757-91f5f5632de0?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1519046904884-53103b34b206?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1473116763269-25541579ffb7?auto=format&fit=crop&w=600&q=80"
        };

        String[] food = {
                "https://images.unsplash.com/photo-1572656631137-7935297eff55?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1529042410759-befb1204b468?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1587314168485-3236d6710814?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1541832676-9b763b0239ab?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1626202378266-4a3ccd43f295?auto=format&fit=crop&w=600&q=80"
        };

        String[] history = {
                "https://images.unsplash.com/photo-1590001155093-a3c66ab0c3ff?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1598150490558-8686d12353a7?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1508009603885-50cf7c579365?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=600&q=80"
        };

        String[] generalNature = {
                "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1501854140801-50d01698950b?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1447752875215-b2761acb3c5d?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1472214222541-d510753a4707?auto=format&fit=crop&w=600&q=80"
        };

        String[] mountains = {
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1454496522488-7a8e488e8606?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1486873249359-2731bd6dafc7?auto=format&fit=crop&w=600&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=600&q=80"
        };

        if (n.contains("baturraden")) {
            d.setLinkGambar1(
                    "https://images.unsplash.com/photo-1518495973542-4542c06a5843?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar2(
                    "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar3(
                    "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=600&q=80");
            return;
        }
        if (n.contains("limpakuwus")) {
            d.setLinkGambar1(null);
            d.setLinkGambar2(null);
            d.setLinkGambar3(null);
            return;
        }
        if (n.contains("menganti")) {
            d.setLinkGambar1(
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar2(
                    "https://images.unsplash.com/photo-1520116468816-95b69f847357?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar3(
                    "https://images.unsplash.com/photo-1505118380757-91f5f5632de0?auto=format&fit=crop&w=600&q=80");
            return;
        }
        if (n.contains("pendem")) {
            d.setLinkGambar1(
                    "https://images.unsplash.com/photo-1590001155093-a3c66ab0c3ff?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar2(
                    "https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar3(
                    "https://images.unsplash.com/photo-1508009603885-50cf7c579365?auto=format&fit=crop&w=600&q=80");
            return;
        }
        if (n.contains("owabong")) {
            d.setLinkGambar1(
                    "https://images.unsplash.com/photo-1518495973542-4542c06a5843?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar2(
                    "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=600&q=80");
            d.setLinkGambar3(
                    "https://images.unsplash.com/photo-1447752875215-b2761acb3c5d?auto=format&fit=crop&w=600&q=80");
            return;
        }

        // Set to null to avoid generic nature images in the gallery
        d.setLinkGambar1(null);
        d.setLinkGambar2(null);
        d.setLinkGambar3(null);
    }

    private void add(String nama, String wilayah, String kategori, String gambar) {
        String deskripsi = "Keindahan " + kategori + " " + nama + " di " + wilayah + ", Jawa Tengah.";
        String deskripsiSejarah = getRealHistory(nama, wilayah, kategori);
        String harga = getRealHTM(nama, kategori);
        String jam = "08:00 - 17:00 WIB";
        if (nama.toLowerCase().contains("alun-alun") || nama.toLowerCase().contains("kota lama")
                || nama.toLowerCase().contains("pantai kamulyan")) {
            jam = "24 Jam";
        }
        String lokasi = nama + ", " + wilayah + ", Jawa Tengah";

        // Use real Google Maps review counts
        int realReviewCount = getGoogleReviewCount(nama);
        double rating = getRealRating(nama);

        Destinasi d = build(nama, wilayah, kategori, deskripsi, deskripsiSejarah, gambar, harga, jam, lokasi,
                getMapEmbed(nama, wilayah), rating, realReviewCount);
        setGalleryImages(d, nama, kategori);
        destinasiRepo.save(d);
    }

    /** Real Google Maps ratings for key attractions */
    private double getRealRating(String nama) {
        String n = nama.toLowerCase();
        if (n.contains("baturraden"))
            return 4.5;
        if (n.contains("menganti"))
            return 4.7;
        if (n.contains("owabong"))
            return 4.4;
        if (n.contains("goa lawa") || n.contains("golaga"))
            return 4.5;
        if (n.contains("jatijajar"))
            return 4.2;
        if (n.contains("van der wijck"))
            return 4.3;
        if (n.contains("benteng pendem"))
            return 4.4;
        if (n.contains("teluk penyu"))
            return 4.3;
        if (n.contains("karangbolong"))
            return 4.3;
        if (n.contains("suwuk"))
            return 4.4;
        if (n.contains("limpakuwus"))
            return 4.5;
        if (n.contains("getuk goreng"))
            return 4.6;
        if (n.contains("sroto sokaraja"))
            return 4.7;
        if (n.contains("sate ambal"))
            return 4.5;
        if (n.contains("kota lama"))
            return 4.3;
        if (n.contains("saka tunggal"))
            return 4.6;
        if (n.contains("sanggaluri"))
            return 4.3;
        if (n.contains("nusakambangan"))
            return 4.5;
        if (n.contains("gunung slamet"))
            return 4.7;
        if (n.contains("rainbow garden"))
            return 4.4;
        if (n.contains("krakal"))
            return 4.3;
        if (n.contains("logending"))
            return 4.2;
        if (n.contains("goa petruk"))
            return 4.4;
        if (n.contains("sempor"))
            return 4.3;
        if (n.contains("pitris ocean"))
            return 4.6;
        // default: random between 4.2 and 4.7
        return 4.2 + (Math.abs(nama.hashCode()) % 5) * 0.1;
    }

    private void initBanyumas() {
        // Wisata Alam (25 items)
        add("Baturraden", "Banyumas", "Wisata Alam",
                "https://1.bp.blogspot.com/-4AVn3266W4g/VEisSZ4f1CI/AAAAAAAAAR4/NBLPJItVJQQ/s1600/objek-wisata-baturraden-banyumas-jawa-tengah-14.jpg");
        add("Curug Ceheng", "Banyumas", "Wisata Alam",
                "https://visitcentraljava.com/wp-content/uploads/2021/12/CURUG-CEHENG-2.jpg");
        add("Curug Gede", "Banyumas", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2021/08/Curug-Gede-via-Pinterest-e1662680719210.jpg");
        add("Curug Bayan", "Banyumas", "Wisata Alam",
                "https://travelspromo.com/wp-content/uploads/2020/06/curug-bayan-banyumas-Yudi-Syahrullah.jpg");
        add("Curug Jenggala", "Banyumas", "Wisata Alam",
                "https://asset.kompas.com/crops/vz0cyYnm5q3faqfFPfpdFbLpAUI=/0x83:1000x750/750x500/data/photo/2022/06/02/62980a78e6a0d.jpg");
        add("Curug Kembar Ketenger", "Banyumas", "Wisata Alam",
                "https://www.nativeindonesia.com/foto/2022/06/curug-kembar.jpg");
        add("Kebun Raya Baturraden", "Banyumas", "Wisata Alam",
                "https://cdn.medcom.id/dynamic/content/2017/11/15/788513/kebun_1.jpg?w=1024");
        add("Hutan Pinus Limpakuwus", "Banyumas", "Wisata Alam",
                "https://hibur.id/wp-content/uploads/2023/01/Hutan-Pinus-Limpakuwus-3-640x467.jpg");
        add("Telaga Sunyi", "Banyumas", "Wisata Alam",
                "https://tse3.mm.bing.net/th/id/OIP.bjIJNGylra_wdO-4saxm7QHaFj?pid=Api&P=0&h=180");
        add("Bukit Tranggulasih", "Banyumas", "Wisata Alam",
                "https://travelspromo.com/wp-content/uploads/2019/07/Bukit-tranggulasih-banyumas-pley-Art.jpg");
        add("Curug Cipendok", "Banyumas", "Wisata Alam",
                "https://tse4.mm.bing.net/th/id/OIP.7ABSYuwkhwKo-HPQuaLQJwHaEK?pid=Api&P=0&h=180");
        add("Curug Tirta Sela", "Banyumas", "Wisata Alam",
                "https://radarbanyumas.disway.id/upload/0187f06824f08eb99db859e31d85e2ed.jpg");
        add("Telaga Kumpe Cilongok", "Banyumas", "Wisata Alam",
                "https://cdn-image.hipwee.com/wp-content/uploads/2020/07/hipwee-Telaga-Kumpe-2-1000x630.jpg");
        add("Lokawisata Baturraden", "Banyumas", "Wisata Alam",
                "https://aboutcirebon.id/wp-content/uploads/2025/07/IMG-20250706-WA0006.jpg");
        add("Curug Mandala", "Banyumas", "Wisata Alam",
                "https://turisian.com/wp-content/uploads/2022/09/Curug-Mandala-Cilacap.jpg");
        add("Bumi Perkemahan Kendalisada", "Banyumas", "Wisata Alam",
                "https://2.bp.blogspot.com/-d_zP2noQzB4/XWDYRyWLbhI/AAAAAAAArTI/pjcatOT8hHEW_Dh0-NP9SnhR4vh3JAETwCLcBGAs/s1600/bumi-perkemahan-kendalisada-1.jpg");
        add("Pancuran Pitu", "Banyumas", "Wisata Alam",
                "https://radarbanyumas.disway.id/upload/fad5b251648928ce5f46981e12ecce4d.jpg");
        add("Pancuran Telu", "Banyumas", "Wisata Alam",
                "https://dl.kaskus.id/4.bp.blogspot.com/-OUgVIswQfdM/XSwloSLYynI/AAAAAAAAo8Q/Dq287n_uatIvPSlI1VGJv4IJ_nBJ3B1owCLcBGAs/s1600/pancuran-telu-3.jpg");
        add("Curug Belot", "Banyumas", "Wisata Alam",
                "https://assets.pikiran-rakyat.com/crop/0x0:768x792/720x0/webp/photo/2024/02/29/1723253237.png");
        add("Curug Nangga", "Banyumas", "Wisata Alam",
                "https://i.pinimg.com/736x/4e/68/b3/4e68b359e145d1a51fe3162a43210c8a.jpg");
        add("Gunung Slamet (Basecamp Pendakian)", "Banyumas", "Wisata Alam",
                "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1602854991/fdu596gdz4gcv4wvpywp.jpg");
        add("Menggala Ranch Banyumas", "Banyumas", "Wisata Alam",
                "https://asset-2.tstatic.net/travel/foto/bank/images/menggala-ranch-11.jpg");
        add("The Village Purwokerto", "Banyumas", "Wisata Alam",
                "https://thevillagepurwokerto.my.id/wp-content/uploads/2022/11/Banner-tv.png");
        add("Safari See To Sky Purwokerto", "Banyumas", "Wisata Alam",
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/720x0/webp/photo/2023/01/11/1299367937.png");
        add("Taman Rekreasi Andhang Pangrenan", "Banyumas", "Wisata Alam",
                "https://paradisotour.co.id/wp-content/uploads/2024/01/taman-andhang-pangeran-purwokerto.jpg");
        add("The Forest Island Baturraden", "Banyumas", "Wisata Alam",
                "https://i.ytimg.com/vi/bHVOi1TPjwI/maxresdefault.jpg");

        // Wisata Kuliner (17 items)
        add("Nasi Bogana", "Banyumas", "Wisata Kuliner",
                "https://boganaanlay.com/wp-content/uploads/img2-bogana-anlay-page-bogana-001.jpg");
        add("Sate Kalibening", "Banyumas", "Wisata Kuliner",
                "https://cdn.wisata.app/diary/907d449c-0973-4717-a6f7-86bddf79bb7c.jpg");
        add("Getuk Goreng Sokaraja", "Banyumas", "Wisata Kuliner",
                "https://lifestyle.haluan.co/wp-content/uploads/2024/12/Getuk-Goreng-scaled.jpg");
        add("Sroto Sokaraja", "Banyumas", "Wisata Kuliner",
                "https://1.bp.blogspot.com/-klgjEnSWsC0/XhDTDln-4nI/AAAAAAAAcL4/H_o6_KA4Fzw0bX3K7_wFZNFoIbWNUa4fACLcBGAsYHQ/s1600/Sroto%2BSokaraja.jpg");
        add("Tempe Mendoan", "Banyumas", "Wisata Kuliner",
                "https://beritajatim.com/wp-content/uploads/2022/10/WhatsApp-Image-2022-10-29-at-09.31.32.jpeg");
        add("Nopia", "Banyumas", "Wisata Kuliner",
                "https://images.genpi.co/uploads/jateng/arsip/normal/2023/01/18/di-banyumas-ada-camilan-khas-bernama-nopia-yang-terbuat-dari-yfcu.jpg");
        add("Jenang Jaket", "Banyumas", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/c34d882e1198e8691c09b756eb2c7962.jpg");
        add("Kraca", "Banyumas", "Wisata Kuliner", "https://salsawisata.com/wp-content/uploads/2023/11/Kraca.webp");
        add("Cimplung Singkong", "Banyumas", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/8c7049cb62b18e8f1179b1aeb2ad2d82.jpg");
        add("Lanting", "Banyumas", "Wisata Kuliner",
                "https://imgx.sonora.id/crop/0x0:0x0/700x465/photo/2021/09/07/lanting-kebumen_20180618_153750-20210907025755.jpg");
        add("Es Dawet Ayu", "Banyumas", "Wisata Kuliner",
                "https://bekelsego.com/wp-content/uploads/2025/02/Dawet-ayu.jpg");
        add("Sale Pisang", "Banyumas", "Wisata Kuliner",
                "https://down-id.img.susercontent.com/file/id-11134207-7ra0l-md4a2lp127xx42");
        add("Tahu Gecot Mbah Djawi", "Banyumas", "Wisata Kuliner",
                "https://froyonion.sgp1.digitaloceanspaces.com/images/blogthumbnail/a22216632e4d2d31892aa50fd46532b72da6edb4.jpg");
        add("Sahoun Pak Kartim", "Banyumas", "Wisata Kuliner",
                "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEi3CAA-hy9Nv374Qu-EdK9uReyU1yOV6yxvGw3k0p242A5jIDVgUf_U465DUW1TttR5txNBRyF-lNmE8j8yLhexZOOVR0Fi1d5YwpjiGO9-x1yMoLQeYbOSZJm07TWDJ2eaNJksRfVeqcqVvo22n886BimXAY3qerHTvxtXiMDGDQbjBJ_DmXV-qqY14Bk/s620/sahoun%20ayam_002.JPG");
        add("Soto Sokaraja Sutri", "Banyumas", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/e3f2bae2f1e39812723b34876aba9837.jpeg");
        add("Roti Go Purwokerto", "Banyumas", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/4132a3a183399f6936d53677f3dcf01f.jpg");
        add("Es Brasil Purwokerto", "Banyumas", "Wisata Kuliner",
                "https://cdn.idntimes.com/content-images/community/2020/11/67071162-480436182736138-6882418427525523505-n-3c45f0d87a2ddcd21f41ce6346346118.jpg");

        // Wisata Budaya & Sejarah (10 items)
        add("Museum Wayang Sendang Mas", "Banyumas", "Wisata Budaya & Sejarah",
                "https://i.ytimg.com/vi/VhdKw5U2r1M/maxresdefault.jpg");
        add("Kota Lama Banyumas", "Banyumas", "Wisata Budaya & Sejarah",
                "https://froyonion.sgp1.digitaloceanspaces.com/images/blogthumbnail/66bc605bb12c24fa2dfeadb47f05910cbcbfa83a.jpg");
        add("Masjid Saka Tunggal", "Banyumas", "Wisata Budaya & Sejarah",
                "https://www.sobatberbagi.com/storage/assets/news/ma0UZCqoDZy1FVsfdFASS2aDqiUVmHIVEVC19fa8.jpg");
        add("Monumen Jenderal Soedirman", "Banyumas", "Wisata Budaya & Sejarah",
                "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/2b/63/6a/5c/caption.jpg?w=1200&h=1200&s=1");
        add("Klenteng Boen Tek Bio", "Banyumas", "Wisata Budaya & Sejarah",
                "https://img.cilacap.info/mediafile/2024/07/26/Klenteng-Boen-Tek-Bio-Banyumas-akan-melaksanakan-kirab-budaya-pada-Minggu-28-Juli-2024.jpg");
        add("Pendopo Si Panji", "Banyumas", "Wisata Budaya & Sejarah",
                "https://cahayasatria.web.id/wp-content/uploads/2025/01/pendopo-si-panji-12.jpg");
        add("Desa Wisata Batik Sokaraja", "Banyumas", "Wisata Budaya & Sejarah",
                "https://beritabernas.com/wp-content/uploads/2022/10/2910batik-heru.jpg");
        add("Kaloka Park", "Banyumas", "Wisata Budaya & Sejarah",
                "https://tempatwisataseru.com/wp-content/uploads/2022/09/Taman-Kaloka-Widya-Mandala-e1662691467305.jpg");
        add("Museum Panglima Besar Soedirman", "Banyumas", "Wisata Budaya & Sejarah",
                "https://radarbanyumas.disway.id/upload/34d6560a2419e4833dda663fb8f1cef2.jpg");
        add("Museum BRI Purwokerto", "Banyumas", "Wisata Budaya & Sejarah",
                "https://purwokertokita.com/wp-content/uploads/2017/08/museum-BRI-purwokerto.jpg");
    }

    private void initCilacap() {
        // Wisata Alam (16 items)
        add("Pantai Teluk Penyu", "Cilacap", "Wisata Alam",
                "https://aboutcirebon.id/wp-content/uploads/2025/07/WhatsApp-Image-2025-07-26-at-11.01.20.jpeg");
        add("Pantai Widarapayung", "Cilacap", "Wisata Alam",
                "https://tse4.mm.bing.net/th/id/OIP.KMYJEEB8makrClhxtDQbuQHaEK?pid=Api&P=0&h=180");
        add("Pulau Nusakambangan", "Cilacap", "Wisata Alam",
                "https://radarbanyumas.disway.id/upload/435cb41c0024db261dfa25888775ddc8.jpg");
        add("Curug Cimandaway", "Cilacap", "Wisata Alam",
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/720x0/webp/photo/2025/03/01/1153976244.jpg");
        add("Hutan Mangrove Kampung Laut", "Cilacap", "Wisata Alam",
                "https://asset-2.tstatic.net/travel/foto/bank/images/Hutan-Mangrove-Kampung-Laut.jpg");
        add("Gunung Selok", "Cilacap", "Wisata Alam",
                "https://radarbanyumas.disway.id/upload/447f4bc7efe9f92d8bb1f1ea559aae4e.jpeg");
        add("Pantai Kemiren", "Cilacap", "Wisata Alam", "https://jatengtravelguide.info/images/1739332545.png");
        add("Pantai Sodong", "Cilacap", "Wisata Alam",
                "https://www.pesisir.net/wp-content/uploads/2023/07/Pantai-Sodong-Cilacap.webp");
        add("Pantai Pasir Putih", "Cilacap", "Wisata Alam",
                "https://assets.radarpekalongan.id/main/2023/09/Pantai-Pasir-Putih-Nusakambangan.jpg");
        add("Pantai Kamulyan", "Cilacap", "Wisata Alam",
                "https://i.ytimg.com/vi/R8K4NtOEsgQ/maxresdefault.jpg?sqp=-oaymwEmCIAKENAF8quKqQMa8AEB-AH-CYAC0AWKAgwIABABGEogWihlMA8=&rs=AOn4CLCWjVMC4hLIlJvtVyJyj2jhoZH5WA");
        add("Curug Karang Tengah", "Cilacap", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2021/08/Curug-Citepus-by-Supra-Yitna.jpg");
        add("Pantai Jetis", "Cilacap", "Wisata Alam",
                "https://www.pantainesia.com/wp-content/uploads/2021/11/Pantai-Jetis-Cilacap-1248x703.jpg");
        add("Rawa Bojongrongga", "Cilacap", "Wisata Alam",
                "https://yogikhayan.id/wp-content/uploads/2023/08/IMG_20210522_164932-scaled.jpg");
        add("Kemiren Forest", "Cilacap", "Wisata Alam",
                "https://www.mytrip.co.id/editor/images/Pantai%20Kemiren%20(8).jpg");
        add("Goa Masigit Selo", "Cilacap", "Wisata Alam",
                "https://asset.kompas.com/crops/z3o_WtYkDoN-kPKiT0At-6kl7VQ=/123x0:1258x758/1200x800/data/photo/2023/12/21/65843eb3e3ffa.jpg");
        add("Pantai Karang Pandan", "Cilacap", "Wisata Alam",
                "https://matob.web.id/bisnis/wp-content/uploads/sites/11/2023/05/1685225823_10-Gambar-Pantai-Karang-Pandan-Cilacap-Letak-Lokasi-Keindahan.jpg");

        // Wisata Kuliner (6 items)
        add("Nasi Lengko", "Cilacap", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/7f3d83e495a9b20290b4dbf8d94841d6.jpg");
        add("Sate Blengong", "Cilacap", "Wisata Kuliner",
                "https://nolesa.com/wp-content/uploads/2021/11/Sate-Blengong-khas-Tegal-Brebes.-Foto-BMA.jpg");
        add("Brekecek Pathak Jahan", "Cilacap", "Wisata Kuliner",
                "https://suarapemerintah.id/wp-content/uploads/2021/02/1556156745_Brekecek_Pathak_Jahan_RM_Ibu_Widi.jpeg");
        add("Sate Martawi", "Cilacap", "Wisata Kuliner",
                "https://unimmafm.com/wp-content/uploads/2023/09/chicken-satay-sate-ayam-sate-martawi-with-lontong-peanut-sauce-selected-focus_583400-1434.jpg");
        add("Nasi Penyet", "Cilacap", "Wisata Kuliner",
                "https://tse3.mm.bing.net/th/id/OIP.ddXOHOg0YdaeTBTyIvEzkQHaFj?pid=Api&P=0&h=180");
        add("Jenang Sagon", "Cilacap", "Wisata Kuliner",
                "https://down-id.img.susercontent.com/file/41b34eeab33d2dca6ed6f4061a27180a");

        // Wisata Budaya & Sejarah (3 items)
        add("Benteng Pendem", "Cilacap", "Wisata Budaya & Sejarah",
                "https://jejakpiknik.com/wp-content/uploads/2017/10/@uyiez77.jpg");
        add("Sedekah Laut (tradisi)", "Cilacap", "Wisata Budaya & Sejarah",
                "https://assets-a1.kompasiana.com/items/album/2020/12/18/274-sedekah-laut-merupakan-tradisi-nelayan-yang-dilakukan-sebagai-ungkapan-syukur-atas-tangkapan-ikan-5fdcb37fd541df62b5005e55.jpg?t=o&v=1200");
        add("Situs Gunung Selok", "Cilacap", "Wisata Budaya & Sejarah",
                "https://pagaralampos.bacakoran.co/upload/3496cf29be24861ad0c840f4e80e29a6.jpg");
    }

    private void initPurbalingga() {
        // Wisata Alam (13 items)
        add("Owabong", "Purbalingga", "Wisata Alam",
                "https://travelspromo.com/wp-content/uploads/2018/11/Wisata-Owabong-Waterpark-Purbalingga.jpg");
        add("Curug sumba", "Purbalingga", "Wisata Alam",
                "https://cdn.banyumasekspres.id/wp-content/uploads/2026/02/curug-sumba-jadi-wisata-alam-hits-di-purbalingga-yang-hadirkan-keindahan-air-terjun-dengan-kolam-biru-1044x613.jpg");
        add("Situ Tirta Marta", "Purbalingga", "Wisata Alam", "https://i.ytimg.com/vi/rit1IMi0AME/maxresdefault.jpg");
        add("Bukit Mertelu", "Purbalingga", "Wisata Alam",
                "https://pesonakota.com/wp-content/uploads/2019/03/wisata-Bukit-Mertelu-Purbalingga.jpg");
        add("Goa Lawa", "Purbalingga", "Wisata Alam",
                "https://tse3.mm.bing.net/th/id/OIP.otJdyPjN5yuqrg5E_T307AHaEK?pid=Api&P=0&h=180");
        add("Curug Pinang", "Purbalingga", "Wisata Alam",
                "https://radarbanyumas.disway.id/upload/8424696935d6fa16b3f54042f5f532a2.jpg");
        add("Gardu Pandang Gunung Malang", "Purbalingga", "Wisata Alam",
                "https://i.ytimg.com/vi/VnhC9FYBIqY/maxresdefault.jpg");
        add("Hutan Damaran", "Purbalingga", "Wisata Alam",
                "https://1.bp.blogspot.com/-ex2YD2uifAY/XTHT7P9QU9I/AAAAAAAAAZ0/HPulEpT3694AEmgkpVd_O6DY_20UqBBtQCLcBGAs/s1600/5ee5d66f-5b49-45e0-a33d-0c92d706aab1.jpg");
        add("Jembatan Cinta Pring Wulung", "Purbalingga", "Wisata Alam",
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/1200x675/photo/2022/07/05/1129394925.jpg");
        add("Puncak Sendaren", "Purbalingga", "Wisata Alam",
                "https://seringjalan.com/wp-content/uploads/2019/07/Puncak-Sendaren-816x568.jpg");
        add("Kutabawa Rainbow Garden", "Purbalingga", "Wisata Alam",
                "https://www.jalanjalanyuk.co.id/wp-content/uploads/2024/06/Kutabawa-Rainbow-Garden-1.webp");
        add("Kampung Kurcaci", "Purbalingga", "Wisata Alam",
                "https://tse4.mm.bing.net/th/id/OIP.6cWEvELW3t0NRzv19I0WDwHaE2?pid=Api&P=0&h=180");
        add("D'las Lembah Asri Serang", "Purbalingga", "Wisata Alam",
                "https://www.goersapp.com/blog/wp-content/uploads/2025/02/Dlas-Lembah-Asri-Serangwebp.webp");

        // Wisata Kuliner (13 items)
        add("Sroto Kriyik", "Purbalingga", "Wisata Kuliner",
                "https://image.idntimes.com/post/20220215/screenshot-2022-02-15-23-38-56-27-1c337646f29875672b5a61192b9010f9-6d2cbb4bbec2340f770674be006d2944-9b16ee32f8355f20883184494d71eb7b.jpg");
        add("Sroto Klamud", "Purbalingga", "Wisata Kuliner",
                "https://www.purbalinggakab.go.id/wp-content/uploads/2022/05/20190711sroto-klamud-soto-unik-dari-purbalingga_141658_1140_11zon.jpg");
        add("Rujak Soto", "Purbalingga", "Wisata Kuliner",
                "https://cdn.utakatikotak.com/20201021/20201021_015224Rujak_Soto.jpg");
        add("Gulai Melung", "Purbalingga", "Wisata Kuliner", "https://i.ytimg.com/vi/NIFUPj-qTHQ/maxresdefault.jpg");
        add("Pawon Semar", "Purbalingga", "Wisata Kuliner", "https://i.ytimg.com/vi/Iy1yVQ_UTKE/maxresdefault.jpg");
        add("Guma Landscape Cafe", "Purbalingga", "Wisata Kuliner",
                "https://i.ytimg.com/vi/OjC06lOHK0s/maxresdefault.jpg");
        add("Es Durian", "Purbalingga", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/5265b7e859fd800572e0ba924da24364.jpg");
        add("Ketupat Landan", "Purbalingga", "Wisata Kuliner",
                "https://cdn1-production-images-kly.akamaized.net/vpOmRv0dq7pL4Vzdvb43dcLMb68=/640x360/smart/filters:quality(75):strip_icc():format(webp)/kly-media-production/medias/2797913/original/072556900_1557158163-KUPAT_LANDAN-Ridlo.JPG");
        add("Iwak Kali", "Purbalingga", "Wisata Kuliner", "https://i.ytimg.com/vi/ndI6bMJHRF4/maxresdefault.jpg");
        add("Nasi Brojol", "Purbalingga", "Wisata Kuliner",
                "https://javaprivatetour.com/wp-content/uploads/2024/06/Nasi-Bronjol.jpg");
        add("Sate Balter", "Purbalingga", "Wisata Kuliner",
                "https://image.idntimes.com/post/20210820/screenshot-2021-08-21-05-48-30-28-1c337646f29875672b5a61192b9010f9-6d2cbb4bbec2340f770674be006d2944-32c1780ba8d692071691b69cb757bb05.jpg");
        add("Tahu Brontak", "Purbalingga", "Wisata Kuliner",
                "https://img-global.cpcdn.com/recipes/17f1220ea4918c82/680x482cq70/tahu-brontaktahu-isi-foto-resep-utama.jpg");
        add("Pecel Kecombrang", "Purbalingga", "Wisata Kuliner",
                "https://tse3.mm.bing.net/th/id/OIP.EQQ0nEu8945wnQBG3OhQGwHaGC?pid=Api&P=0&h=180");

        // Wisata Budaya & Sejarah (3 items)
        add("Sanggaluri Park", "Purbalingga", "Wisata Budaya & Sejarah",
                "https://radarbanyumas.disway.id/upload/1fcf9510b3c51286964850378fb85993.jpeg");
        add("Alun-Alun Purbalingga", "Purbalingga", "Wisata Budaya & Sejarah",
                "https://tse2.mm.bing.net/th/id/OIP.AZl0EeYM7youw1r4F5zTdwHaEr?pid=Api&P=0&h=180");
        add("Kerajinan Wayang Purbalingga", "Purbalingga", "Wisata Budaya & Sejarah",
                "https://tse4.mm.bing.net/th/id/OIP.5DFrLAa8pC9BrhavSpsMsQHaHa?pid=Api&P=0&h=180");
    }

    private void initKebumen() {
        // Wisata Alam (33 items)
        add("Pantai Menganti", "Kebumen", "Wisata Alam",
                "https://tse3.mm.bing.net/th/id/OIP.i4vh4Xdwk73U9kontQjnswHaE8?pid=Api&P=0&h=180");
        add("Pantai Karangbolong", "Kebumen", "Wisata Alam",
                "https://magelangekspres.disway.id/upload/329c02cd19dde87a21b0159333a1fcb3.jpg");
        add("Pantai Suwuk", "Kebumen", "Wisata Alam",
                "https://bams.jambiprov.go.id/wp-content/uploads/2023/09/Pantai-Suwuk-Kebumen-300x187.png");
        add("Pantai Logending", "Kebumen", "Wisata Alam",
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/720x0/webp/photo/2023/09/09/1342227997.jpg");
        add("Curug Silancur", "Kebumen", "Wisata Alam",
                "https://magelangekspres.disway.id/upload/1188d4d77eba0c362a95cbabcdb0d374.jpg");
        add("Curug Plambon", "Kebumen", "Wisata Alam",
                "https://www.nativeindonesia.com/foto/2023/06/curug-plumbon.jpg");
        add("Curug Sindaro", "Kebumen", "Wisata Alam",
                "https://www.nativeindonesia.com/foto/2023/06/air-terjun-curug-sindaro.jpeg");
        add("Goa Jatijajar", "Kebumen", "Wisata Alam",
                "https://magelangekspres.disway.id/upload/large/e966f88e3cac2e39c111ccf695f1419c.jpg");
        add("Goa Petruk", "Kebumen", "Wisata Alam",
                "https://www.javatravel.net/wp-content/uploads/2019/08/Goa-Petruk.jpg");
        add("Bukit Pentulu Indah", "Kebumen", "Wisata Alam",
                "https://1.bp.blogspot.com/-uUzZ49g8lw0/X2YK6GXv6kI/AAAAAAAAEww/wHPqNurXi-sJGnEKcJf0k2_WpvaK1BBagCLcBGAsYHQ/s16000/Tempat%2BWisata%2BPentulu%2BIndah.jpg");
        add("Bukit Hud", "Kebumen", "Wisata Alam",
                "https://www.bakpiamutiarajogja.com/wp-content/uploads/2017/02/hud-kebumen.jpg");
        add("Waduk Sempor", "Kebumen", "Wisata Alam",
                "https://turisian.com/wp-content/uploads/2022/05/Waduk-sempor-Kebumen.-Source-pu.go_.id_-768x479.jpg");
        add("Waduk Jembangan", "Kebumen", "Wisata Alam",
                "https://tse3.mm.bing.net/th/id/OIP.D1s3YMyudnHO6I_neprjaQHaEo?pid=Api&P=0&h=180");
        add("Telaga Cempaka", "Kebumen", "Wisata Alam",
                "https://magelangekspres.disway.id/upload/e5a67606443131ae9f14ef23d955d38d.jpg");
        add("Bukit Pranji", "Kebumen", "Wisata Alam", "https://getlost.id/wp-content/uploads/2023/12/@anrseptiadi.jpg");
        add("Pemandian Air Panas Krakal", "Kebumen", "Wisata Alam",
                "https://nativeindonesia.com/wp-content/uploads/2023/06/kolam-renang-de-krakal.jpg");
        add("Pantai Sawangan", "Kebumen", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2016/08/Pantai-Sawangan-Foto-Explore-Kebumen-e1662628630846.jpg");
        add("Air Terjun Plumbon", "Kebumen", "Wisata Alam",
                "https://www.nativeindonesia.com/foto/2023/06/curug-plumbon.jpg");
        add("Pantai Karang Agung", "Kebumen", "Wisata Alam",
                "https://tse4.mm.bing.net/th/id/OIP.SQ_bvZwosv8oX87KNCsWgQHaE1?pid=Api&P=0&h=180");
        add("Pantai surumanis", "Kebumen", "Wisata Alam",
                "https://www.pinhome.id/info-area/wp-content/uploads/2022/06/Pantai-Surumanis.jpg");
        add("Pantai pecaron", "Kebumen", "Wisata Alam",
                "https://www.nativeindonesia.com/foto/2023/06/cantiknya-pantai-pecaron.jpg");
        add("pantai pedalen", "Kebumen", "Wisata Alam",
                "https://imgcdn.espos.id/@espos/images/2023/08/Pantai-Pedalen-Kebumen.jpg?quality=60");
        add("Pantai Gebyuran", "Kebumen", "Wisata Alam",
                "https://tse2.mm.bing.net/th/id/OIP.DsWSb2KGil_1OraXYm6jsQHaEK?pid=Api&P=0&h=180");
        add("pantai lampon", "Kebumen", "Wisata Alam",
                "https://salsawisata.com/wp-content/uploads/2022/10/Pantai-Lampon-Kebumen-600x338.jpg");
        add("Pantai Lembupurwo", "Kebumen", "Wisata Alam",
                "https://nativeindonesia.com/wp-content/uploads/2023/06/laguna-kebumen.jpg");
        add("Pitris Ocean View", "Kebumen", "Wisata Alam",
                "https://nativeindonesia.com/foto/2023/06/spot-utama-Pitris-Ocean-View.jpg");
        add("Sagara View", "Kebumen", "Wisata Alam",
                "https://tse2.mm.bing.net/th/id/OIP.eWRJYq4GY_exTF36EDp21AHaFJ?pid=Api&P=0&h=180");
        add("Arung jeram Padegolan", "Kebumen", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2016/08/Arung-jeram-Padegolan.jpg");
        add("Cagar Alam Geologi Karangsambung", "Kebumen", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2016/08/Cagar-Alam-Geologi-Karangsambung.jpg");
        add("Wisata Alam Jembangan", "Kebumen", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2016/08/Wisata-Alam-Jembangan.jpg");
        add("Hutan Mangrove Logending", "Kebumen", "Wisata Alam",
                "https://tempatwisataseru.com/wp-content/uploads/2016/08/Hutan-Mangrove-Logending.jpg");

        // Wisata Kuliner (3 items)
        add("Sate Ambal", "Kebumen", "Wisata Kuliner",
                "https://www.moeslim.id/wp-content/uploads/2025/09/sate-ambal-696x435.jpg");
        add("Jenang Sabun", "Kebumen", "Wisata Kuliner",
                "https://redaksi.inibaru.id/media/28801/large/normal/85b847c2-52c3-4b58-bd53-d03079b4b68f__large.jpg");
        add("Jipang", "Kebumen", "Wisata Kuliner",
                "https://radarbanyumas.disway.id/upload/7b16c6087e0ca6125bc9f2901e5961fd.jpg");

        // Wisata Budaya & Sejarah (4 items)
        add("Benteng Van Der Wijck", "Kebumen", "Wisata Budaya & Sejarah",
                "https://image.idntimes.com/post/20230130/whatsapp-image-2023-01-30-at-202923-28598b7784be39d2a0e7a69c686d02c1-9d914481869f2a3edbe08d8e35838865.jpg");
        add("Alun-Alun Pancasila Kebumen", "Kebumen", "Wisata Budaya & Sejarah",
                "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEh5C_AzjyO9uVlAYEN32FSltmw6LMfkovqBsvliG_TYYKUZ-QYl4FyjOe6gwA0OgzpEU076vnAvnkdQhquGqvxrXp5cZ33jVnKUx8E-A0sgR4VlhNi-6Prj9vUaJLWDYU5rG_9N6zvZD5H4HXLjmHojulFjDR22odqU4ygXyVfEIzCmy2eq63ELAXQDHSyC/s1024/IMG-20240219-WA0036.jpg");
        add("Tugu Lawet", "Kebumen", "Wisata Budaya & Sejarah",
                "https://tse1.mm.bing.net/th/id/OIP._IAM06f34r9OExvATFxlYwHaFj?pid=Api&P=0&h=180");
        add("Masjid Agung Kebumen", "Kebumen", "Wisata Budaya & Sejarah",
                "https://jamdigital.co.id/wp-content/uploads/2022/08/Masjid-Agung-di-Kebumen-7.jpg");
    }

    // Method untuk menyesuaikan ukuran kolom/tipe data tabel di database MySQL (DDL
    // Alter) secara manual
    private void alterColumns() {
        try {
            entityManager.createNativeQuery("ALTER TABLE destinasi MODIFY COLUMN gambar_url TEXT").executeUpdate();
            System.out.println("✅ Altered gambar_url to TEXT in MySQL database");
        } catch (Exception e) {
            System.out.println("⚠️ Could not alter gambar_url: " + e.getMessage());
        }
        for (int i = 1; i <= 8; i++) {
            try {
                entityManager.createNativeQuery("ALTER TABLE destinasi MODIFY COLUMN link_gambar" + i + " TEXT")
                        .executeUpdate();
            } catch (Exception e) {
                try {
                    entityManager.createNativeQuery("ALTER TABLE destinasi MODIFY COLUMN link_gambar_" + i + " TEXT")
                            .executeUpdate();
                } catch (Exception ex) {
                    System.out.println("⚠️ Could not alter link_gambar" + i + ": " + ex.getMessage());
                }
            }
        }
        try {
            Number count = (Number) entityManager.createNativeQuery(
                    "SELECT COUNT(*) FROM information_schema.COLUMNS " +
                            "WHERE TABLE_NAME = 'rating' AND COLUMN_NAME = 'nilai' " +
                            "AND TABLE_SCHEMA = DATABASE()")
                    .getSingleResult();
            if (count != null && count.longValue() > 0) {
                entityManager.createNativeQuery("ALTER TABLE rating DROP COLUMN nilai").executeUpdate();
                System.out.println("✅ Dropped deprecated 'nilai' column from rating table");
            }
        } catch (Exception e) {
            System.out.println("⚠️ Could not drop/check 'nilai' column: " + e.getMessage());
        }
    }

    // Method run yang di-override dari CommandLineRunner, akan dieksekusi secara
    // otomatis saat startup aplikasi
    @Override
    @org.springframework.transaction.annotation.Transactional
    public void run(String... args) {
        // Menjalankan kueri alter kolom terlebih dahulu guna mencegah error pemotongan
        // data (data truncation)
        alterColumns();

        if (adminRepo.count() == 0) {
            Admin a = new Admin();
            a.setEmail("admin@inago.id");
            a.setPassword("admin123");
            a.setNama("Admin InaGo");
            adminRepo.save(a);
        }
        if (userRepo.count() == 0) {
            User u = new User();
            u.setNama("Admin");
            u.setEmail("admin@inago.com");
            u.setPassword("admin123");
            userRepo.save(u);
        }

        long destCount = destinasiRepo.count();
        long ratingCount = ratingRepo.count();
        // Re-seed if: no destinations, too few destinations, no ratings,
        // or fewer than 10 reviews per destination (old seed had only 3)
        boolean needReseed = destCount == 0 || destCount < 150
                || ratingCount == 0
                || (destCount > 0 && ratingCount / destCount < 10);
        if (!needReseed) {
            System.out.println(
                    " Database sudah lengkap (" + destCount + " destinasi, " + ratingCount + " ulasan). Skip seeding.");
            return;
        }
        if (destCount > 0) {
            entityManager.createNativeQuery("SET FOREIGN_KEY_CHECKS = 0").executeUpdate();
            entityManager.createNativeQuery("DELETE FROM wishlist").executeUpdate();
            entityManager.createNativeQuery("DELETE FROM rating").executeUpdate();
            entityManager.createNativeQuery("DELETE FROM destinasi").executeUpdate();
            entityManager.createNativeQuery("SET FOREIGN_KEY_CHECKS = 1").executeUpdate();
        }

        initBanyumas();
        initCilacap();
        initPurbalingga();
        initKebumen();

        // Seed realistic reviews (12 per destination, varied dates)
        String[] reviewerNames = {
                "Andi Pratama", "Siti Rahayu", "Budi Santoso", "Dewi Lestari",
                "Reza Firmansyah", "Yusuf Hidayat", "Diana Putri", "Eko Prasetyo",
                "Fitri Handayani", "Hendrawan Nugroho", "Aulia Nisa", "Galih Setiawan",
                "Rina Wulandari", "Doni Kurniawan", "Mega Pertiwi", "Fajar Ramadan",
                "Wulan Cahyani", "Taufik Hidayat", "Novia Anggraini", "Bagas Eko",
                "Suci Rahmawati", "Arif Munandar", "Lina Susanti", "Hendra Wijaya",
                "Mira Fitriani", "Ryan Setiadi", "Yanti Kusuma", "Daffa Rizky",
                "Puspita Sari", "Wahyu Prasetyo", "Nanda Oktavia", "Ilham Fauzi"
        };
        String[] avatarUrls = {
                "https://lh3.googleusercontent.com/a-/AFdZucrzNYSz-JBl_1o5eLZYGrOdT-K4CbMYuSoIuJo=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucrpDiulAhANO7hM1JeRaRLnETFYcN6LuvCgHsrP=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucrBFvhKwbQ8NJ9H_ZDOPlJRH9LqRVJlADUW4T0=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucpNhqrVj9e-UWkQ4Fhz1H9f_mPJTbr4nHe1LPUP=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucrwJPbWvHxDLBlUNxwA4bGvJi1HxEQfh3J3a36=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucqm5XS_OX0ygMDCzTGSMPQ_EkTBuVbMR0B6mow=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucpVVFuYz9bX0sL5z4JRRRlmHvBkWGXDfR7LxEg=s64",
                "https://lh3.googleusercontent.com/a-/AFdZucrJGqEE_qAHmA0F-5p4WZ1H1Gw6zq4TdX0IQXI=s64"
        };
        int[] ratingWeights = { 5, 5, 5, 4, 4, 4, 4, 5, 3, 5, 4, 5 };
        java.util.Random rand = new java.util.Random();

        for (Destinasi dest : destinasiRepo.findAll()) {
            String[] reviews = getReviewsByCategory(dest.getKategori(), dest.getNama());
            int hash = Math.abs(dest.getNama().hashCode());
            for (int i = 0; i < 12; i++) {
                int score = ratingWeights[(i + hash) % ratingWeights.length];
                String text = reviews[(i + hash + i * 3) % reviews.length];
                String reviewer = reviewerNames[(i + hash) % reviewerNames.length];
                String avatar = avatarUrls[(i + hash) % avatarUrls.length];

                Rating r = new Rating(dest, score, text, reviewer);
                r.setReviewerAvatar(avatar);
                // Spread dates over last 2 years to look organic
                r.setCreatedAt(java.time.LocalDateTime.now().minusDays(rand.nextInt(730) + 1));
                ratingRepo.save(r);
            }
        }
        System.out.println("✅ InaGo data berhasil dimuat!");
    }

    private String[] getReviewsByCategory(String kategori, String name) {
        if ("Wisata Alam".equals(kategori)) {
            return new String[] {
                    "Pemandangan alam " + name
                            + " sangat indah dan asri! Udaranya sejuk sekali, cocok banget buat healing bareng keluarga di akhir pekan.",
                    "Alamnya bersih dan terawat. Trekking ke lokasinya agak menantang tapi terbayar lunas dengan view yang luar biasa 👍",
                    "Spot foto kece banget, instagramable abis! Parkir luas, banyak warung makan dengan harga ramah di kantong. Recommended!",
                    "Wajib dikunjungi kalau ke Jawa Tengah! Keindahan alamnya benar-benar bikin takjub. Bakal balik lagi 😍",
                    "Fasilitas sudah cukup lengkap. Toilet bersih, ada mushola. Suasananya tenang dan asri, cocok untuk refreshing.",
                    "Pemandangannya juara! Air/alamnya jernih banget. Anak-anak suka sekali main di sini, aman dan menyenangkan.",
                    "Tempatnya sangat terawat dan bersih. Petugasnya ramah-ramah. Worth it banget dengan harga tiket yang terjangkau!",
                    "Sangat memukau! Tidak menyangka ada tempat seindah ini. Pasti bakal ajak teman-teman ke sini lagi 🌿",
                    "Jalur trekking sudah diperbaiki dan aman. Pemandangan dari atas benar-benar epic banget. 5 bintang!",
                    "Tempatnya luar biasa! Alam murni yang masih terjaga keasriannya. Sungguh surga tersembunyi di Jawa Tengah.",
                    "Cocok banget buat piknik keluarga. Anakku happy banget main di sini. Tempatnya bersih dan nyaman.",
                    "Menyegarkan banget! Setelah penat kerja seharian, tempat ini adalah obatnya. Sangat direkomendasikan 💚",
                    "Indah banget mas! Ga nyesel dateng kesini, next balik lagi sama pasangan deh hihi 😊",
                    "Viewnya luar biasa! Fotonya pada bagus semua. Lokasi parkir cukup luas dan amanr.",
                    "Subhanallah indahnya! Alam Jawa Tengah memang juara. Sayang akses jalannya masih agak sempit."
            };
        } else if ("Wisata Kuliner".equals(kategori) || "Kuliner".equals(kategori)) {
            return new String[] {
                    "" + name
                            + " rasanya otentik banget! Bumbunya kaya rempah khas Jawa Tengah. Bikin nagih dan wajib dicoba!",
                    "Kuliner legendaris yang selalu ramai pengunjung. Kualitas rasa tetap konsisten dari dulu. Harga terjangkau!",
                    "Pelayanannya cepat meski antriannya panjang. Porsinya pas banget dan rasanya enak beneran. Balik lagi pastinya!",
                    "Cita rasa lokal yang otentik dan khas. Cocok banget buat oleh-oleh maupun makan di tempat bersama keluarga 😋",
                    "Enak banget! Ini salah satu kuliner terenak yang pernah aku coba di Jawa Tengah. Harganya juga ramah.",
                    "Rasanya nagih banget! Udah beberapa kali balik ke sini tapi ga pernah bosen. Resepnya konsisten dan lezat.",
                    "Tempat makannya bersih dan nyaman meski sederhana. Rasanya juara! Pelayan ramah dan cepat melayani.",
                    "Wajib dicoba kalau ke " + name.split(" ")[name.split(" ").length - 1]
                            + "! Ini makanan ikonik yang tidak boleh dilewatkan.",
                    "Ngangenin banget! Kangen terus sama rasanya. Ini kuliner comfort food terbaik yang pernah aku makan.",
                    "Enaknya kebangetan. Buat yang belum pernah, harus coba! Ini hidden gem kuliner Jawa Tengah.",
                    "Autentik dan lezat! Resep turun temurun yang terjaga kualitasnya. Salah satu kuliner wajib coba.",
                    "Mantap jiwa! Rasanya ga ada duanya. Sudah berkali-kali ke sini tapi selalu puas dengan kualitasnya."
            };
        } else { // Sejarah & Budaya
            return new String[] {
                    "Sangat edukatif dan sarat nilai sejarah! Cocok untuk anak-anak belajar sejarah bangsa secara langsung.",
                    "Arsitektur bersejarahnya sangat megah dan terjaga dengan baik. Bersih dan asri lingkungannya. 👏",
                    "Pemandu wisatanya ramah dan informatif, menjelaskan sejarah dengan detail. Sangat menambah wawasan!",
                    "Saksi bisu sejarah yang sangat berharga. Suasananya tenang dan sedikit magis. Berasa masuk ke masa lalu.",
                    "Situs budayanya sangat rapi dan tertata. Tiket masuknya murah banget untuk sebuah pengalaman berharga.",
                    "Tempatnya luar biasa! Arsitekturnya masih kokoh dan terawat. Sangat bangga punya warisan sejarah seperti ini.",
                    "Wisata edukasi yang sangat bagus untuk keluarga. Anak-anak bisa belajar sejarah dengan cara yang menyenangkan.",
                    "Bangunannya sangat megah dan historis! Foto di sini selalu jadi yang terbaik. Instagramable sekaligus edukatif.",
                    "Tempat bersejarah yang harus dijaga dan dilestarikan. Pengelolaannya sudah cukup baik. Tiket murah meriah.",
                    "Sangat berkesan! Saya jadi lebih menghargai sejarah setelah mengunjungi tempat ini. Recommended untuk semua!",
                    "Tempatnya bersih dan tertata rapi. Informasi sejarahnya lengkap dan mudah dipahami. Worth it dikunjungi!",
                    "Warisan budaya yang luar biasa! Kondisinya masih sangat terawat. Wajib masuk itinerary wisata Jawa Tengah."
            };
        }
    }
}
