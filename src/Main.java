import java.io.OutputStream;
import java.io.PrintStream;
import java.text.Collator;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeSet;
import java.util.function.BooleanSupplier;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static final Locale TR_LOCALE = Locale.forLanguageTag("tr");
    static final Collator TR_COLLATOR = Collator.getInstance(TR_LOCALE);
    static boolean detayliCizimAktif = true;

    static {
        TR_COLLATOR.setStrength(Collator.PRIMARY);
    }

    static class GirdiSonuException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }

    interface VeriYapisiModulu {
        void varsayilanVerileriYukle();

        void menuDongusu();
    }

    static abstract class TemelVeriYapisi implements VeriYapisiModulu {
        private boolean ilkAcilis = true;

        protected abstract boolean bosMu();

        public final void menu() {
            if (ilkAcilis && bosMu()) {
                ilkAcilis = false;
                varsayilanVerileriYukle();
            }
            menuDongusu();
        }
    }

    static final String[] ILLER_50 = {
            "Adana", "Adıyaman", "Afyonkarahisar", "Ağrı", "Aksaray",
            "Amasya", "Ankara", "Antalya", "Artvin", "Aydın",
            "Balıkesir", "Bilecik", "Bingöl", "Bitlis", "Bolu",
            "Burdur", "Bursa", "Çanakkale", "Çankırı", "Çorum",
            "Denizli", "Diyarbakır", "Edirne", "Elazığ", "Erzincan",
            "Erzurum", "Eskişehir", "Gaziantep", "Giresun", "Gümüşhane",
            "Hakkari", "Hatay", "Isparta", "Mersin", "İstanbul",
            "İzmir", "Kars", "Kastamonu", "Kayseri", "Kırklareli",
            "Kırşehir", "Kocaeli", "Konya", "Kütahya", "Malatya",
            "Manisa", "Kahramanmaraş", "Mardin", "Muğla", "Muş"
    };

    static final String[] ULKELER_BASKENTLER_50 = {
            "Türkiye - Ankara", "Almanya - Berlin", "Fransa - Paris", "İtalya - Roma", "İspanya - Madrid",
            "Japonya - Tokyo", "Güney Kore - Seul", "İngiltere - Londra", "Hollanda - Amsterdam", "Belçika - Brüksel",
            "İsviçre - Bern", "Avusturya - Viyana", "İsveç - Stokholm", "Norveç - Oslo", "Finlandiya - Helsinki",
            "Danimarka - Kopenhag", "Polonya - Varşova", "Yunanistan - Atina", "Portekiz - Lizbon", "Kanada - Ottawa",
            "Brezilya - Brasilia", "Arjantin - Buenos Aires", "Meksika - Meksiko", "Avustralya - Canberra", "Yeni Zelanda - Wellington",
            "Hindistan - Yeni Delhi", "Çin - Pekin", "Endonezya - Cakarta", "Mısır - Kahire", "Fas - Rabat",
            "Güney Afrika - Pretoria", "Rusya - Moskova", "Ukrayna - Kiev", "Romanya - Bükreş", "Bulgaristan - Sofya",
            "Macaristan - Budapeşte", "Çekya - Prag", "Hırvatistan - Zagreb", "Sırbistan - Belgrad", "Azerbaycan - Bakü",
            "Gürcistan - Tiflis", "İran - Tahran", "Irak - Bağdat", "Katar - Doha", "Birleşik Arap Emirlikleri - Abu Dabi",
            "Suudi Arabistan - Riyad", "Tunus - Tunus", "Cezayir - Cezayir", "Şili - Santiago", "Peru - Lima"
    };

    static final String[] TARIH_BILIM_50 = {
            "Al-Harezmi", "İbn-i Sina", "Ada Lovelace", "Alan Turing", "Nikola Tesla",
            "Marie Curie", "Galileo Galilei", "Isaac Newton", "Albert Einstein", "Farabi",
            "Biruni", "Uluğ Bey", "Ali Kuşçu", "Cezeri", "Archimedes",
            "Pisagor", "Öklid", "Hypatia", "Johannes Kepler", "Blaise Pascal",
            "Gottfried Wilhelm Leibniz", "Grace Hopper", "Dennis Ritchie", "Ken Thompson", "Linus Torvalds",
            "Tim Berners-Lee", "Donald Knuth", "Edsger Dijkstra", "Claude Shannon", "Richard Feynman",
            "Rosalind Franklin", "Charles Darwin", "Gregor Mendel", "Louis Pasteur", "Alexander Fleming",
            "Michael Faraday", "James Clerk Maxwell", "Heinrich Hertz", "Max Planck", "Niels Bohr",
            "Werner Heisenberg", "Erwin Schrödinger", "Katherine Johnson", "Margaret Hamilton", "Hedy Lamarr",
            "Vinton Cerf", "Bjarne Stroustrup", "James Gosling", "Guido van Rossum", "Barbara Liskov"
    };

    static final String[] TURISTIK_YERLER_50 = {
            "Kapadokya", "Efes Antik Kenti", "Pamukkale", "Sümela Manastırı", "Göbeklitepe",
            "Nemrut Dağı", "Salda Gölü", "Uzungöl", "Safranbolu Evleri", "Aspendos",
            "Olympus", "Bafa Gölü", "Çatalhöyük", "Zeugma", "Harran",
            "Ani Harabeleri", "Mardin Taş Evleri", "Amasra", "Abant Gölü", "Ihlara Vadisi",
            "Eyfel Kulesi", "Kolezyum", "Sagrada Familia", "Big Ben", "Akropolis",
            "Machu Picchu", "Petra Antik Kenti", "Tac Mahal", "Büyük Sedir", "Santorini",
            "Alhambra Sarayı", "Neuschwanstein", "Stonehenge", "Louvre Müzesi", "Prag Köprüsü",
            "Hallstatt", "Reykjavik Fiyortları", "Banff Milli Parkı", "Grand Canyon", "Yosemite",
            "İguazu Şelaleleri", "Kilimanjaro", "Angkor Wat", "Kyoto Tapınakları", "Bora Bora",
            "Amalfi Sahili", "Dubrovnik Surları", "Cappadocia Balonları", "Bosphorus Boğazı", "Tuz Gölü"
    };

    static final String[] YAZILIM_TERIMLERI_50 = {
            "LinkedList", "BinarySearchTree", "HashTable", "Recursion", "GraphBFS",
            "GraphDFS", "DynamicProgramming", "QuickSort", "MergeSort", "HeapSort",
            "DijkstraAlgorithm", "AVLTree", "RedBlackTree", "TrieStructure", "StackLIFO",
            "QueueFIFO", "PriorityQueue", "BitwiseShift", "Polymorphism", "Encapsulation",
            "Inheritance", "Abstraction", "Concurrency", "Deadlock", "MutexLock",
            "RESTfulAPI", "Microservices", "DockerContainer", "Kubernetes", "CI_CD_Pipeline",
            "RelationalSQL", "Normalization", "IndexingBTree", "ACID_Transactions", "TCP_IP_Stack",
            "DNS_Resolution", "TLS_Encryption", "OAuth2_Token", "GarbageCollection", "JVM_Bytecode",
            "PointerReference", "MemoryHeap", "CallStackFrame", "Memoization", "GreedyApproach",
            "Backtracking", "SlidingWindow", "TwoPointers", "TopologicalSort", "MinimumSpanningTree"
    };

    static final String[] ISIMLER_50 = {
            "Samed Ülker", "Batuhan Kayış", "Yiğit Demir", "Ahmet Yılmaz", "Ayşe Kaya",
            "Mehmet Çelik", "Zeynep Şahin", "Mustafa Yıldız", "Elif Yıldırım", "Emre Aydın",
            "Büşra Özdemir", "Burak Arslan", "Esra Doğan", "Kerem Kılıç", "Merve Aslan",
            "Hakan Çetin", "Selin Kara", "Oğuz Koç", "Ceren Kurt", "Kaan Özkan",
            "Deniz Şimşek", "İrem Polat", "Yusuf Korkmaz", "Melis Özsoy", "Taha Erdoğan",
            "Ecem Güneş", "Onur Taş", "Dilara Aksoy", "Furkan Yavuz", "Cansu Tekin",
            "Mertcan Bulut", "Sude Karahan", "Alperen Yalçın", "İlayda Kalkan", "Umut Bozkurt",
            "Gökçe Kaplan", "Baran Sezer", "Ebru Keskin", "Arda Tunç", "Pınar Uçar",
            "Tolga Başar", "Nisa Soylu", "Berkay Duman", "Aslıhan Yüksel", "Sinan Karaca",
            "Hazal Öztürk", "Enes Toprak", "Beyza Avcı", "Koray Salman", "Yasemin Turan"
    };

    static final String[] AVL_MODULLER_50 = {
            "Kullanıcı Kimlik Doğrulama", "Oturum Yönetimi", "Yetki Kontrolü", "Veri Doğrulama", "Önbellek Katmanı",
            "Arama İndeksi", "Sıralama Motoru", "Kuyruk Yöneticisi", "Olay Dinleyici", "Günlükleme Servisi",
            "Hata Yakalayıcı", "Yapılandırma Okuyucu", "Bağlantı Havuzu", "İşlem Yöneticisi", "Dosya Okuyucu",
            "Dosya Yazıcı", "Şifreleme Modülü", "Anahtar Üretici", "İmza Doğrulama", "Ağ İstemcisi",
            "Ağ Sunucusu", "Paket Çözümleyici", "Protokol Dönüştürücü", "Sıkıştırma Motoru", "Açma Motoru",
            "Zamanlayıcı Servisi", "Görev Dağıtıcı", "İş Parçacığı Havuzu", "Bellek İzleyici", "Performans Sayacı",
            "Metrik Toplayıcı", "Sağlık Kontrolü", "Yük Dengeleyici", "Yönlendirme Tablosu", "Alan Adı Çözücü",
            "Sertifika Yöneticisi", "Bildirim Servisi", "Mesaj Aracısı", "Veri Aktarım Hattı", "Dönüşüm Filtresi",
            "Rapor Oluşturucu", "Grafik Çizici", "Sorgu Planlayıcı", "Optimizasyon Motoru", "Yedekleme Servisi",
            "Geri Yükleme Servisi", "Sürüm Denetleyici", "Eklenti Yükleyici", "Dil Çevirici", "Sistem Kapatıcı"
    };

    static final String[] HEAP_GOREVLER_50 = {
            "Çekirdek Kesmesi İşle", "Bellek Sızıntısı Onar", "Veritabanı Yedeği Al", "Güvenlik Yaması Uygula", "Ağ Gecikmesi Analiz Et",
            "Sunucu Yükü Dengele", "Oturum Anahtarı Yenile", "Sertifika Süresi Kontrol Et", "Günlük Dosyaları Arşivle", "İndeks Yeniden Oluştur",
            "Önbellek Temizle", "Sorgu Performansı İyileştir", "Disk Alanı Denetle", "İş Parçacığı Kilit Çöz", "Bağlantı Havuzu Ayarla",
            "API Hız Sınırı Güncelle", "Hata Raporu İncele", "Birim Testleri Çalıştır", "Entegrasyon Testi Başlat", "Kod Tarama Yap",
            "Bağımlılıkları Güncelle", "Sürüm Paketi Hazırla", "Konteyner İmajı Oluştur", "Küme Düğümü Ekle", "Yedek Sunucu Eşitle",
            "Veri Tutarlılığı Doğrula", "Şifreleme Anahtarı Döndür", "Erişim İzinleri Denetle", "Güvenlik Duvarı Kuralı Ekle", "DDoS Koruması Etkinleştir",
            "Anormallik Tespiti Çalıştır", "Sistem Metrikleri Kaydet", "Uyarı Eşiği Kalibre Et", "Otomatik Ölçekleme Test Et", "Felaket Kurtarma Tatbikatı",
            "Kullanıcı Geri Bildirimi Oku", "Arayüz Yanıt Süresi Ölç", "Belgeleme Güncelle", "Eğitim Ortamı Sıfırla", "Örnek Veri Yükle",
            "Rapor Şablonu Düzenle", "Bildirim Kuyruğu Boşalt", "Zamanlanmış Görev Ekle", "Eski Kayıtları Temizle", "İstatistikleri Hesapla",
            "Ağ Topolojisi Çıkar", "Donanım Sıcaklığı Oku", "Güç Tüketimi İzle", "Sistem Sağlığı Raporla", "Kapanış Kontrolü Yap"
    };

    static final String[] GRAF_SEHIRLER_20 = {
            "Aksaray", "Ankara", "Konya", "Kayseri", "Nevşehir",
            "Niğde", "Kırşehir", "Eskişehir", "İstanbul", "İzmir",
            "Bursa", "Antalya", "Adana", "Mersin", "Gaziantep",
            "Samsun", "Trabzon", "Erzurum", "Sivas", "Malatya"
    };

    static String kucukHarfTr(String metin) {
        return metin == null ? "" : metin.toLowerCase(TR_LOCALE);
    }

    static boolean esitTr(String a, String b) {
        if (a == null || b == null) {
            return a == b;
        }
        return kucukHarfTr(a.trim()).equals(kucukHarfTr(b.trim()));
    }

    static int sonrakiAsal(int n) {
        for (int aday = Math.max(2, n); ; aday++) {
            boolean asal = true;
            for (int i = 2; (long) i * i <= aday; i++) {
                if (aday % i == 0) {
                    asal = false;
                    break;
                }
            }
            if (asal) {
                return aday;
            }
        }
    }

    static int karsilastirTr(String a, String b) {
        if (a == null && b == null) {
            return 0;
        }
        if (a == null) {
            return -1;
        }
        if (b == null) {
            return 1;
        }
        return TR_COLLATOR.compare(a.trim(), b.trim());
    }

    static void girdiBitti() {
        throw new GirdiSonuException();
    }

    static int sayiOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                if (!scanner.hasNextLine()) {
                    girdiBitti();
                }
                String satir = scanner.nextLine().trim();
                return Integer.parseInt(satir);
            } catch (NumberFormatException e) {
                System.out.println("-> Hata: Lütfen geçerli bir tam sayı giriniz!");
            } catch (NoSuchElementException | IllegalStateException e) {
                girdiBitti();
            }
        }
    }

    static String metinOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                if (!scanner.hasNextLine()) {
                    girdiBitti();
                }
                String girdi = scanner.nextLine().trim();
                if (!girdi.isEmpty()) {
                    return girdi;
                }
                System.out.println("-> Hata: Bu alan boş bırakılamaz!");
            } catch (NoSuchElementException | IllegalStateException e) {
                girdiBitti();
            }
        }
    }

    static int testSayac = 0;
    static int testGecen = 0;

    static void testSonucu(String ad, BooleanSupplier test) {
        testSayac++;
        boolean basarili;
        PrintStream eskiOut = System.out;
        try {
            System.setOut(new PrintStream(OutputStream.nullOutputStream()));
            basarili = test.getAsBoolean();
        } catch (RuntimeException e) {
            basarili = false;
        } finally {
            System.setOut(eskiOut);
        }
        if (basarili) {
            testGecen++;
        }
        System.out.println((basarili ? "[PASS] " : "[FAIL] ") + testSayac + ". " + ad);
    }

    static void ucDurumTestleriniCalistir() {
        System.out.println("\n============ HIZLI DOĞRULAMA & UÇ DURUM (EDGE-CASE) TESTLERİ ============");
        testSayac = 0;
        testGecen = 0;

        testSonucu("Tek Yönlü Liste: boş listede silme, tek elemanı silme", () -> {
            TekYonluListe t = new TekYonluListe();
            t.bastanSil();
            t.sondanSil();
            t.basaEkle(10, "Aksaray");
            t.sondanSil();
            return t.bosMu();
        });

        testSonucu("Tek Yönlü Liste: sırala, ters çevir, tekrar edenleri sil", () -> {
            TekYonluListe t = new TekYonluListe();
            t.sonaEkle(3, "c");
            t.sonaEkle(1, "a");
            t.sonaEkle(3, "c");
            t.sonaEkle(2, "b");
            t.tekrarSil();
            t.sirala();
            boolean artan = t.head.data == 1 && t.head.next.data == 2 && t.head.next.next.data == 3
                    && t.head.next.next.next == null;
            t.tersCevir();
            return artan && t.head.data == 3 && t.head.next.next.data == 1;
        });

        testSonucu("Çift Yönlü Dairesel Liste: tek düğüm silme ve sola/sağa döndürme", () -> {
            CiftYonluDaireselListe tek = new CiftYonluDaireselListe();
            tek.basaEkle(5, "Kapadokya");
            tek.degerSil(5);
            if (!tek.bosMu()) {
                return false;
            }
            CiftYonluDaireselListe d = new CiftYonluDaireselListe();
            for (int i = 1; i <= 5; i++) {
                d.sonaEkle(i, "k" + i);
            }
            d.solaKaydir(7);
            boolean solOk = d.head.data == 3;
            d.sagaKaydir(2);
            return solOk && d.head.data == 1 && d.boyut() == 5;
        });

        testSonucu("BST: tekrarlı anahtar, yaprak / tek çocuklu / iki çocuklu silme", () -> {
            IkiliAramaAgaci b = new IkiliAramaAgaci();
            b.ekle(50, "Kok");
            b.ekle(50, "Tekrar");
            b.sil(50);
            if (!b.bosMu()) {
                return false;
            }
            for (int k : new int[]{50, 30, 70, 20, 40, 60, 80}) {
                b.ekle(k, "t");
            }
            b.sil(20);
            b.sil(30);
            b.sil(50);
            return b.dugumSayisi(b.kok) == 4 && b.bstDogruMu(b.kok, Long.MIN_VALUE, Long.MAX_VALUE)
                    && !b.ara(50) && b.ara(40);
        });

        testSonucu("Hash Table: Türkçe İ/i, büyük-küçük harf eşleşmesi ve rehash sonrası arama", () -> {
            GelismisHashTable h = new GelismisHashTable(53);
            if (h.harfDegeri('İ') != 12 || h.harfDegeri('i') != 12
                    || h.harfDegeri('I') != 11 || h.harfDegeri('ı') != 11) {
                return false;
            }
            h.ekle("Newton", "a", true);
            h.ekle("İsmail Çelik", "b", true);
            if (h.bul("NEWTON") == null || h.bul("ismail çelik") == null) {
                return false;
            }
            h.rehash(101);
            return h.bul("newton") != null && h.bul("İSMAİL ÇELİK") != null && h.bul("yok bu") == null;
        });

        testSonucu("Graf: geçersiz kenar koruması ve yol silme", () -> {
            SehirAgiGraf g = new SehirAgiGraf();
            boolean gecersiz = g.kenarEkle(0, 0, 100) || g.kenarEkle(-1, 2, 50) || g.kenarEkle(0, 1, -10);
            return !gecersiz && g.kenarSil(0, 1) && !g.kenarSil(0, 1) && !g.kenarSil(0, 0);
        });

        testSonucu("AVL: 3000 rastgele ekle/sil sonrası BST sırası, yükseklik ve |BF|<=1 korunuyor", () -> {
            AvlAgaci a = new AvlAgaci();
            TreeSet<Integer> referans = new TreeSet<>();
            Random r = new Random(42);
            for (int i = 0; i < 3000; i++) {
                int k = r.nextInt(500);
                if (r.nextBoolean()) {
                    a.ekle(k, "m", true);
                    referans.add(k);
                } else if (referans.remove(k)) {
                    a.sil(k);
                }
            }
            return a.ozellikleriDogrula() && a.dugumSayisi(a.kok) == referans.size();
        });

        testSonucu("Heap: heap özelliği korunuyor, çıkış sırası (öncelik, geliş sırası) doğru", () -> {
            OncelikliKuyrukHeap h = new OncelikliKuyrukHeap();
            Random r = new Random(7);
            for (int i = 0; i < 200; i++) {
                h.ekle(r.nextInt(20), "g" + i, true);
            }
            if (!h.heapOzelligiDogrula()) {
                return false;
            }
            int onceki = -1;
            long oncekiSira = -1;
            while (h.boyut > 0) {
                OncelikliKuyrukHeap.Gorev g = h.tepeyiCikar();
                if (g.oncelik < onceki || (g.oncelik == onceki && g.sira < oncekiSira)) {
                    return false;
                }
                onceki = g.oncelik;
                oncekiSira = g.sira;
            }
            return true;
        });

        testSonucu("Dijkstra: tüm şehir çiftlerinde Floyd-Warshall ile aynı sonucu veriyor", () -> {
            SehirAgiGraf g = new SehirAgiGraf();
            int n = GRAF_SEHIRLER_20.length;
            long sonsuz = Long.MAX_VALUE / 4;
            long[][] d = new long[n][n];
            for (int i = 0; i < n; i++) {
                Arrays.fill(d[i], sonsuz);
                d[i][i] = 0;
                for (SehirAgiGraf.Kenar k : g.komsuluk[i]) {
                    d[i][k.hedef] = Math.min(d[i][k.hedef], k.mesafe);
                }
            }
            for (int k = 0; k < n; k++) {
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int beklenen = d[i][j] >= sonsuz ? -1 : (int) d[i][j];
                    if (g.enKisaMesafe(i, j) != beklenen) {
                        return false;
                    }
                }
            }
            return g.enKisaMesafe(0, 8) == 675 && g.primMst(0, true) == PRIM_BEKLENEN_TOPLAM;
        });

        testSonucu("Josephus: n=7,k=3 -> 4 ve klasik n=41,k=3 -> 31", () -> {
            TekYonluDaireselListe d7 = new TekYonluDaireselListe();
            for (int i = 1; i <= 7; i++) {
                d7.sonaEkle(i, "k" + i);
            }
            TekYonluDaireselListe d41 = new TekYonluDaireselListe();
            for (int i = 1; i <= 41; i++) {
                d41.sonaEkle(i, "k" + i);
            }
            return d7.josephusHesapla(3, true).data == 4 && d41.josephusHesapla(3, true).data == 31;
        });

        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("Test Sonucu: " + testGecen + "/" + testSayac + " senaryo başarıyla geçti.");
        System.out.println("===============================================================================\n");
    }

    static final long PRIM_BEKLENEN_TOPLAM = 3912L;

    static class TekYonluListe extends TemelVeriYapisi {
        static class Node {
            int data;
            String yer;
            Node next;

            Node(int data, String yer) {
                this.data = data;
                this.yer = yer;
            }
        }

        Node head = null;

        @Override
        protected boolean bosMu() {
            return head == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            basaEkle(102, "VERİ YAPILARI VE ALGORİTMA DERSİ");
            basaEkle(101, "SAMED SATILMIŞ ÜLKER");
            elliOrnekYukle(true);
            arayaEkle(101, 105, "AKSARAY ÜNİVERSİTESİ YAZILIM MÜH.", true);
            indekseEkle(2, 106, "250211024 ÖĞRENCİ KAYDI", true);
        }

        void basaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            yeni.next = head;
            head = yeni;
        }

        void sonaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = yeni;
                return;
            }
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = yeni;
        }

        void elliOrnekYukle(boolean sessiz) {
            for (int i = 0; i < ILLER_50.length; i++) {
                sonaEkle(i + 1, ILLER_50[i]);
            }
            if (!sessiz) {
                System.out.println("-> 50 farklı İl kaydı Tek Yönlü Bağlı Listeye eklendi!");
            }
        }

        void arayaEkle(int hedef, int data, String yer) {
            arayaEkle(hedef, data, yer, false);
        }

        void arayaEkle(int hedef, int data, String yer, boolean sessiz) {
            Node temp = head;
            int adim = 0;
            while (temp != null && temp.data != hedef) {
                temp = temp.next;
                adim++;
            }
            if (temp != null) {
                Node yeni = new Node(data, yer);
                yeni.next = temp.next;
                temp.next = yeni;
                if (!sessiz) {
                    System.out.println("-> " + hedef + " değerinden sonra [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
                }
            } else if (!sessiz) {
                System.out.println("-> Hedef değer (" + hedef + ") bulunamadı! (Kontrol edilen düğüm: " + adim + ")");
            }
        }

        void indekseEkle(int indeks, int data, String yer) {
            indekseEkle(indeks, data, yer, false);
        }

        void indekseEkle(int indeks, int data, String yer, boolean sessiz) {
            if (indeks < 0) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz indeks!");
                }
                return;
            }
            if (indeks == 0) {
                basaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> 0. indekse (başa) [" + data + " - " + yer + "] eklendi (Adım: 1).");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            for (int i = 0; i < indeks - 1 && temp != null; i++) {
                temp = temp.next;
                adim++;
            }
            if (temp == null) {
                if (!sessiz) {
                    System.out.println("-> İndeks liste boyutunu aşıyor! (Adım: " + adim + ")");
                }
                return;
            }
            Node yeni = new Node(data, yer);
            yeni.next = temp.next;
            temp.next = yeni;
            if (!sessiz) {
                System.out.println("-> " + indeks + ". indekse [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
            }
        }

        void bastanSil() {
            if (head == null) {
                System.out.println("-> Liste zaten boş!");
                return;
            }
            System.out.println("-> Baştan silindi: [" + head.data + " - " + head.yer + "] (Adım: 1)");
            head = head.next;
        }

        void sondanSil() {
            if (head == null) {
                System.out.println("-> Liste zaten boş!");
                return;
            }
            if (head.next == null) {
                System.out.println("-> Son eleman silindi: [" + head.data + " - " + head.yer + "] (Adım: 1)");
                head = null;
                return;
            }
            Node temp = head;
            int adim = 1;
            while (temp.next.next != null) {
                temp = temp.next;
                adim++;
            }
            System.out.println("-> Sondan silindi: [" + temp.next.data + " - " + temp.next.yer + "] (Adım: " + adim + ")");
            temp.next = null;
        }

        void degerSil(int silinecek) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (head.data == silinecek) {
                bastanSil();
                return;
            }
            Node temp = head;
            int adim = 1;
            while (temp.next != null && temp.next.data != silinecek) {
                temp = temp.next;
                adim++;
            }
            if (temp.next != null) {
                System.out.println("-> [" + silinecek + " - " + temp.next.yer + "] listeden silindi (Karşılaştırma/Adım: " + adim + ").");
                temp.next = temp.next.next;
            } else {
                System.out.println("-> Eleman bulunamadı! (Karşılaştırma/Adım: " + adim + ")");
            }
        }

        void ara(int aranan) {
            Node temp = head;
            int pos = 0;
            int karsilastirma = 0;
            while (temp != null) {
                karsilastirma++;
                if (temp.data == aranan) {
                    System.out.println("-> BULUNDU! " + aranan + " (" + temp.yer + ") değeri " + pos + ". indekste. (Karşılaştırma: " + karsilastirma + ")");
                    return;
                }
                temp = temp.next;
                pos++;
            }
            System.out.println("-> " + aranan + " listede YOK. (Karşılaştırma: " + karsilastirma + ")");
        }

        void yerAra(String arananYer) {
            Node temp = head;
            int pos = 0;
            int karsilastirma = 0;
            boolean bulundu = false;
            String arananKucuk = kucukHarfTr(arananYer);
            while (temp != null) {
                karsilastirma++;
                if (kucukHarfTr(temp.yer).contains(arananKucuk)) {
                    System.out.println("-> Eşleşme: [" + temp.data + " - " + temp.yer + "] (İndeks: " + pos + ")");
                    bulundu = true;
                }
                temp = temp.next;
                pos++;
            }
            System.out.println("-> Arama tamamlandı (Toplam kontrol edilen düğüm: " + karsilastirma + ").");
            if (!bulundu) {
                System.out.println("-> \"" + arananYer + "\" ile eşleşen il bulunamadı.");
            }
        }

        void tersCevir() {
            if (head == null || head.next == null) {
                System.out.println("-> Liste zaten boş veya tek elemanlı.");
                return;
            }
            Node onceki = null;
            Node mevcut = head;
            Node sonraki;
            int adim = 0;
            while (mevcut != null) {
                sonraki = mevcut.next;
                mevcut.next = onceki;
                onceki = mevcut;
                mevcut = sonraki;
                adim++;
            }
            head = onceki;
            System.out.println("-> Liste başarıyla ters çevrildi! (İşlenen düğüm: " + adim + ")");
        }

        void sirala() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            boolean degisti;
            int karsilastirma = 0;
            int takas = 0;
            do {
                degisti = false;
                Node temp = head;
                while (temp.next != null) {
                    karsilastirma++;
                    if (temp.data > temp.next.data) {
                        int tData = temp.data;
                        String tYer = temp.yer;
                        temp.data = temp.next.data;
                        temp.yer = temp.next.yer;
                        temp.next.data = tData;
                        temp.next.yer = tYer;
                        degisti = true;
                        takas++;
                    }
                    temp = temp.next;
                }
            } while (degisti);
            System.out.println("-> Liste sayısal değerine göre küçükten büyüğe sıralandı! (Karşılaştırma: " + karsilastirma + ", Takas: " + takas + ")");
        }

        void yerAlfabetikSirala() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            boolean degisti;
            int karsilastirma = 0;
            int takas = 0;
            do {
                degisti = false;
                Node temp = head;
                while (temp.next != null) {
                    karsilastirma++;
                    if (karsilastirTr(temp.yer, temp.next.yer) > 0) {
                        int tData = temp.data;
                        String tYer = temp.yer;
                        temp.data = temp.next.data;
                        temp.yer = temp.next.yer;
                        temp.next.data = tData;
                        temp.next.yer = tYer;
                        degisti = true;
                        takas++;
                    }
                    temp = temp.next;
                }
            } while (degisti);
            System.out.println("-> Liste il adına göre Türkçe alfabetik (A-Z) sıralandı! (Karşılaştırma: " + karsilastirma + ", Takas: " + takas + ")");
        }

        void tekrarSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            int silinenAdet = 0;
            int karsilastirma = 0;
            Node mevcut = head;
            while (mevcut != null) {
                Node gezgin = mevcut;
                while (gezgin.next != null) {
                    karsilastirma++;
                    boolean birebirAyni = gezgin.next.data == mevcut.data
                            && esitTr(gezgin.next.yer, mevcut.yer);
                    if (birebirAyni) {
                        gezgin.next = gezgin.next.next;
                        silinenAdet++;
                    } else {
                        gezgin = gezgin.next;
                    }
                }
                mevcut = mevcut.next;
            }
            System.out.println("-> Birebir yinelenen " + silinenAdet + " kayıt temizlendi! (Karşılaştırma: " + karsilastirma + ")");
        }

        void istatistik() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            int min = head.data;
            int max = head.data;
            int sayac = 0;
            String minYer = head.yer;
            String maxYer = head.yer;
            double toplam = 0;
            Node temp = head;
            while (temp != null) {
                if (temp.data < min) {
                    min = temp.data;
                    minYer = temp.yer;
                }
                if (temp.data > max) {
                    max = temp.data;
                    maxYer = temp.yer;
                }
                toplam += temp.data;
                sayac++;
                temp = temp.next;
            }
            Node yavas = head;
            Node hizli = head;
            while (hizli != null && hizli.next != null) {
                yavas = yavas.next;
                hizli = hizli.next.next;
            }
            int[] degerler = new int[sayac];
            Node gez = head;
            for (int i = 0; i < sayac; i++) {
                degerler[i] = gez.data;
                gez = gez.next;
            }
            Arrays.sort(degerler);
            double ortanca = (sayac % 2 == 1)
                    ? degerler[sayac / 2]
                    : (degerler[sayac / 2 - 1] + degerler[sayac / 2]) / 2.0;
            System.out.println("\n--- TEK YÖNLÜ LİSTE İSTATİSTİKLERİ ---");
            System.out.println("Eleman Sayısı                  : " + sayac);
            System.out.println("Toplam                         : " + (long) toplam);
            System.out.printf("Ortalama                       : %.2f\n", (toplam / sayac));
            System.out.println("En Küçük / En Büyük            : " + min + " (" + minYer + ") | " + max + " (" + maxYer + ")");
            System.out.println("Ortanca (Medyan, sıralı değerler): " + (ortanca == Math.floor(ortanca) ? String.valueOf((long) ortanca) : String.format("%.1f", ortanca)));
            System.out.println("Listenin Ortasındaki Düğüm     : " + yavas.data + " (" + yavas.yer + ")");
        }

        void yazdir() {
            if (!detayliCizimAktif) {
                System.out.println("\n[TEK YÖNLÜ LİSTE]: " + (head == null ? "BOŞ" : "Dolu (Baş: " + head.data + ":" + head.yer + ")"));
                return;
            }
            System.out.print("\n[TEK YÖNLÜ LİSTE - TÜM ELEMANLAR]: ");
            if (head == null) {
                System.out.println("BOŞ (null)");
                return;
            }
            Node temp = head;
            int sayac = 0;
            while (temp != null) {
                System.out.print("[" + temp.data + ":" + temp.yer + "] -> ");
                temp = temp.next;
                sayac++;
            }
            System.out.println("null (Toplam: " + sayac + ")");
        }

        void tumunuListele() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            System.out.println("\n--- TÜM İL KAYITLARI ---");
            Node temp = head;
            int sira = 1;
            while (temp != null) {
                System.out.println(sira + ". [" + temp.data + " - " + temp.yer + "]");
                temp = temp.next;
                sira++;
            }
        }

        @Override
        public void menuDongusu() {
            yazdir();
            while (true) {
                System.out.println("-------------------------------------------------------------------------");
                System.out.println("1- Başa Ekle (Sayı+İl)           | 9-  İl Adı ile Ara");
                System.out.println("2- Sona Ekle (Sayı+İl)           | 10- Listeyi Ters Çevir");
                System.out.println("3- Değerden Sonra Ekle           | 11- Sayıya Göre Sırala");
                System.out.println("4- İndekse Ekle                  | 12- İl Adına Göre A-Z Sırala");
                System.out.println("5- Baştan Sil                    | 13- Tekrar Edenleri Sil");
                System.out.println("6- Sondan Sil                    | 14- İstatistik & Ortanca Bul");
                System.out.println("7- Değere Göre Sil               | 15- +50 Farklı İl Örneği Yükle");
                System.out.println("8- Sayı Ara (İndeks Bul)         | 16- Tüm Kayıtları Satır Satır Göster");
                System.out.println("0- Ana Menüye Dön");
                System.out.println("-------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        basaEkle(sayiOku("Sayı: "), metinOku("İl adı: "));
                        break;
                    case 2:
                        sonaEkle(sayiOku("Sayı: "), metinOku("İl adı: "));
                        break;
                    case 3:
                        arayaEkle(sayiOku("Hangi sayıdan sonra: "), sayiOku("Eklenecek sayı: "), metinOku("İl adı: "));
                        break;
                    case 4:
                        indekseEkle(sayiOku("İndeks (0'dan başlar): "), sayiOku("Eklenecek sayı: "), metinOku("İl adı: "));
                        break;
                    case 5:
                        bastanSil();
                        break;
                    case 6:
                        sondanSil();
                        break;
                    case 7:
                        degerSil(sayiOku("Silinecek sayı değeri: "));
                        break;
                    case 8:
                        ara(sayiOku("Aranacak sayı: "));
                        break;
                    case 9:
                        yerAra(metinOku("Aranacak il adı: "));
                        break;
                    case 10:
                        tersCevir();
                        break;
                    case 11:
                        sirala();
                        break;
                    case 12:
                        yerAlfabetikSirala();
                        break;
                    case 13:
                        tekrarSil();
                        break;
                    case 14:
                        istatistik();
                        break;
                    case 15:
                        elliOrnekYukle(false);
                        break;
                    case 16:
                        tumunuListele();
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                yazdir();
            }
        }
    }

    static class CiftYonluListe extends TemelVeriYapisi {
        static class Node {
            int data;
            String yer;
            Node next;
            Node prev;

            Node(int data, String yer) {
                this.data = data;
                this.yer = yer;
            }
        }

        Node head = null;
        Node tail = null;

        @Override
        protected boolean bosMu() {
            return head == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            basaEkle(102, "VERİ YAPILARI VE ALGORİTMA DERSİ");
            basaEkle(101, "SAMED SATILMIŞ ÜLKER");
            elliOrnekYukle(true);
            arayaEkle(101, 105, "Belçika - Brüksel (Ara Kayıt)", true);
            indekseEkle(2, 106, "İsviçre - Bern (İndeks Kayıt)", true);
        }

        void basaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = tail = yeni;
                return;
            }
            yeni.next = head;
            head.prev = yeni;
            head = yeni;
        }

        void sonaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = tail = yeni;
                return;
            }
            tail.next = yeni;
            yeni.prev = tail;
            tail = yeni;
        }

        void elliOrnekYukle(boolean sessiz) {
            for (int i = 0; i < ULKELER_BASKENTLER_50.length; i++) {
                sonaEkle(i + 1, ULKELER_BASKENTLER_50[i]);
            }
            if (!sessiz) {
                System.out.println("-> 50 farklı Ülke-Başkent kaydı Çift Yönlü Bağlı Listeye eklendi!");
            }
        }

        void arayaEkle(int hedef, int data, String yer) {
            arayaEkle(hedef, data, yer, false);
        }

        void arayaEkle(int hedef, int data, String yer, boolean sessiz) {
            Node temp = head;
            int adim = 0;
            while (temp != null && temp.data != hedef) {
                temp = temp.next;
                adim++;
            }
            if (temp == null) {
                if (!sessiz) {
                    System.out.println("-> Hedef bulunamadı! (Adım: " + adim + ")");
                }
                return;
            }
            if (temp == tail || temp.next == null) {
                sonaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> " + hedef + " değerinden sonra (sona) [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
                }
                return;
            }
            Node yeni = new Node(data, yer);
            yeni.next = temp.next;
            yeni.prev = temp;
            temp.next.prev = yeni;
            temp.next = yeni;
            if (!sessiz) {
                System.out.println("-> " + hedef + " değerinden sonra [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
            }
        }

        void indekseEkle(int indeks, int data, String yer) {
            indekseEkle(indeks, data, yer, false);
        }

        void indekseEkle(int indeks, int data, String yer, boolean sessiz) {
            if (indeks < 0) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz indeks!");
                }
                return;
            }
            if (indeks == 0) {
                basaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> 0. indekse (başa) [" + data + " - " + yer + "] eklendi (Adım: 1).");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            for (int i = 0; i < indeks - 1 && temp != null; i++) {
                temp = temp.next;
                adim++;
            }
            if (temp == null) {
                if (!sessiz) {
                    System.out.println("-> İndeks liste boyutunu aşıyor! (Adım: " + adim + ")");
                }
                return;
            }
            if (temp == tail) {
                sonaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> " + indeks + ". indekse (sona) [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
                }
                return;
            }
            Node yeni = new Node(data, yer);
            yeni.next = temp.next;
            yeni.prev = temp;
            temp.next.prev = yeni;
            temp.next = yeni;
            if (!sessiz) {
                System.out.println("-> " + indeks + ". indekse [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
            }
        }

        void bastanSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            System.out.println("-> Baştan silindi: [" + head.data + " - " + head.yer + "] (Adım: 1)");
            if (head == tail) {
                head = tail = null;
                return;
            }
            head = head.next;
            head.prev = null;
        }

        void sondanSil() {
            if (tail == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            System.out.println("-> Sondan silindi: [" + tail.data + " - " + tail.yer + "] (Adım: 1)");
            if (head == tail) {
                head = tail = null;
                return;
            }
            tail = tail.prev;
            tail.next = null;
        }

        void degerSil(int silinecek) {
            Node temp = head;
            int adim = 1;
            while (temp != null && temp.data != silinecek) {
                temp = temp.next;
                adim++;
            }
            if (temp == null) {
                System.out.println("-> Eleman bulunamadı! (Adım: " + (adim - 1) + ")");
                return;
            }
            if (temp == head) {
                bastanSil();
                return;
            }
            if (temp == tail) {
                sondanSil();
                return;
            }
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
            System.out.println("-> [" + silinecek + " - " + temp.yer + "] aradan silindi (Adım: " + adim + ").");
        }

        void palindromKontrol() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            Node sol = head;
            Node sag = tail;
            int karsilastirma = 0;
            while (sol != null && sag != null && sol != sag && sol.prev != sag) {
                karsilastirma++;
                if (sol.data != sag.data || !esitTr(sol.yer, sag.yer)) {
                    System.out.println("-> SONUÇ: Liste PALİNDROM DEĞİLDİR. (Karşılaştırma: " + karsilastirma + ")");
                    return;
                }
                sol = sol.next;
                sag = sag.prev;
            }
            System.out.println("-> SONUÇ: Liste PALİNDROMDUR! (Karşılaştırma: " + karsilastirma + ")");
        }

        void ikiSumHedefBul(int hedefToplam) {
            System.out.println("-> Sayı toplamı " + hedefToplam + " olan ülke-başkent ikilileri aranıyor:");
            boolean bulundu = false;
            int karsilastirma = 0;
            for (Node i = head; i != null; i = i.next) {
                for (Node j = i.next; j != null; j = j.next) {
                    karsilastirma++;
                    if (i.data + j.data == hedefToplam) {
                        System.out.println("   Eşleşme: [" + i.data + ":" + i.yer + "] + [" + j.data + ":" + j.yer + "] = " + hedefToplam);
                        bulundu = true;
                    }
                }
            }
            System.out.println("   Toplam ikili kontrolü: " + karsilastirma);
            if (!bulundu) {
                System.out.println("   Uygun ikili bulunamadı.");
            }
        }

        void ardisikKodFarkAnalizi() {
            if (head == null || head.next == null) {
                System.out.println("-> Fark analizi için en az 2 kayıt gerekli!");
                return;
            }
            System.out.println("\n--- ARDIŞIK KAYIT KOD FARKI ANALİZİ ---");
            Node temp = head;
            int adim = 1;
            while (temp.next != null) {
                int fark = Math.abs(temp.next.data - temp.data);
                System.out.println(adim + ". Çift: " + temp.yer + " (" + temp.data + ") <==> " + temp.next.yer + " (" + temp.next.data + ") | Kod Farkı: " + fark);
                temp = temp.next;
                adim++;
            }
        }

        void tersCevir() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            Node eskiHead = head;
            Node mevcut = head;
            int adim = 0;
            while (mevcut != null) {
                Node sonraki = mevcut.next;
                mevcut.next = mevcut.prev;
                mevcut.prev = sonraki;
                mevcut = sonraki;
                adim++;
            }
            head = tail;
            tail = eskiHead;
            System.out.println("-> Çift yönlü liste pointer'ları ters çevrildi! (İşlenen düğüm: " + adim + ")");
        }

        void matematikselAnaliz() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            int min = head.data;
            int max = head.data;
            int adet = 0;
            double toplam = 0;
            System.out.println("\n--- ÜLKE-BAŞKENT BAZLI KAREKÖK & İSTATİSTİK ---");
            Node temp = head;
            while (temp != null) {
                if (temp.data < min) {
                    min = temp.data;
                }
                if (temp.data > max) {
                    max = temp.data;
                }
                toplam += temp.data;
                adet++;
                String kok = temp.data < 0 ? "Tanımsız" : String.format("%.2f", Math.sqrt(temp.data));
                System.out.println(adet + ". Kayıt: " + temp.yer + "\t| Değer: " + temp.data + "\t| Karekökü: " + kok);
                temp = temp.next;
            }
            System.out.printf("Adet: %d | Min: %d | Max: %d | Ortalama: %.2f\n", adet, min, max, (toplam / adet));
        }

        void usVeFaktoriyel() {
            int taban = sayiOku("Taban sayısı: ");
            int us = sayiOku("Üs sayısı (0-30 arası önerilir): ");
            if (us < 0) {
                System.out.println("-> Negatif üs tam sayı hesabında desteklenmiyor!");
            } else {
                try {
                    long sonuc = 1;
                    for (int i = 0; i < us; i++) {
                        sonuc = Math.multiplyExact(sonuc, (long) taban);
                    }
                    System.out.println("-> Üs Sonucu: " + taban + "^" + us + " = " + sonuc);
                } catch (ArithmeticException e) {
                    System.out.println("-> Uyarı: Sonuç 64-bit tam sayı (long) sınırını aştı!");
                }
            }
            int n = sayiOku("Faktöriyeli hesaplanacak sayı (0-20): ");
            if (n < 0 || n > 20) {
                System.out.println("-> 0 ile 20 arasında bir değer giriniz!");
            } else {
                try {
                    long f = 1;
                    for (int i = 1; i <= n; i++) {
                        f = Math.multiplyExact(f, (long) i);
                    }
                    System.out.println("-> Faktöriyel: " + n + "! = " + f);
                } catch (ArithmeticException e) {
                    System.out.println("-> Uyarı: Faktöriyel sonucu 64-bit tam sayı (long) sınırını aştı!");
                }
            }
        }

        void yazdir() {
            if (!detayliCizimAktif) {
                System.out.println("\n[ÇİFT YÖNLÜ LİSTE]: " + (head == null ? "BOŞ" : "Baş: " + head.data + " | Son: " + tail.data));
                return;
            }
            System.out.print("\n[İLERİ - TÜM ELEMANLAR]: null <- ");
            if (head == null) {
                System.out.println("BOŞ");
                return;
            }
            Node t = head;
            int s = 0;
            while (t != null) {
                System.out.print("[" + t.data + ":" + t.yer + "]" + (t.next != null ? " <-> " : " -> null"));
                t = t.next;
                s++;
            }
            System.out.println(" (Toplam: " + s + ")");

            System.out.print("[GERİ  - TÜM ELEMANLAR]: TAIL -> ");
            Node g = tail;
            int gs = 0;
            while (g != null) {
                System.out.print("[" + g.data + ":" + g.yer + "]" + (g.prev != null ? " <-> " : " -> null"));
                g = g.prev;
                gs++;
            }
            System.out.println(" (Toplam: " + gs + ")");
        }

        @Override
        public void menuDongusu() {
            yazdir();
            while (true) {
                System.out.println("-------------------------------------------------------------------------");
                System.out.println("1- Başa Ekle (Sayı+Ülke)         | 9-  Hedef Toplam İkilisi Bul");
                System.out.println("2- Sona Ekle (Sayı+Ülke)         | 10- Ardışık Kod Fark Analizi");
                System.out.println("3- Değerden Sonra Ekle           | 11- Listeyi Ters Çevir");
                System.out.println("4- İndekse Ekle                  | 12- İstatistik & Karekökler");
                System.out.println("5- Baştan Sil                    | 13- Üs ve Faktöriyel Hesapla");
                System.out.println("6- Sondan Sil                    | 14- +50 Farklı Ülke-Başkent Yükle");
                System.out.println("7- Değere Göre Sil               | 15- Listeyi Temizle");
                System.out.println("8- Palindrom Kontrolü            | 0-  Ana Menüye Dön");
                System.out.println("-------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        basaEkle(sayiOku("Sayı: "), metinOku("Ülke - Başkent: "));
                        break;
                    case 2:
                        sonaEkle(sayiOku("Sayı: "), metinOku("Ülke - Başkent: "));
                        break;
                    case 3:
                        arayaEkle(sayiOku("Hangi sayıdan sonra: "), sayiOku("Eklenecek sayı: "), metinOku("Ülke - Başkent: "));
                        break;
                    case 4:
                        indekseEkle(sayiOku("İndeks (0'dan başlar): "), sayiOku("Eklenecek sayı: "), metinOku("Ülke - Başkent: "));
                        break;
                    case 5:
                        bastanSil();
                        break;
                    case 6:
                        sondanSil();
                        break;
                    case 7:
                        degerSil(sayiOku("Silinecek değer: "));
                        break;
                    case 8:
                        palindromKontrol();
                        break;
                    case 9:
                        ikiSumHedefBul(sayiOku("Hedef toplam: "));
                        break;
                    case 10:
                        ardisikKodFarkAnalizi();
                        break;
                    case 11:
                        tersCevir();
                        break;
                    case 12:
                        matematikselAnaliz();
                        break;
                    case 13:
                        usVeFaktoriyel();
                        break;
                    case 14:
                        elliOrnekYukle(false);
                        break;
                    case 15:
                        head = tail = null;
                        System.out.println("-> Liste sıfırlandı.");
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                yazdir();
            }
        }
    }

    static class TekYonluDaireselListe extends TemelVeriYapisi {
        static class Node {
            int data;
            String yer;
            Node next;

            Node(int data, String yer) {
                this.data = data;
                this.yer = yer;
            }
        }

        Node head = null;
        Node tail = null;

        @Override
        protected boolean bosMu() {
            return head == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            sonaEkle(101, "SAMED SATILMIŞ ÜLKER");
            sonaEkle(102, "VERİ YAPILARI VE ALGORİTMA DERSİ");
            elliOrnekYukle(true);
            arayaEkle(101, 105, "Blaise Pascal (Ara Kayıt)", true);
            indekseEkle(2, 106, "Grace Hopper (İndeks Kayıt)", true);
        }

        void basaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = tail = yeni;
                yeni.next = head;
            } else {
                yeni.next = head;
                head = yeni;
                tail.next = head;
            }
        }

        void sonaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = tail = yeni;
                yeni.next = head;
            } else {
                tail.next = yeni;
                tail = yeni;
                tail.next = head;
            }
        }

        void elliOrnekYukle(boolean sessiz) {
            for (int i = 0; i < TARIH_BILIM_50.length; i++) {
                sonaEkle(i + 1, TARIH_BILIM_50[i]);
            }
            if (!sessiz) {
                System.out.println("-> 50 farklı Tarih/Bilim şahsiyeti Tek Yönlü Dairesel Listeye eklendi!");
            }
        }

        void arayaEkle(int hedef, int data, String yer) {
            arayaEkle(hedef, data, yer, false);
        }

        void arayaEkle(int hedef, int data, String yer, boolean sessiz) {
            if (head == null) {
                if (!sessiz) {
                    System.out.println("-> Liste boş!");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            do {
                adim++;
                if (temp.data == hedef) {
                    if (temp == tail) {
                        sonaEkle(data, yer);
                    } else {
                        Node yeni = new Node(data, yer);
                        yeni.next = temp.next;
                        temp.next = yeni;
                    }
                    if (!sessiz) {
                        System.out.println("-> " + hedef + " değerinden sonra [" + data + " - " + yer + "] eklendi (Adım: " + adim + ").");
                    }
                    return;
                }
                temp = temp.next;
            } while (temp != head);
            if (!sessiz) {
                System.out.println("-> Hedef bulunamadı! (Adım: " + adim + ")");
            }
        }

        void indekseEkle(int indeks, int data, String yer) {
            indekseEkle(indeks, data, yer, false);
        }

        void indekseEkle(int indeks, int data, String yer, boolean sessiz) {
            int n = boyut();
            if (indeks < 0 || indeks > n) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz indeks! (0 ile " + n + " arası olmalı)");
                }
                return;
            }
            if (indeks == 0) {
                basaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> 0. indekse (başa) [" + data + " - " + yer + "] eklendi (Adım: 1).");
                }
                return;
            }
            if (indeks == n) {
                sonaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> " + indeks + ". indekse (sona) [" + data + " - " + yer + "] eklendi (Adım: " + n + ").");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            for (int i = 0; i < indeks - 1; i++) {
                temp = temp.next;
                adim++;
            }
            Node yeni = new Node(data, yer);
            yeni.next = temp.next;
            temp.next = yeni;
            if (!sessiz) {
                System.out.println("-> " + indeks + ". indekse [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
            }
        }

        void bastanSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            System.out.println("-> Baştan silindi: [" + head.data + " - " + head.yer + "] (Adım: 1)");
            if (head == tail) {
                head = tail = null;
                return;
            }
            head = head.next;
            tail.next = head;
        }

        void sondanSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (head == tail) {
                System.out.println("-> Sondan silindi: [" + tail.data + " - " + tail.yer + "] (Adım: 1)");
                head = tail = null;
                return;
            }
            Node temp = head;
            int adim = 1;
            while (temp.next != tail) {
                temp = temp.next;
                adim++;
            }
            System.out.println("-> Sondan silindi: [" + tail.data + " - " + tail.yer + "] (Adım: " + adim + ")");
            temp.next = head;
            tail = temp;
        }

        void degerSil(int silinecek) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (head.data == silinecek) {
                bastanSil();
                return;
            }
            Node temp = head;
            int adim = 1;
            while (temp.next != head && temp.next.data != silinecek) {
                temp = temp.next;
                adim++;
            }
            if (temp.next != head && temp.next.data == silinecek) {
                Node silinen = temp.next;
                if (silinen == tail) {
                    tail = temp;
                }
                System.out.println("-> [" + silinecek + " - " + silinen.yer + "] silindi (Adım: " + adim + ").");
                temp.next = silinen.next;
            } else {
                System.out.println("-> Değer bulunamadı! (Adım: " + adim + ")");
            }
        }

        void turAt(int turSayisi) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (turSayisi < 1) {
                System.out.println("-> En az 1 tur giriniz!");
                return;
            }
            if (turSayisi > 100) {
                System.out.println("-> Çıktı çok uzamasın diye en fazla 100 tur girilebilir!");
                return;
            }
            System.out.print("-> " + turSayisi + " Tur Dairesel Gezinti: ");
            Node temp = head;
            int toplamAdim = boyut() * turSayisi;
            for (int i = 0; i < toplamAdim; i++) {
                System.out.print(temp.yer + "(" + temp.data + ") -> ");
                temp = temp.next;
            }
            System.out.println("(HEAD: " + head.yer + " | Toplam Adım: " + toplamAdim + ")");
        }

        void josephusSimulasyonu(int adim) {
            josephusHesapla(adim, false);
        }

        Node josephusHesapla(int adim, boolean sessiz) {
            if (head == null || adim < 1) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz durum!");
                }
                return null;
            }
            Node kopyaHead = null;
            Node kopyaTail = null;
            int kalan = 0;
            Node t = head;
            do {
                Node n = new Node(t.data, t.yer);
                if (kopyaHead == null) {
                    kopyaHead = kopyaTail = n;
                    n.next = kopyaHead;
                } else {
                    kopyaTail.next = n;
                    kopyaTail = n;
                    kopyaTail.next = kopyaHead;
                }
                kalan++;
                t = t.next;
            } while (t != head);

            if (!sessiz) {
                System.out.println("\n--- JOSEPHUS ELEME SİMÜLASYONU (Her " + adim + ". adımda eleme, k = " + adim + ") ---");
            }
            Node prev = kopyaTail;
            Node curr = kopyaHead;
            int toplamAdim = 0;
            while (curr.next != curr) {
                int efektifAdim = ((adim - 1) % kalan) + 1;
                for (int i = 1; i < efektifAdim; i++) {
                    prev = curr;
                    curr = curr.next;
                    toplamAdim++;
                }
                toplamAdim++;
                if (!sessiz) {
                    System.out.println("Elenen: [" + curr.data + " - " + curr.yer + "]");
                }
                prev.next = curr.next;
                curr = prev.next;
                kalan--;
            }
            if (!sessiz) {
                System.out.println("-> SON KALAN: [" + curr.data + " - " + curr.yer + "] (Toplam Simülasyon Adımı: " + toplamAdim + ")");
            }
            return curr;
        }

        int boyut() {
            if (head == null) {
                return 0;
            }
            int c = 0;
            Node temp = head;
            do {
                c++;
                temp = temp.next;
            } while (temp != head);
            return c;
        }

        void butunlukKontrol() {
            if (head == null) {
                System.out.println("-> Liste boş: kontrol edilecek düğüm yok.");
                return;
            }
            if (tail == null) {
                System.out.println("-> HATALI: head dolu ama tail null!");
                return;
            }
            final int LIMIT = 1_000_000;
            int sayac = 0;
            boolean tailGoruldu = false;
            boolean nullBaglanti = false;
            Node temp = head;
            do {
                sayac++;
                if (temp == tail) {
                    tailGoruldu = true;
                }
                if (temp.next == null) {
                    nullBaglanti = true;
                    break;
                }
                temp = temp.next;
            } while (temp != head && sayac < LIMIT);
            boolean headaDondu = !nullBaglanti && temp == head;
            boolean tailSonda = tail.next == head;
            System.out.println("-> Gezilen düğüm sayısı        : " + sayac);
            System.out.println("-> Null bağlantı yok mu?       : " + !nullBaglanti);
            System.out.println("-> Tur sonunda head'e dönüldü mü: " + headaDondu);
            System.out.println("-> Tail listede ve tail.next == head mi?: " + (tailGoruldu && tailSonda));
            boolean ok = !nullBaglanti && headaDondu && tailGoruldu && tailSonda;
            System.out.println("-> Dairesel Bütünlük: " + (ok ? "GEÇERLİ" : "HATALI"));
        }

        void ikiyeBolGoster() {
            if (head == null || head.next == head) {
                System.out.println("-> Bölmek için en az 2 eleman gerekli!");
                return;
            }
            Node yavas = head;
            Node hizli = head;
            int adim = 0;
            while (hizli.next != head && hizli.next.next != head) {
                hizli = hizli.next.next;
                yavas = yavas.next;
                adim++;
            }
            System.out.println("-> Orta nokta " + adim + " adımda bulundu.");
            System.out.print("1. Yarı: ");
            Node t1 = head;
            do {
                System.out.print("[" + t1.data + ":" + t1.yer + "] -> ");
                t1 = t1.next;
            } while (t1 != yavas.next);
            System.out.println("(Ortaya)");

            System.out.print("2. Yarı: ");
            Node t2 = yavas.next;
            do {
                System.out.print("[" + t2.data + ":" + t2.yer + "] -> ");
                t2 = t2.next;
            } while (t2 != head);
            System.out.println("(Başa)");
        }

        void yazdir() {
            if (!detayliCizimAktif) {
                System.out.println("\n[TEK YÖNLÜ DAİRESEL]: " + (head == null ? "BOŞ" : "HEAD: " + head.yer + " | Boyut: " + boyut()));
                return;
            }
            System.out.print("\n[TEK YÖNLÜ DAİRESEL - TÜM ELEMANLAR]: ");
            if (head == null) {
                System.out.println("BOŞ");
                return;
            }
            Node temp = head;
            int s = 0;
            do {
                System.out.print("[" + temp.data + ":" + temp.yer + "] -> ");
                temp = temp.next;
                s++;
            } while (temp != head);
            System.out.println("(HEAD: " + head.yer + " | Toplam: " + s + ")");
        }

        @Override
        public void menuDongusu() {
            yazdir();
            while (true) {
                System.out.println("-------------------------------------------------------------------------");
                System.out.println("1- Başa Ekle (Sayı+Kişi)         | 7-  Değere Göre Sil");
                System.out.println("2- Sona Ekle (Sayı+Kişi)         | 8-  Dairesel Tur At (N Tur)");
                System.out.println("3- Değerden Sonra Ekle           | 9-  Josephus Eleme Simülasyonu");
                System.out.println("4- İndekse Ekle                  | 10- Listeyi İki Yarıya Böl Göster");
                System.out.println("5- Baştan Sil                    | 11- Düğüm Sayısı & Bağlantı Kontrolü");
                System.out.println("6- Sondan Sil                    | 12- +50 Farklı Bilim/Tarih Kişisi");
                System.out.println("0- Ana Menüye Dön");
                System.out.println("-------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        basaEkle(sayiOku("Sayı: "), metinOku("Kişi adı: "));
                        break;
                    case 2:
                        sonaEkle(sayiOku("Sayı: "), metinOku("Kişi adı: "));
                        break;
                    case 3:
                        arayaEkle(sayiOku("Hangi sayıdan sonra: "), sayiOku("Eklenecek sayı: "), metinOku("Kişi adı: "));
                        break;
                    case 4:
                        indekseEkle(sayiOku("İndeks (0'dan başlar): "), sayiOku("Eklenecek sayı: "), metinOku("Kişi adı: "));
                        break;
                    case 5:
                        bastanSil();
                        break;
                    case 6:
                        sondanSil();
                        break;
                    case 7:
                        degerSil(sayiOku("Silinecek sayı: "));
                        break;
                    case 8:
                        turAt(sayiOku("Kaç tur dönülsün: "));
                        break;
                    case 9:
                        josephusSimulasyonu(sayiOku("Kaçıncı kişi elensin (k): "));
                        break;
                    case 10:
                        ikiyeBolGoster();
                        break;
                    case 11:
                        System.out.println("-> Boyut: " + boyut());
                        butunlukKontrol();
                        break;
                    case 12:
                        elliOrnekYukle(false);
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                yazdir();
            }
        }
    }

    static class CiftYonluDaireselListe extends TemelVeriYapisi {
        static class Node {
            int data;
            String yer;
            Node next;
            Node prev;

            Node(int data, String yer) {
                this.data = data;
                this.yer = yer;
            }
        }

        Node head = null;

        @Override
        protected boolean bosMu() {
            return head == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            sonaEkle(101, "SAMED SATILMIŞ ÜLKER");
            sonaEkle(102, "VERİ YAPILARI VE ALGORİTMA DERSİ");
            elliOrnekYukle(true);
            arayaEkle(101, 105, "Ihlara Vadisi (Ara Kayıt)", true);
            indekseEkle(2, 106, "Tuz Gölü (İndeks Kayıt)", true);
        }

        void basaEkle(int data, String yer) {
            Node yeni = new Node(data, yer);
            if (head == null) {
                head = yeni;
                yeni.next = yeni.prev = head;
                return;
            }
            Node tail = head.prev;
            yeni.next = head;
            yeni.prev = tail;
            head.prev = yeni;
            tail.next = yeni;
            head = yeni;
        }

        void sonaEkle(int data, String yer) {
            if (head == null) {
                basaEkle(data, yer);
                return;
            }
            Node tail = head.prev;
            Node yeni = new Node(data, yer);
            yeni.next = head;
            yeni.prev = tail;
            tail.next = yeni;
            head.prev = yeni;
        }

        void elliOrnekYukle(boolean sessiz) {
            for (int i = 0; i < TURISTIK_YERLER_50.length; i++) {
                sonaEkle(i + 1, TURISTIK_YERLER_50[i]);
            }
            if (!sessiz) {
                System.out.println("-> 50 farklı Turistik Yer kaydı Çift Yönlü Dairesel Listeye eklendi!");
            }
        }

        void arayaEkle(int hedef, int data, String yer) {
            arayaEkle(hedef, data, yer, false);
        }

        void arayaEkle(int hedef, int data, String yer, boolean sessiz) {
            if (head == null) {
                if (!sessiz) {
                    System.out.println("-> Liste boş!");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            do {
                adim++;
                if (temp.data == hedef) {
                    if (temp == head.prev) {
                        sonaEkle(data, yer);
                        if (!sessiz) {
                            System.out.println("-> " + hedef + " değerinden sonra (sona) [" + data + " - " + yer + "] eklendi (Adım: " + adim + ").");
                        }
                        return;
                    }
                    Node yeni = new Node(data, yer);
                    yeni.next = temp.next;
                    yeni.prev = temp;
                    temp.next.prev = yeni;
                    temp.next = yeni;
                    if (!sessiz) {
                        System.out.println("-> " + hedef + " değerinden sonra [" + data + " - " + yer + "] eklendi (Adım: " + adim + ").");
                    }
                    return;
                }
                temp = temp.next;
            } while (temp != head);
            if (!sessiz) {
                System.out.println("-> Hedef bulunamadı! (Adım: " + adim + ")");
            }
        }

        void indekseEkle(int indeks, int data, String yer) {
            indekseEkle(indeks, data, yer, false);
        }

        void indekseEkle(int indeks, int data, String yer, boolean sessiz) {
            int n = boyut();
            if (indeks < 0 || indeks > n) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz indeks! (0 ile " + n + " arası olmalı)");
                }
                return;
            }
            if (indeks == 0) {
                basaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> 0. indekse (başa) [" + data + " - " + yer + "] eklendi (Adım: 1).");
                }
                return;
            }
            if (indeks == n) {
                sonaEkle(data, yer);
                if (!sessiz) {
                    System.out.println("-> " + indeks + ". indekse (sona) [" + data + " - " + yer + "] eklendi (Adım: " + n + ").");
                }
                return;
            }
            Node temp = head;
            int adim = 0;
            for (int i = 0; i < indeks - 1; i++) {
                temp = temp.next;
                adim++;
            }
            Node yeni = new Node(data, yer);
            yeni.next = temp.next;
            yeni.prev = temp;
            temp.next.prev = yeni;
            temp.next = yeni;
            if (!sessiz) {
                System.out.println("-> " + indeks + ". indekse [" + data + " - " + yer + "] eklendi (Adım: " + (adim + 1) + ").");
            }
        }

        void bastanSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            System.out.println("-> Baştan silindi: [" + head.data + " - " + head.yer + "] (Adım: 1)");
            if (head.next == head) {
                head = null;
                return;
            }
            Node tail = head.prev;
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }

        void sondanSil() {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (head.next == head) {
                bastanSil();
                return;
            }
            Node tail = head.prev;
            System.out.println("-> Sondan silindi: [" + tail.data + " - " + tail.yer + "] (Adım: 1)");
            Node yeniTail = tail.prev;
            yeniTail.next = head;
            head.prev = yeniTail;
        }

        void degerSil(int silinecek) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            if (head.next == head) {
                if (head.data == silinecek) {
                    bastanSil();
                } else {
                    System.out.println("-> Değer bulunamadı! (Adım: 1)");
                }
                return;
            }
            if (head.data == silinecek) {
                bastanSil();
                return;
            }
            if (head.prev.data == silinecek) {
                sondanSil();
                return;
            }
            Node temp = head.next;
            int adim = 2;
            while (temp != head) {
                if (temp.data == silinecek) {
                    System.out.println("-> [" + silinecek + " - " + temp.yer + "] silindi (Adım: " + adim + ").");
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                    return;
                }
                temp = temp.next;
                adim++;
            }
            System.out.println("-> Değer bulunamadı! (Adım: " + adim + ")");
        }

        int boyut() {
            if (head == null) {
                return 0;
            }
            int sayac = 0;
            Node temp = head;
            do {
                sayac++;
                temp = temp.next;
            } while (temp != head);
            return sayac;
        }

        void solaKaydir(int k) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            int n = boyut();
            if (n <= 1) {
                System.out.println("-> Listede tek eleman var, döndürme değişim yaratmadı.");
                return;
            }
            int adim = Math.floorMod(k, n);
            for (int i = 0; i < adim; i++) {
                head = head.next;
            }
            System.out.println("-> Liste " + k + " birim SOLA döndürüldü (Efektif adım: " + adim + ", Yeni Head: " + head.yer + " [" + head.data + "])");
        }

        void sagaKaydir(int k) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            int n = boyut();
            if (n <= 1) {
                System.out.println("-> Listede tek eleman var, döndürme değişim yaratmadı.");
                return;
            }
            int adim = Math.floorMod(k, n);
            for (int i = 0; i < adim; i++) {
                head = head.prev;
            }
            System.out.println("-> Liste " + k + " birim SAĞA döndürüldü (Efektif adım: " + adim + ", Yeni Head: " + head.yer + " [" + head.data + "])");
        }

        void butunlukKontrol() {
            if (head == null) {
                System.out.println("-> Liste boş: kontrol edilecek düğüm yok.");
                return;
            }
            final int LIMIT = 1_000_000;
            int ileriSayac = 0;
            boolean hatasiz = true;
            Node temp = head;
            do {
                ileriSayac++;
                if (temp.next == null || temp.prev == null) {
                    System.out.println("-> HATA: " + temp.yer + " düğümünde null bağlantı var!");
                    hatasiz = false;
                    break;
                }
                if (temp.next.prev != temp || temp.prev.next != temp) {
                    hatasiz = false;
                }
                temp = temp.next;
            } while (temp != head && ileriSayac < LIMIT);
            boolean ileriTamam = hatasiz && temp == head;

            int geriSayac = 0;
            boolean geriTamam = false;
            if (hatasiz) {
                Node g = head;
                do {
                    geriSayac++;
                    g = g.prev;
                } while (g != head && geriSayac < LIMIT);
                geriTamam = g == head;
            }
            System.out.println("-> İleri yönde gezilen düğüm : " + ileriSayac + " (head'e dönüldü mü: " + ileriTamam + ")");
            System.out.println("-> Geri yönde gezilen düğüm  : " + geriSayac + " (head'e dönüldü mü: " + geriTamam + ")");
            boolean ok = ileriTamam && geriTamam && ileriSayac == geriSayac;
            System.out.println("-> Çift Yönlü Halka Bütünlüğü: " + (ok ? "GEÇERLİ" : "HATALI"));
        }

        void komsuAnalizi(int deger) {
            if (head == null) {
                System.out.println("-> Liste boş!");
                return;
            }
            Node temp = head;
            int adim = 0;
            do {
                adim++;
                if (temp.data == deger) {
                    System.out.println("-> Durak: [" + temp.data + " - " + temp.yer + "] | Sol Komşusu (prev): [" + temp.prev.data + " - " + temp.prev.yer + "] | Sağ Komşusu (next): [" + temp.next.data + " - " + temp.next.yer + "] (Adım: " + adim + ")");
                    return;
                }
                temp = temp.next;
            } while (temp != head);
            System.out.println("-> Durak bulunamadı! (Adım: " + adim + ")");
        }

        void yazdir() {
            if (!detayliCizimAktif) {
                System.out.println("\n[ÇİFT YÖNLÜ DAİRESEL]: " + (head == null ? "BOŞ" : "HEAD: " + head.yer + " | Boyut: " + boyut()));
                return;
            }
            if (head == null) {
                System.out.println("\n[ÇİFT YÖNLÜ DAİRESEL]: BOŞ");
                return;
            }
            System.out.print("\n[SAAT YÖNÜ - TÜM ELEMANLAR]: ");
            Node t = head;
            int s = 0;
            do {
                System.out.print("[" + t.data + ":" + t.yer + "] <-> ");
                t = t.next;
                s++;
            } while (t != head);
            System.out.println("(HEAD: " + head.yer + " | Toplam: " + s + ")");

            System.out.print("[TERS YÖN  - TÜM ELEMANLAR]: ");
            Node startBack = head.prev;
            Node g = startBack;
            int gs = 0;
            do {
                System.out.print("[" + g.data + ":" + g.yer + "] <-> ");
                g = g.prev;
                gs++;
            } while (g != startBack);
            System.out.println("(TAIL: " + startBack.yer + " | Toplam: " + gs + ")");
        }

        @Override
        public void menuDongusu() {
            yazdir();
            while (true) {
                System.out.println("-------------------------------------------------------------------------");
                System.out.println("1- Başa Ekle (Sayı+Lokasyon)     | 7-  Değere Göre Sil");
                System.out.println("2- Sona Ekle (Sayı+Lokasyon)     | 8-  Listeyi Sola Döndür (Rotate Left)");
                System.out.println("3- Değerden Sonra Ekle           | 9-  Listeyi Sağa Döndür (Rotate Right)");
                System.out.println("4- İndekse Ekle                  | 10- Durağın Sağ/Sol Komşularını Gör");
                System.out.println("5- Baştan Sil                    | 11- Dairesel Bütünlük Doğrulaması");
                System.out.println("6- Sondan Sil                    | 12- +50 Farklı Turistik Lokasyon");
                System.out.println("0- Ana Menüye Dön");
                System.out.println("-------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        basaEkle(sayiOku("Sayı: "), metinOku("Turistik lokasyon: "));
                        break;
                    case 2:
                        sonaEkle(sayiOku("Sayı: "), metinOku("Turistik lokasyon: "));
                        break;
                    case 3:
                        arayaEkle(sayiOku("Hangi sayıdan sonra: "), sayiOku("Eklenecek sayı: "), metinOku("Turistik lokasyon: "));
                        break;
                    case 4:
                        indekseEkle(sayiOku("İndeks (0'dan başlar): "), sayiOku("Eklenecek sayı: "), metinOku("Turistik lokasyon: "));
                        break;
                    case 5:
                        bastanSil();
                        break;
                    case 6:
                        sondanSil();
                        break;
                    case 7:
                        degerSil(sayiOku("Silinecek değer: "));
                        break;
                    case 8:
                        solaKaydir(sayiOku("Kaç adım sola: "));
                        break;
                    case 9:
                        sagaKaydir(sayiOku("Kaç adım sağa: "));
                        break;
                    case 10:
                        komsuAnalizi(sayiOku("Komşularına bakılacak sayı: "));
                        break;
                    case 11:
                        butunlukKontrol();
                        break;
                    case 12:
                        elliOrnekYukle(false);
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                yazdir();
            }
        }
    }

    static class IkiliAramaAgaci extends TemelVeriYapisi {
        static class Node {
            int deger;
            String yer;
            Node sol;
            Node sag;

            Node(int deger, String yer) {
                this.deger = deger;
                this.yer = yer;
            }
        }

        Node kok = null;
        boolean eklendiMi;
        boolean aynaliMi = false;
        int yuklemeTur = 0;
        int sonAdimSayaci = 0;

        @Override
        protected boolean bosMu() {
            return kok == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            elliOrnekYukle(true);
        }

        void ekle(int deger, String yer) {
            if (aynaliMi) {
                System.out.println("-> Uyarı: Ağaç aynalanmış durumda; ekleme için önce 14. seçenek ile aynayı kapatın.");
                return;
            }
            eklendiMi = true;
            sonAdimSayaci = 0;
            kok = ekleRec(kok, deger, yer);
            if (eklendiMi) {
                System.out.println("-> [" + deger + " - " + yer + "] ağaca eklendi. (Adım: " + sonAdimSayaci + ")");
            } else {
                System.out.println("   (Karşılaştırma adımı: " + sonAdimSayaci + ")");
            }
        }

        private Node ekleRec(Node d, int deger, String yer) {
            sonAdimSayaci++;
            if (d == null) {
                return new Node(deger, yer);
            }
            if (deger < d.deger) {
                d.sol = ekleRec(d.sol, deger, yer);
            } else if (deger > d.deger) {
                d.sag = ekleRec(d.sag, deger, yer);
            } else {
                System.out.println("-> Uyarı: " + deger + " kodu ağaçta zaten var!");
                eklendiMi = false;
            }
            return d;
        }

        private Node ekleRecSessiz(Node d, int deger, String yer) {
            if (d == null) {
                return new Node(deger, yer);
            }
            if (deger < d.deger) {
                d.sol = ekleRecSessiz(d.sol, deger, yer);
            } else if (deger > d.deger) {
                d.sag = ekleRecSessiz(d.sag, deger, yer);
            }
            return d;
        }

        void elliOrnekYukle(boolean sessiz) {
            if (aynaliMi) {
                aynala(kok);
                aynaliMi = false;
            }
            int tabanOfset = yuklemeTur * 100000;
            if (yuklemeTur == 0) {
                kok = ekleRecSessiz(kok, 5000, "SAMED SATILMIŞ ÜLKER");
                kok = ekleRecSessiz(kok, 2500, "VERİ YAPILARI VE ALGORİTMA DERSİ");
            }
            dengeliSiradaYukle(tabanOfset, 0, YAZILIM_TERIMLERI_50.length - 1);
            yuklemeTur++;
            if (!sessiz) {
                System.out.println("-> 50 farklı Yazılım/Algoritma terimi (" + yuklemeTur + ". paket) Ağaca yüklendi!");
            }
        }

        private void dengeliSiradaYukle(int tabanOfset, int alt, int ust) {
            if (alt > ust) {
                return;
            }
            int orta = (alt + ust) / 2;
            kok = ekleRecSessiz(kok, tabanOfset + 100 + (orta * 97), YAZILIM_TERIMLERI_50[orta]);
            dengeliSiradaYukle(tabanOfset, alt, orta - 1);
            dengeliSiradaYukle(tabanOfset, orta + 1, ust);
        }

        boolean ara(int deger) {
            Node g = kok;
            sonAdimSayaci = 0;
            while (g != null) {
                sonAdimSayaci++;
                if (deger == g.deger) {
                    return true;
                }
                if (!aynaliMi) {
                    g = (deger < g.deger) ? g.sol : g.sag;
                } else {
                    g = (deger > g.deger) ? g.sol : g.sag;
                }
            }
            return false;
        }

        String yerBul(int deger) {
            Node g = kok;
            while (g != null) {
                if (deger == g.deger) {
                    return g.yer;
                }
                if (!aynaliMi) {
                    g = (deger < g.deger) ? g.sol : g.sag;
                } else {
                    g = (deger > g.deger) ? g.sol : g.sag;
                }
            }
            return "";
        }

        void yerIleAra(Node d, String arananYer, boolean[] bulundu, int[] sayac) {
            if (d == null) {
                return;
            }
            sayac[0]++;
            if (kucukHarfTr(d.yer).contains(kucukHarfTr(arananYer))) {
                System.out.println("   Eşleşme -> Kod: " + d.deger + " | Terim: " + d.yer);
                bulundu[0] = true;
            }
            yerIleAra(d.sol, arananYer, bulundu, sayac);
            yerIleAra(d.sag, arananYer, bulundu, sayac);
        }

        void sil(int deger) {
            if (aynaliMi) {
                System.out.println("-> Uyarı: Ağaç aynalanmış durumda; silme için önce 14. seçenek ile aynayı kapatın.");
                return;
            }
            if (!ara(deger)) {
                System.out.println("-> " + deger + " ağaçta bulunamadı! (Adım: " + sonAdimSayaci + ")");
                return;
            }
            int aramaAdimi = sonAdimSayaci;
            sonAdimSayaci = 0;
            kok = silRec(kok, deger);
            System.out.println("-> " + deger + " silindi. (Arama: " + aramaAdimi + " adım, Silme: " + sonAdimSayaci + " adım)");
        }

        private Node silRec(Node d, int deger) {
            if (d == null) {
                return null;
            }
            sonAdimSayaci++;
            if (deger < d.deger) {
                d.sol = silRec(d.sol, deger);
            } else if (deger > d.deger) {
                d.sag = silRec(d.sag, deger);
            } else {
                if (d.sol == null) {
                    return d.sag;
                }
                if (d.sag == null) {
                    return d.sol;
                }
                Node minNode = d.sag;
                while (minNode.sol != null) {
                    minNode = minNode.sol;
                    sonAdimSayaci++;
                }
                d.deger = minNode.deger;
                d.yer = minNode.yer;
                d.sag = silRec(d.sag, d.deger);
            }
            return d;
        }

        void preorder(Node d) {
            if (d != null) {
                System.out.print(d.deger + "(" + d.yer + ") ");
                preorder(d.sol);
                preorder(d.sag);
            }
        }

        void inorder(Node d) {
            if (d != null) {
                inorder(d.sol);
                System.out.print(d.deger + "(" + d.yer + ") ");
                inorder(d.sag);
            }
        }

        void postorder(Node d) {
            if (d != null) {
                postorder(d.sol);
                postorder(d.sag);
                System.out.print(d.deger + "(" + d.yer + ") ");
            }
        }

        void levelOrder() {
            if (kok == null) {
                System.out.println("-> Ağaç boş!");
                return;
            }
            System.out.print("Level-order (BFS) : ");
            Queue<Node> q = new LinkedList<>();
            q.add(kok);
            int adim = 0;
            while (!q.isEmpty()) {
                Node d = q.poll();
                adim++;
                System.out.print(d.deger + "(" + d.yer + ") ");
                if (d.sol != null) {
                    q.add(d.sol);
                }
                if (d.sag != null) {
                    q.add(d.sag);
                }
            }
            System.out.println(" (Ziyaret: " + adim + ")");
        }

        int yukseklik(Node d) {
            return d == null ? -1 : 1 + Math.max(yukseklik(d.sol), yukseklik(d.sag));
        }

        int dugumSayisi(Node d) {
            return d == null ? 0 : 1 + dugumSayisi(d.sol) + dugumSayisi(d.sag);
        }

        int yaprakSayisi(Node d) {
            if (d == null) {
                return 0;
            }
            if (d.sol == null && d.sag == null) {
                return 1;
            }
            return yaprakSayisi(d.sol) + yaprakSayisi(d.sag);
        }

        long dugumToplami(Node d) {
            return d == null ? 0L : (long) d.deger + dugumToplami(d.sol) + dugumToplami(d.sag);
        }

        boolean dengeliMi(Node d) {
            if (d == null) {
                return true;
            }
            int fark = Math.abs(yukseklik(d.sol) - yukseklik(d.sag));
            return fark <= 1 && dengeliMi(d.sol) && dengeliMi(d.sag);
        }

        void seviyeDugumleriYazdir(Node d, int hedefSeviye, int mevcutSeviye) {
            if (d == null) {
                return;
            }
            if (hedefSeviye == mevcutSeviye) {
                System.out.print(d.deger + "(" + d.yer + ") ");
            } else {
                seviyeDugumleriYazdir(d.sol, hedefSeviye, mevcutSeviye + 1);
                seviyeDugumleriYazdir(d.sag, hedefSeviye, mevcutSeviye + 1);
            }
        }

        void enKucukAtaBul(int n1, int n2) {
            if (!ara(n1) || !ara(n2)) {
                System.out.println("-> Düğümlerden en az biri ağaçta yok!");
                return;
            }
            Node temp = kok;
            int adim = 0;
            while (temp != null) {
                adim++;
                if (!aynaliMi) {
                    if (n1 < temp.deger && n2 < temp.deger) {
                        temp = temp.sol;
                    } else if (n1 > temp.deger && n2 > temp.deger) {
                        temp = temp.sag;
                    } else {
                        System.out.println("-> " + n1 + " ve " + n2 + " düğümlerinin En Yakın Ortak Atası (LCA): " + temp.deger + " (" + temp.yer + ") (Adım: " + adim + ")");
                        return;
                    }
                } else {
                    if (n1 > temp.deger && n2 > temp.deger) {
                        temp = temp.sol;
                    } else if (n1 < temp.deger && n2 < temp.deger) {
                        temp = temp.sag;
                    } else {
                        System.out.println("-> " + n1 + " ve " + n2 + " düğümlerinin En Yakın Ortak Atası (LCA - Aynalı): " + temp.deger + " (" + temp.yer + ") (Adım: " + adim + ")");
                        return;
                    }
                }
            }
        }

        void aynala(Node d) {
            if (d == null) {
                return;
            }
            Node gecici = d.sol;
            d.sol = d.sag;
            d.sag = gecici;
            aynala(d.sol);
            aynala(d.sag);
        }

        private Node enKucukDugum() {
            if (kok == null) {
                return null;
            }
            Node curr = kok;
            if (!aynaliMi) {
                while (curr.sol != null) {
                    curr = curr.sol;
                }
            } else {
                while (curr.sag != null) {
                    curr = curr.sag;
                }
            }
            return curr;
        }

        private Node enBuyukDugum() {
            if (kok == null) {
                return null;
            }
            Node curr = kok;
            if (!aynaliMi) {
                while (curr.sag != null) {
                    curr = curr.sag;
                }
            } else {
                while (curr.sol != null) {
                    curr = curr.sol;
                }
            }
            return curr;
        }

        private String etiketYon(String fizikselYon) {
            if (!aynaliMi) {
                return fizikselYon;
            }
            return fizikselYon.equals("SOL") ? "SOL [Aynalı-BüyükDal]" : "SAĞ [Aynalı-KüçükDal]";
        }

        void agaciTamCiz() {
            if (kok == null) {
                System.out.println("-> Ağaç boş!");
                return;
            }
            int toplam = dugumSayisi(kok);
            System.out.println("\n--- İKİLİ ARAMA AĞACI TAM ŞEMATİK GÖRÜNÜMÜ (TÜM " + toplam + " DÜĞÜM | Ayna: " + (aynaliMi ? "AÇIK" : "KAPALI") + ") ---");
            System.out.println("[KÖK] " + kok.deger + " (" + kok.yer + ")");
            if (kok.sol != null) {
                altAgacTamCiz(kok.sol, "", kok.sag == null, "SOL");
            }
            if (kok.sag != null) {
                altAgacTamCiz(kok.sag, "", true, "SAĞ");
            }
            System.out.println("---------------------------------------------------------------------");
        }

        private void altAgacTamCiz(Node d, String onEk, boolean sonMu, String yon) {
            if (d == null) {
                return;
            }
            System.out.println(onEk + (sonMu ? "└── " : "├── ") + "[" + etiketYon(yon) + "] " + d.deger + " (" + d.yer + ")");
            String yeniOnEk = onEk + (sonMu ? "    " : "│   ");
            if (d.sol != null) {
                altAgacTamCiz(d.sol, yeniOnEk, d.sag == null, "SOL");
            }
            if (d.sag != null) {
                altAgacTamCiz(d.sag, yeniOnEk, true, "SAĞ");
            }
        }

        void agaciMatrisCiz() {
            if (kok == null) {
                System.out.println("-> Ağaç boş!");
                return;
            }
            final int maksCizimDerinligi = 3;
            int h = yukseklik(kok);
            int cizimH = Math.min(h, maksCizimDerinligi);
            if (h > cizimH) {
                System.out.println("-> Ağaç yüksekliği (" + h + ") bu diyagram için büyük; üst " + (cizimH + 1)
                        + " seviye çiziliyor ('*' = altında gizlenen düğümler var). Tamamı için 10. seçeneği kullanın.");
            }
            int baslangicAralik = cizimH == 0 ? 0 : 4 << (cizimH - 1);
            int toplamOfset = 4 * ((1 << cizimH) - 1);
            int kokSutun = toplamOfset + 6;
            char[][] tablo = new char[toplamOfset + 1][2 * kokSutun + 8];
            for (char[] satir : tablo) {
                Arrays.fill(satir, ' ');
            }

            yerlestir(kok, 0, kokSutun, baslangicAralik, 0, cizimH, tablo);

            System.out.println("\n--- İKİLİ ARAMA AĞACI (/ VE \\) DİYAGRAM GÖRÜNÜMÜ ---");
            for (char[] satir : tablo) {
                String s = new String(satir).stripTrailing();
                if (!s.isEmpty()) {
                    System.out.println(s);
                }
            }
        }

        private void yerlestir(Node d, int satir, int sutun, int aralik, int derinlik, int cizimH, char[][] tablo) {
            if (d == null) {
                return;
            }
            String yazi = String.valueOf(d.deger);
            if (derinlik == cizimH && (d.sol != null || d.sag != null)) {
                yazi += "*";
            }
            int baslangic = Math.max(0, sutun - yazi.length() / 2);
            for (int i = 0; i < yazi.length() && baslangic + i < tablo[0].length; i++) {
                tablo[satir][baslangic + i] = yazi.charAt(i);
            }
            if (derinlik >= cizimH) {
                return;
            }
            if (d.sol != null) {
                for (int r = 1; r < aralik; r++) {
                    tablo[satir + r][sutun - r] = '/';
                }
                yerlestir(d.sol, satir + aralik, sutun - aralik, aralik / 2, derinlik + 1, cizimH, tablo);
            }
            if (d.sag != null) {
                for (int r = 1; r < aralik; r++) {
                    tablo[satir + r][sutun + r] = '\\';
                }
                yerlestir(d.sag, satir + aralik, sutun + aralik, aralik / 2, derinlik + 1, cizimH, tablo);
            }
        }

        boolean bstDogruMu(Node d, long alt, long ust) {
            if (d == null) {
                return true;
            }
            if (d.deger <= alt || d.deger >= ust) {
                return false;
            }
            return bstDogruMu(d.sol, alt, d.deger) && bstDogruMu(d.sag, d.deger, ust);
        }

        void ozetYazdir() {
            if (kok == null) {
                System.out.println("\n[İKİLİ ARAMA AĞACI (BST)]: BOŞ");
                return;
            }
            System.out.println("\n[İKİLİ ARAMA AĞACI (BST)]: Kök=" + kok.deger + " (" + kok.yer + ")"
                    + " | Düğüm=" + dugumSayisi(kok)
                    + " | Yükseklik=" + yukseklik(kok)
                    + " | Ayna=" + (aynaliMi ? "AÇIK" : "KAPALI"));
        }

        @Override
        public void menuDongusu() {
            ozetYazdir();
            if (detayliCizimAktif) {
                agaciTamCiz();
            }
            while (true) {
                System.out.println("==================== İKİLİ ARAMA AĞACI (BST) ====================");
                System.out.println("1- Düğüm Ekle (Kod+Terim)       | 9-  Ağaç İstatistikleri (Boyut, Yaprak, Denge)");
                System.out.println("2- Kod ile Düğüm Ara             | 10- Ağacın Tamamını Şematik Çiz (Eksiksiz)");
                System.out.println("3- Yazılım Terimi ile Ara        | 11- Ağacı (/ ve \\) Diyagramı Olarak Çiz");
                System.out.println("4- Düğüm Sil                     | 12- Belirli Seviyedeki Düğümleri Yazdır");
                System.out.println("5- Preorder Gezinti              | 13- En Yakın Ortak Ata Bul (LCA)");
                System.out.println("6- Inorder Gezinti               | 14- Ağacın Aynasını Al (Mirror)");
                System.out.println("7- Postorder Gezinti             | 15- +50 Farklı Yazılım Terimi Yükle");
                System.out.println("8- Level-order (BFS)             | 16- Ağacı Sıfırla | 0- Ana Menü");
                System.out.println("=================================================================");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        ekle(sayiOku("Eklenecek sayı kodu: "), metinOku("Yazılım terimi: "));
                        break;
                    case 2:
                        int a = sayiOku("Aranacak kod: ");
                        boolean varMi = ara(a);
                        System.out.println("-> Sonuç: " + (varMi ? a + " (" + yerBul(a) + ") ağaçta VAR." : a + " ağaçta YOK.") + " (Adım: " + sonAdimSayaci + ")");
                        break;
                    case 3:
                        boolean[] bulundu = {false};
                        int[] sayac = {0};
                        yerIleAra(kok, metinOku("Aranacak terim: "), bulundu, sayac);
                        System.out.println("-> Kontrol edilen düğüm: " + sayac[0]);
                        if (!bulundu[0]) {
                            System.out.println("-> Eşleşen terim bulunamadı.");
                        }
                        break;
                    case 4:
                        sil(sayiOku("Silinecek kod: "));
                        break;
                    case 5:
                        if (kok == null) {
                            System.out.println("-> Ağaç boş!");
                            break;
                        }
                        System.out.print("Preorder  : ");
                        preorder(kok);
                        System.out.println();
                        break;
                    case 6:
                        if (kok == null) {
                            System.out.println("-> Ağaç boş!");
                            break;
                        }
                        System.out.print("Inorder   : ");
                        inorder(kok);
                        System.out.println();
                        break;
                    case 7:
                        if (kok == null) {
                            System.out.println("-> Ağaç boş!");
                            break;
                        }
                        System.out.print("Postorder : ");
                        postorder(kok);
                        System.out.println();
                        break;
                    case 8:
                        levelOrder();
                        break;
                    case 9:
                        if (kok == null) {
                            System.out.println("-> Ağaç boş!");
                            break;
                        }
                        Node min = enKucukDugum();
                        Node max = enBuyukDugum();
                        int toplamDugum = dugumSayisi(kok);
                        int yaprak = yaprakSayisi(kok);
                        System.out.println("\n--- AĞAÇ METRİKLERİ ---");
                        System.out.println("Kök Düğüm          : " + kok.deger + " (" + kok.yer + ")");
                        System.out.println("Aynalı Durum       : " + (aynaliMi ? "AÇIK" : "KAPALI"));
                        System.out.println("Yükseklik (Derinlik): " + yukseklik(kok));
                        System.out.println("Toplam Düğüm Sayısı : " + toplamDugum);
                        System.out.println("Yaprak Düğüm Sayısı : " + yaprak);
                        System.out.println("İç Düğüm Sayısı     : " + (toplamDugum - yaprak));
                        System.out.println("Düğüm Değer Toplamı : " + dugumToplami(kok));
                        System.out.println("En Küçük / En Büyük : " + min.deger + "(" + min.yer + ") / " + max.deger + "(" + max.yer + ")");
                        System.out.println("AVL Dengeli mi?     : " + (dengeliMi(kok) ? "EVET" : "HAYIR"));
                        break;
                    case 10:
                        agaciTamCiz();
                        break;
                    case 11:
                        agaciMatrisCiz();
                        break;
                    case 12:
                        int sev = sayiOku("Hangi seviye (Kök = 0): ");
                        if (kok == null) {
                            System.out.println("-> Ağaç boş!");
                        } else if (sev < 0) {
                            System.out.println("-> Seviye 0 veya pozitif olmalıdır!");
                        } else {
                            if (sev > yukseklik(kok)) {
                                System.out.println("-> Ağaç yüksekliği " + yukseklik(kok) + "; " + sev + ". seviyede düğüm yok.");
                            } else {
                                System.out.print("Seviye " + sev + " düğümleri: ");
                                seviyeDugumleriYazdir(kok, sev, 0);
                                System.out.println();
                            }
                        }
                        break;
                    case 13:
                        enKucukAtaBul(sayiOku("1. Düğüm kodu: "), sayiOku("2. Düğüm kodu: "));
                        break;
                    case 14:
                        if (kok == null) {
                            System.out.println("-> Ağaç boş, aynalanacak düğüm yok!");
                            break;
                        }
                        aynala(kok);
                        aynaliMi = !aynaliMi;
                        System.out.println("-> Ağacın sağ ve sol alt dalları aynalandı! (Aynalı durum: " + (aynaliMi ? "AÇIK" : "KAPALI") + ")");
                        break;
                    case 15:
                        elliOrnekYukle(false);
                        break;
                    case 16:
                        kok = null;
                        aynaliMi = false;
                        yuklemeTur = 0;
                        System.out.println("-> Ağaç temizlendi.");
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                ozetYazdir();
                if (detayliCizimAktif) {
                    agaciTamCiz();
                }
            }
        }
    }

    static class GelismisHashTable extends TemelVeriYapisi {
        static class Entry {
            String isim;
            int harfToplami;
            String deger;
            Entry next;

            Entry(String isim, int harfToplami, String deger) {
                this.isim = isim;
                this.harfToplami = harfToplami;
                this.deger = deger;
            }
        }

        private Entry[] tablo;
        private int kapasite;
        private int elemanSayisi;
        private int toplamCakisma;

        GelismisHashTable(int kapasite) {
            this.kapasite = kapasite;
            this.tablo = new Entry[kapasite];
            this.elemanSayisi = 0;
            this.toplamCakisma = 0;
        }

        @Override
        protected boolean bosMu() {
            return elemanSayisi == 0;
        }

        @Override
        public void varsayilanVerileriYukle() {
            ekle("Samed Satılmış Ülker", "Yazılım Mühendisliği - Aksaray", true);
            ekle("Batuhan Kayış", "YBS Ar-Ge Kulübü", true);
            elliOrnekYukle(true);
        }

        int harfDegeri(char ch) {
            if (Character.isWhitespace(ch)) {
                return 0;
            }
            String kucukStr = String.valueOf(ch).toLowerCase(TR_LOCALE);
            if (kucukStr.length() == 1) {
                char kucuk = kucukStr.charAt(0);
                String alfabe = "abcçdefgğhıijklmnoöprsştuüvyz";
                int sira = alfabe.indexOf(kucuk);
                if (sira >= 0) {
                    return sira + 1;
                }
            }
            return kucukStr.length() == 1 ? (int) kucukStr.charAt(0) : (int) ch;
        }

        int harfToplamiHesapla(String metin) {
            if (metin == null) {
                return 0;
            }
            int toplam = 0;
            for (int i = 0; i < metin.length(); i++) {
                toplam += harfDegeri(metin.charAt(i));
            }
            return toplam;
        }

        String harfDetaySatiri(String metin) {
            if (metin == null || metin.isEmpty()) {
                return "[] -> Toplam: 0";
            }
            StringBuilder sb = new StringBuilder();
            int toplam = 0;
            boolean ilk = true;
            for (int i = 0; i < metin.length(); i++) {
                char ch = metin.charAt(i);
                if (Character.isWhitespace(ch)) {
                    continue;
                }
                int deger = harfDegeri(ch);
                toplam += deger;
                if (!ilk) {
                    sb.append(" + ");
                }
                sb.append(ch).append("(").append(deger).append(")");
                ilk = false;
            }
            sb.append(" = ").append(toplam);
            return sb.toString();
        }

        void ekle(String isim, String deger, boolean sessiz) {
            String temizIsim = isim.trim();
            int toplam = harfToplamiHesapla(temizIsim);
            int indeks = Math.floorMod(toplam, kapasite);
            Entry mevcut = tablo[indeks];
            int adim = 0;

            while (mevcut != null) {
                adim++;
                if (esitTr(mevcut.isim, temizIsim)) {
                    mevcut.isim = temizIsim;
                    mevcut.harfToplami = toplam;
                    mevcut.deger = deger;
                    if (!sessiz) {
                        System.out.println("-> İsim [" + temizIsim + "] zaten mevcuttu, kaydı güncellendi. (Zincir adımı: " + adim + ")");
                        System.out.println("-> Hesap: " + harfDetaySatiri(temizIsim) + " | Mod(" + toplam + ", " + kapasite + ") = Bucket [" + indeks + "]");
                    }
                    return;
                }
                mevcut = mevcut.next;
            }

            Entry yeni = new Entry(temizIsim, toplam, deger);
            if (tablo[indeks] != null) {
                toplamCakisma++;
                if (!sessiz) {
                    System.out.println("-> BİLGİ: İndeks [" + indeks + "] üzerinde ÇAKIŞMA oluştu! Zincire bağlandı.");
                }
            }
            yeni.next = tablo[indeks];
            tablo[indeks] = yeni;
            elemanSayisi++;

            if (!sessiz) {
                System.out.println("-> Eklendi: İsim=\"" + temizIsim + "\" | " + harfDetaySatiri(temizIsim) + " | Mod(" + toplam + ", " + kapasite + ") = Bucket [" + indeks + "] | Değer=\"" + deger + "\" (Zincir kontrolü: " + adim + ")");
            }
        }

        void elliOrnekYukle(boolean sessiz) {
            int onceki = elemanSayisi;
            for (int i = 0; i < ISIMLER_50.length; i++) {
                ekle(ISIMLER_50[i], "Kayıt #" + (i + 1), true);
            }
            if (!sessiz) {
                int yeni = elemanSayisi - onceki;
                System.out.println("-> 50 İsim kaydı işlendi: " + yeni + " yeni isim eklendi, "
                        + (ISIMLER_50.length - yeni) + " mevcut isim güncellendi.");
            }
        }

        Entry bul(String isim) {
            String temizIsim = isim.trim();
            Entry temp = tablo[Math.floorMod(harfToplamiHesapla(temizIsim), kapasite)];
            while (temp != null) {
                if (esitTr(temp.isim, temizIsim)) {
                    return temp;
                }
                temp = temp.next;
            }
            return null;
        }

        void ara(String isim) {
            String temizIsim = isim.trim();
            int toplam = harfToplamiHesapla(temizIsim);
            int indeks = Math.floorMod(toplam, kapasite);
            Entry temp = tablo[indeks];
            int adim = 1;
            while (temp != null) {
                if (esitTr(temp.isim, temizIsim)) {
                    System.out.println("-> BULUNDU! İsim: \"" + temp.isim + "\" | Harf Toplamı: " + temp.harfToplami + " | Bucket: [" + indeks + "] | Zincir Adımı: " + adim + " | Değer: \"" + temp.deger + "\"");
                    return;
                }
                temp = temp.next;
                adim++;
            }
            System.out.println("-> İsim \"" + temizIsim + "\" (Harf Toplamı: " + toplam + ", Mod İndeksi: [" + indeks + "]) tabloda BULUNAMADI. (Zincir Adımı: " + (adim - 1) + ")");
        }

        void degerIleAra(String arananMetin) {
            boolean bulundu = false;
            int kontrolSayisi = 0;
            String arananKucuk = kucukHarfTr(arananMetin);
            for (int i = 0; i < kapasite; i++) {
                Entry temp = tablo[i];
                while (temp != null) {
                    kontrolSayisi++;
                    if (kucukHarfTr(temp.deger).contains(arananKucuk) || kucukHarfTr(temp.isim).contains(arananKucuk)) {
                        System.out.println("   Eşleşme -> Bucket [" + i + "] | İsim: \"" + temp.isim + "\" (Toplam: " + temp.harfToplami + ") | Değer: \"" + temp.deger + "\"");
                        bulundu = true;
                    }
                    temp = temp.next;
                }
            }
            System.out.println("   Taranan toplam kayıt: " + kontrolSayisi);
            if (!bulundu) {
                System.out.println("-> \"" + arananMetin + "\" ile eşleşen kayıt bulunamadı.");
            }
        }

        void sil(String isim) {
            String temizIsim = isim.trim();
            int toplam = harfToplamiHesapla(temizIsim);
            int indeks = Math.floorMod(toplam, kapasite);
            Entry temp = tablo[indeks];
            Entry prev = null;
            int adim = 1;

            while (temp != null) {
                if (esitTr(temp.isim, temizIsim)) {
                    if (prev == null) {
                        tablo[indeks] = temp.next;
                    } else {
                        prev.next = temp.next;
                    }
                    elemanSayisi--;
                    System.out.println("-> İsim \"" + temp.isim + "\" (Toplam: " + temp.harfToplami + ", Değer: \"" + temp.deger + "\") Bucket [" + indeks + "] üzerinden silindi. (Adım: " + adim + ")");
                    return;
                }
                prev = temp;
                temp = temp.next;
                adim++;
            }
            System.out.println("-> Silinecek isim \"" + temizIsim + "\" (Bucket [" + indeks + "]) bulunamadı! (Adım: " + (adim - 1) + ")");
        }

        void rehash(int yeniKapasite) {
            if (yeniKapasite <= 0 || yeniKapasite > 10000) {
                System.out.println("-> Geçersiz kapasite! 1 ile 10000 arasında bir değer giriniz.");
                return;
            }
            Entry[] eskiTablo = tablo;
            int eskiKapasite = kapasite;
            int tasinan = 0;

            kapasite = yeniKapasite;
            tablo = new Entry[kapasite];
            elemanSayisi = 0;
            toplamCakisma = 0;

            for (int i = 0; i < eskiKapasite; i++) {
                Entry temp = eskiTablo[i];
                while (temp != null) {
                    ekle(temp.isim, temp.deger, true);
                    tasinan++;
                    temp = temp.next;
                }
            }
            System.out.println("-> REHASH TAMAMLANDI! Taşınan Kayıt: " + tasinan + " | Yeni Tablo Boyutu: " + kapasite + " | Yeni Tablodaki Çakışma Sayısı: " + toplamCakisma);
        }

        void tabloGorsellestir() {
            if (!detayliCizimAktif) {
                System.out.println("\n[HASH TABLE]: Kapasite=" + kapasite + " | Kayıt=" + elemanSayisi + " | Çakışma=" + toplamCakisma);
                return;
            }
            System.out.println("\n================ HASH TABLE BELLEK HARİTASI - TÜM KOVALAR (Kapasite: " + kapasite + " | Kayıt: " + elemanSayisi + ") ================");
            for (int i = 0; i < kapasite; i++) {
                System.out.printf("Bucket [%3d] : ", i);
                Entry temp = tablo[i];
                if (temp == null) {
                    System.out.println("null (BOŞ)");
                } else {
                    while (temp != null) {
                        System.out.print("[İsim: \"" + temp.isim + "\" | Top:" + temp.harfToplami + " | Val: \"" + temp.deger + "\"]");
                        if (temp.next != null) {
                            System.out.print("  ==>  ");
                        }
                        temp = temp.next;
                    }
                    System.out.println(" -> null");
                }
            }
            System.out.println("=========================================================================================================================");
        }

        void performansRaporu() {
            int doluKova = 0;
            int enUzunZincir = 0;
            int enUzunIndeks = -1;

            for (int i = 0; i < kapasite; i++) {
                int uzunluk = 0;
                Entry temp = tablo[i];
                if (temp != null) {
                    doluKova++;
                }
                while (temp != null) {
                    uzunluk++;
                    temp = temp.next;
                }
                if (uzunluk > enUzunZincir) {
                    enUzunZincir = uzunluk;
                    enUzunIndeks = i;
                }
            }

            double loadFactor = (double) elemanSayisi / kapasite;
            double dolulukYuzdesi = ((double) doluKova / kapasite) * 100.0;

            System.out.println("\n--- HASH TABLE PERFORMANS & ANALİZ RAPORU ---");
            System.out.println("Tablo Kapasitesi (Bucket)       : " + kapasite);
            System.out.println("Toplam Kayıt Sayısı             : " + elemanSayisi);
            System.out.println("Dolu Kova / Boş Kova            : " + doluKova + " / " + (kapasite - doluKova));
            System.out.printf("Kova Doluluk Oranı              : %%%.2f\n", dolulukYuzdesi);
            System.out.printf("Yük Faktörü (Load Factor)       : %.2f (İdeal <= 0.75)\n", loadFactor);
            if (loadFactor > 0.75) {
                System.out.println("-> UYARI: Yük faktörü 0.75'i aştı, zincirler uzuyor. 6. seçenekle Rehash önerilir (örn: " + sonrakiAsal(kapasite * 2) + ").");
            }
            System.out.println("Toplam Çakışma (Collision)      : " + toplamCakisma);
            System.out.println("En Uzun Zincir Uzunluğu         : " + enUzunZincir + (enUzunIndeks != -1 ? " (Bucket [" + enUzunIndeks + "])" : ""));
            System.out.println("---------------------------------------------");
        }

        @Override
        public void menuDongusu() {
            tabloGorsellestir();
            while (true) {
                System.out.println("1- İsim Ekle / Güncelle (Harf+Mod) | 6-  Tabloyu Yeniden Boyutlandır (Rehash)");
                System.out.println("2- İsim ile Ara                     | 7-  İsim Harf Toplamı & Mod Hesapla");
                System.out.println("3- İsim veya Değer İçinde Ara       | 8-  Performans & Çakışma Analiz Raporu");
                System.out.println("4- İsim ile Kayıt Sil               | 9-  +50 Farklı İsim Kaydı Yükle");
                System.out.println("5- Tüm Tabloyu Temizle              | 0-  Ana Menüye Dön");
                System.out.println("----------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        String isim = metinOku("İsim / Metin ifadesi: ");
                        String deger = metinOku("Açıklama / Değer: ");
                        ekle(isim, deger, false);
                        break;
                    case 2:
                        ara(metinOku("Aranacak isim: "));
                        break;
                    case 3:
                        degerIleAra(metinOku("Aranacak metin parçası: "));
                        break;
                    case 4:
                        sil(metinOku("Silinecek isim: "));
                        break;
                    case 5:
                        tablo = new Entry[kapasite];
                        elemanSayisi = 0;
                        toplamCakisma = 0;
                        System.out.println("-> Hash Table tamamen sıfırlandı.");
                        break;
                    case 6:
                        rehash(sayiOku("Yeni tablo kapasitesi (Asal sayı önerilir, örn: 67, 71, 89, 101): "));
                        break;
                    case 7:
                        String testMetin = metinOku("Harf karşılığı hesaplanacak isim/metin: ");
                        int top = harfToplamiHesapla(testMetin);
                        int bucket = Math.floorMod(top, kapasite);
                        System.out.println("-> Harfler: " + harfDetaySatiri(testMetin));
                        System.out.println("-> Formül : floorMod(" + top + ", " + kapasite + ") = Bucket [" + bucket + "]");
                        break;
                    case 8:
                        performansRaporu();
                        break;
                    case 9:
                        elliOrnekYukle(false);
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                tabloGorsellestir();
            }
        }
    }

    static class AvlAgaci extends TemelVeriYapisi {
        static class Node {
            int kod;
            String modul;
            int yukseklik;
            Node sol;
            Node sag;

            Node(int kod, String modul) {
                this.kod = kod;
                this.modul = modul;
                this.yukseklik = 1;
            }
        }

        Node kok = null;
        int rotasyonSayisi = 0;
        int paketSayaci = 0;
        int islemRotasyonu = 0;
        int sonAdimSayaci = 0;

        @Override
        protected boolean bosMu() {
            return kok == null;
        }

        @Override
        public void varsayilanVerileriYukle() {
            elliOrnekYukle(true);
        }

        int yukseklik(Node d) {
            return d == null ? 0 : d.yukseklik;
        }

        int dengeFaktoru(Node d) {
            return d == null ? 0 : yukseklik(d.sol) - yukseklik(d.sag);
        }

        private Node sagaDondur(Node y) {
            Node x = y.sol;
            Node t2 = x.sag;
            x.sag = y;
            y.sol = t2;
            y.yukseklik = Math.max(yukseklik(y.sol), yukseklik(y.sag)) + 1;
            x.yukseklik = Math.max(yukseklik(x.sol), yukseklik(x.sag)) + 1;
            rotasyonSayisi++;
            islemRotasyonu++;
            return x;
        }

        private Node solaDondur(Node x) {
            Node y = x.sag;
            Node t2 = y.sol;
            y.sol = x;
            x.sag = t2;
            x.yukseklik = Math.max(yukseklik(x.sol), yukseklik(x.sag)) + 1;
            y.yukseklik = Math.max(yukseklik(y.sol), yukseklik(y.sag)) + 1;
            rotasyonSayisi++;
            islemRotasyonu++;
            return y;
        }

        void ekle(int kod, String modul, boolean sessiz) {
            islemRotasyonu = 0;
            sonAdimSayaci = 0;
            kok = ekleRec(kok, kod, modul, sessiz);
            if (!sessiz) {
                System.out.println("   (Adım: " + sonAdimSayaci + " | Bu işlemdeki rotasyon: " + islemRotasyonu + ")");
            }
        }

        private Node ekleRec(Node d, int kod, String modul, boolean sessiz) {
            if (d == null) {
                sonAdimSayaci++;
                if (!sessiz) {
                    System.out.println("-> AVL Eklendi: [" + kod + " - " + modul + "]");
                }
                return new Node(kod, modul);
            }
            sonAdimSayaci++;
            if (kod < d.kod) {
                d.sol = ekleRec(d.sol, kod, modul, sessiz);
            } else if (kod > d.kod) {
                d.sag = ekleRec(d.sag, kod, modul, sessiz);
            } else {
                d.modul = modul;
                if (!sessiz) {
                    System.out.println("-> AVL Güncellendi: [" + kod + " - " + modul + "]");
                }
                return d;
            }

            d.yukseklik = 1 + Math.max(yukseklik(d.sol), yukseklik(d.sag));
            int bf = dengeFaktoru(d);

            if (bf > 1 && kod < d.sol.kod) {
                return sagaDondur(d);
            }
            if (bf < -1 && kod > d.sag.kod) {
                return solaDondur(d);
            }
            if (bf > 1 && kod > d.sol.kod) {
                d.sol = solaDondur(d.sol);
                return sagaDondur(d);
            }
            if (bf < -1 && kod < d.sag.kod) {
                d.sag = sagaDondur(d.sag);
                return solaDondur(d);
            }
            return d;
        }

        void sil(int kod) {
            if (!ara(kod)) {
                System.out.println("-> Kod [" + kod + "] AVL ağacında bulunamadı! (Adım: " + sonAdimSayaci + ")");
                return;
            }
            int aramaAdimi = sonAdimSayaci;
            islemRotasyonu = 0;
            sonAdimSayaci = 0;
            kok = silRec(kok, kod);
            System.out.println("-> Kod [" + kod + "] AVL ağacından silindi ve denge korundu. (Arama: " + aramaAdimi + ", Silme: " + sonAdimSayaci + ", Rotasyon: " + islemRotasyonu + ")");
        }

        private Node minDugum(Node d) {
            Node curr = d;
            while (curr.sol != null) {
                curr = curr.sol;
                sonAdimSayaci++;
            }
            return curr;
        }

        private Node silRec(Node d, int kod) {
            if (d == null) {
                return null;
            }
            sonAdimSayaci++;
            if (kod < d.kod) {
                d.sol = silRec(d.sol, kod);
            } else if (kod > d.kod) {
                d.sag = silRec(d.sag, kod);
            } else {
                if (d.sol == null || d.sag == null) {
                    d = (d.sol != null) ? d.sol : d.sag;
                } else {
                    Node temp = minDugum(d.sag);
                    d.kod = temp.kod;
                    d.modul = temp.modul;
                    d.sag = silRec(d.sag, temp.kod);
                }
            }
            if (d == null) {
                return null;
            }

            d.yukseklik = 1 + Math.max(yukseklik(d.sol), yukseklik(d.sag));
            int bf = dengeFaktoru(d);

            if (bf > 1 && dengeFaktoru(d.sol) >= 0) {
                return sagaDondur(d);
            }
            if (bf > 1 && dengeFaktoru(d.sol) < 0) {
                d.sol = solaDondur(d.sol);
                return sagaDondur(d);
            }
            if (bf < -1 && dengeFaktoru(d.sag) <= 0) {
                return solaDondur(d);
            }
            if (bf < -1 && dengeFaktoru(d.sag) > 0) {
                d.sag = sagaDondur(d.sag);
                return solaDondur(d);
            }
            return d;
        }

        boolean ara(int kod) {
            Node curr = kok;
            sonAdimSayaci = 0;
            while (curr != null) {
                sonAdimSayaci++;
                if (kod == curr.kod) {
                    return true;
                }
                curr = kod < curr.kod ? curr.sol : curr.sag;
            }
            return false;
        }

        void elliOrnekYukle(boolean sessiz) {
            int baz = paketSayaci * 1000;
            if (paketSayaci == 0) {
                ekle(101, "SAMED SATILMIŞ ÜLKER", true);
                ekle(102, "VERİ YAPILARI VE ALGORİTMA DERSİ", true);
            }
            for (int i = 0; i < AVL_MODULLER_50.length; i++) {
                ekle(baz + 200 + i, AVL_MODULLER_50[i], true);
            }
            paketSayaci++;
            if (!sessiz) {
                System.out.println("-> 50 farklı Sistem Modülü (" + paketSayaci + ". paket) AVL Ağacına dengeli şekilde eklendi!");
            }
        }

        int dugumSayisi(Node d) {
            return d == null ? 0 : 1 + dugumSayisi(d.sol) + dugumSayisi(d.sag);
        }

        boolean ozellikleriDogrula() {
            return avlDogrula(kok, Long.MIN_VALUE, Long.MAX_VALUE);
        }

        private boolean avlDogrula(Node d, long alt, long ust) {
            if (d == null) {
                return true;
            }
            if (d.kod <= alt || d.kod >= ust) {
                return false;
            }
            if (d.yukseklik != 1 + Math.max(yukseklik(d.sol), yukseklik(d.sag))) {
                return false;
            }
            if (Math.abs(dengeFaktoru(d)) > 1) {
                return false;
            }
            return avlDogrula(d.sol, alt, d.kod) && avlDogrula(d.sag, d.kod, ust);
        }

        void agaciCiz() {
            if (kok == null) {
                System.out.println("-> AVL Ağacı boş!");
                return;
            }
            System.out.println("\n--- AVL AĞACI DENGELİ ŞEMATİK GÖRÜNÜMÜ - TÜM " + dugumSayisi(kok) + " DÜĞÜM (Yükseklik: " + yukseklik(kok) + ") ---");
            System.out.println("[KÖK] " + kok.kod + " (" + kok.modul + ") [BF=" + dengeFaktoru(kok) + "]");
            if (kok.sol != null) {
                altCiz(kok.sol, "", kok.sag == null, "SOL");
            }
            if (kok.sag != null) {
                altCiz(kok.sag, "", true, "SAĞ");
            }
        }

        private void altCiz(Node d, String onEk, boolean sonMu, String yon) {
            if (d == null) {
                return;
            }
            System.out.println(onEk + (sonMu ? "└── " : "├── ") + "[" + yon + "] " + d.kod + " (" + d.modul + ") [BF=" + dengeFaktoru(d) + "]");
            String yeniOnEk = onEk + (sonMu ? "    " : "│   ");
            if (d.sol != null) {
                altCiz(d.sol, yeniOnEk, d.sag == null, "SOL");
            }
            if (d.sag != null) {
                altCiz(d.sag, yeniOnEk, true, "SAĞ");
            }
        }

        void inorder(Node d) {
            if (d != null) {
                inorder(d.sol);
                System.out.print(d.kod + "(" + d.modul + ") ");
                inorder(d.sag);
            }
        }

        void ozetYazdir() {
            if (kok == null) {
                System.out.println("\n[AVL AĞACI]: BOŞ");
                return;
            }
            System.out.println("\n[AVL AĞACI]: Kök=" + kok.kod + " (" + kok.modul + ")"
                    + " | Düğüm=" + dugumSayisi(kok)
                    + " | Yükseklik=" + yukseklik(kok)
                    + " | Kök BF=" + dengeFaktoru(kok)
                    + " | Rotasyon=" + rotasyonSayisi);
        }

        @Override
        public void menuDongusu() {
            ozetYazdir();
            if (detayliCizimAktif) {
                agaciCiz();
            }
            while (true) {
                System.out.println("==================== AVL AĞACI (OTOMATİK DENGELİ) ====================");
                System.out.println("1- Modül Ekle (Kod + Ad)          | 5- Ağacı Şematik Çiz (Denge Faktörlü)");
                System.out.println("2- Modül Sil (Denge Korumalı)     | 6- Inorder Sıralı Listele");
                System.out.println("3- Kod ile Ara                    | 7- +50 Sistem Modülü Yükle");
                System.out.println("4- Denge & Rotasyon İstatistikleri| 8- Ağacı Sıfırla | 0- Ana Menü");
                System.out.println("======================================================================");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        ekle(sayiOku("Modül kodu: "), metinOku("Modül adı: "), false);
                        break;
                    case 2:
                        sil(sayiOku("Silinecek modül kodu: "));
                        break;
                    case 3:
                        int k = sayiOku("Aranacak kod: ");
                        boolean varMi = ara(k);
                        System.out.println("-> Sonuç: " + (varMi ? k + " AVL ağacında VAR." : k + " AVL ağacında YOK.") + " (Adım: " + sonAdimSayaci + ")");
                        break;
                    case 4:
                        if (kok == null) {
                            System.out.println("-> AVL Ağacı boş!");
                            break;
                        }
                        System.out.println("\n--- AVL DENGE RAPORU ---");
                        System.out.println("Toplam Düğüm       : " + dugumSayisi(kok));
                        System.out.println("Ağaç Yüksekliği    : " + yukseklik(kok));
                        System.out.println("Kök Denge Faktörü  : " + dengeFaktoru(kok) + " (Geçerli Aralık: -1, 0, +1)");
                        System.out.println("Toplam Rotasyon    : " + rotasyonSayisi);
                        System.out.println("Özellik Doğrulama  : " + (ozellikleriDogrula() ? "GEÇERLİ (BST sırası, yükseklikler, |BF| <= 1)" : "HATALI!"));
                        break;
                    case 5:
                        agaciCiz();
                        break;
                    case 6:
                        if (kok == null) {
                            System.out.println("-> AVL Ağacı boş!");
                            break;
                        }
                        System.out.print("Inorder: ");
                        inorder(kok);
                        System.out.println();
                        break;
                    case 7:
                        elliOrnekYukle(false);
                        break;
                    case 8:
                        kok = null;
                        rotasyonSayisi = 0;
                        paketSayaci = 0;
                        System.out.println("-> AVL Ağacı sıfırlandı.");
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                ozetYazdir();
                if (detayliCizimAktif) {
                    agaciCiz();
                }
            }
        }
    }

    static class OncelikliKuyrukHeap extends TemelVeriYapisi {
        static class Gorev {
            int oncelik;
            String ad;
            long sira;

            Gorev(int oncelik, String ad, long sira) {
                this.oncelik = oncelik;
                this.ad = ad;
                this.sira = sira;
            }
        }

        private Gorev[] dizi = new Gorev[256];
        private int boyut = 0;
        private boolean minHeapModu = true;
        private int sonAdimSayaci = 0;
        private long siraSayaci = 0;

        @Override
        protected boolean bosMu() {
            return boyut == 0;
        }

        @Override
        public void varsayilanVerileriYukle() {
            elliOrnekYukle(true);
        }

        private boolean oncelikliMi(Gorev a, Gorev b) {
            if (a.oncelik == b.oncelik) {
                return a.sira < b.sira;
            }
            return minHeapModu ? a.oncelik < b.oncelik : a.oncelik > b.oncelik;
        }

        private boolean dahaOncelikli(Gorev a, Gorev b) {
            sonAdimSayaci++;
            return oncelikliMi(a, b);
        }

        private void kapasiteKontrol() {
            if (boyut >= dizi.length) {
                dizi = Arrays.copyOf(dizi, dizi.length * 2);
            }
        }

        void ekle(int oncelik, String ad, boolean sessiz) {
            kapasiteKontrol();
            sonAdimSayaci = 0;
            dizi[boyut] = new Gorev(oncelik, ad, siraSayaci++);
            yukariTasi(boyut);
            boyut++;
            if (!sessiz) {
                System.out.println("-> Kuyruğa eklendi: [Öncelik=" + oncelik + " | Görev=\"" + ad + "\"] (Karşılaştırma: " + sonAdimSayaci + ")");
            }
        }

        private void yukariTasi(int idx) {
            while (idx > 0) {
                int ebeveyn = (idx - 1) / 2;
                if (dahaOncelikli(dizi[idx], dizi[ebeveyn])) {
                    Gorev tmp = dizi[idx];
                    dizi[idx] = dizi[ebeveyn];
                    dizi[ebeveyn] = tmp;
                    idx = ebeveyn;
                } else {
                    break;
                }
            }
        }

        private void asagiTasi(int idx) {
            while (true) {
                int sol = 2 * idx + 1;
                int sag = 2 * idx + 2;
                int hedef = idx;
                if (sol < boyut && dahaOncelikli(dizi[sol], dizi[hedef])) {
                    hedef = sol;
                }
                if (sag < boyut && dahaOncelikli(dizi[sag], dizi[hedef])) {
                    hedef = sag;
                }
                if (hedef != idx) {
                    Gorev tmp = dizi[idx];
                    dizi[idx] = dizi[hedef];
                    dizi[hedef] = tmp;
                    idx = hedef;
                } else {
                    break;
                }
            }
        }

        void cikar() {
            if (boyut == 0) {
                System.out.println("-> Heap kuyruğu boş!");
                return;
            }
            sonAdimSayaci = 0;
            Gorev tepe = tepeyiCikar();
            System.out.println("-> İşlendi ve çıkarıldı: [Öncelik=" + tepe.oncelik + " | Görev=\"" + tepe.ad + "\"] (Karşılaştırma: " + sonAdimSayaci + ")");
        }

        private Gorev tepeyiCikar() {
            Gorev tepe = dizi[0];
            dizi[0] = dizi[boyut - 1];
            dizi[boyut - 1] = null;
            boyut--;
            if (boyut > 0) {
                asagiTasi(0);
            }
            return tepe;
        }

        boolean heapOzelligiDogrula() {
            for (int i = 1; i < boyut; i++) {
                if (oncelikliMi(dizi[i], dizi[(i - 1) / 2])) {
                    return false;
                }
            }
            return true;
        }

        void oncelikSirasiGoster() {
            if (boyut == 0) {
                System.out.println("-> Kuyruk boş!");
                return;
            }
            OncelikliKuyrukHeap kopya = new OncelikliKuyrukHeap();
            kopya.minHeapModu = minHeapModu;
            kopya.dizi = Arrays.copyOf(dizi, dizi.length);
            kopya.boyut = boyut;
            System.out.println("\n--- ÖNCELİK SIRASINA GÖRE (" + (minHeapModu ? "MIN" : "MAX") + "-HEAP, kuyruk değişmedi) ---");
            int sira = 1;
            while (kopya.boyut > 0) {
                Gorev g = kopya.tepeyiCikar();
                System.out.println(sira + ". [Öncelik=" + g.oncelik + "] " + g.ad);
                sira++;
            }
        }

        void agacCiz() {
            if (boyut == 0) {
                System.out.println("-> Kuyruk boş!");
                return;
            }
            System.out.println("\n--- HEAP AĞAÇ GÖRÜNÜMÜ (" + (minHeapModu ? "MIN" : "MAX") + "-HEAP) ---");
            System.out.println("[TEPE][0] " + dizi[0].oncelik + " (" + dizi[0].ad + ")");
            if (boyut > 1) {
                heapAltCiz(1, "", boyut <= 2);
            }
            if (boyut > 2) {
                heapAltCiz(2, "", true);
            }
        }

        private void heapAltCiz(int idx, String onEk, boolean sonMu) {
            if (idx >= boyut) {
                return;
            }
            System.out.println(onEk + (sonMu ? "└── " : "├── ") + "[" + idx + "] " + dizi[idx].oncelik + " (" + dizi[idx].ad + ")");
            String yeniOnEk = onEk + (sonMu ? "    " : "│   ");
            int sol = 2 * idx + 1;
            int sag = 2 * idx + 2;
            if (sol < boyut) {
                heapAltCiz(sol, yeniOnEk, sag >= boyut);
            }
            if (sag < boyut) {
                heapAltCiz(sag, yeniOnEk, true);
            }
        }

        void modDegistir() {
            minHeapModu = !minHeapModu;
            sonAdimSayaci = 0;
            for (int i = (boyut / 2) - 1; i >= 0; i--) {
                asagiTasi(i);
            }
            System.out.println("-> Mod değiştirildi: " + (minHeapModu ? "MIN-HEAP" : "MAX-HEAP") + " (Heapify karşılaştırma: " + sonAdimSayaci + ")");
        }

        void elliOrnekYukle(boolean sessiz) {
            if (boyut == 0) {
                ekle(1, "SAMED SATILMIŞ ÜLKER - Proje Lideri", true);
                ekle(2, "VERİ YAPILARI VE ALGORİTMA DERSİ - Teslim", true);
            }
            for (int i = 0; i < HEAP_GOREVLER_50.length; i++) {
                ekle(10 + ((i * 13) % 90), HEAP_GOREVLER_50[i], true);
            }
            if (!sessiz) {
                System.out.println("-> 50 farklı Sistem Görevi Heap yapısına eklendi!");
            }
        }

        void goruntule() {
            System.out.println("\n--- BINARY HEAP - TÜM ELEMANLAR (" + (minHeapModu ? "MIN-HEAP" : "MAX-HEAP") + " | Eleman: " + boyut + ") ---");
            if (boyut == 0) {
                System.out.println("BOŞ");
                return;
            }
            System.out.println("Tepe (Peek): [Öncelik=" + dizi[0].oncelik + " | \"" + dizi[0].ad + "\"]");
            if (!detayliCizimAktif) {
                return;
            }
            for (int i = 0; i < boyut; i++) {
                System.out.println("  [" + i + "] Öncelik: " + dizi[i].oncelik + " -> " + dizi[i].ad);
            }
        }

        @Override
        public void menuDongusu() {
            goruntule();
            while (true) {
                System.out.println("-------------------------------------------------------------------------");
                System.out.println("1- Görev Ekle (Öncelik + Ad)      | 4- Min-Heap / Max-Heap Modu Değiştir");
                System.out.println("2- En Öncelikli Görevi Çıkar      | 5- +50 Sistem Görevi Yükle");
                System.out.println("3- Tepe Elemanı Gör (Peek)        | 6- Kuyruğu Temizle | 0- Ana Menü");
                System.out.println("7- Heap'i Ağaç Olarak Çiz         | 8- Öncelik Sırasına Göre Listele (kuyruk bozulmaz)");
                System.out.println("-------------------------------------------------------------------------");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        ekle(sayiOku("Öncelik puanı (tam sayı): "), metinOku("Görev açıklaması: "), false);
                        break;
                    case 2:
                        cikar();
                        break;
                    case 3:
                        if (boyut == 0) {
                            System.out.println("-> Kuyruk boş!");
                        } else {
                            System.out.println("-> Sıradaki Görev: [Öncelik=" + dizi[0].oncelik + " | \"" + dizi[0].ad + "\"]");
                        }
                        break;
                    case 4:
                        modDegistir();
                        break;
                    case 5:
                        elliOrnekYukle(false);
                        break;
                    case 6:
                        Arrays.fill(dizi, 0, boyut, null);
                        boyut = 0;
                        siraSayaci = 0;
                        System.out.println("-> Heap kuyruğu temizlendi.");
                        break;
                    case 7:
                        agacCiz();
                        break;
                    case 8:
                        oncelikSirasiGoster();
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                goruntule();
            }
        }
    }

    static class SehirAgiGraf implements VeriYapisiModulu {
        static class Kenar {
            int hedef;
            int mesafe;

            Kenar(int hedef, int mesafe) {
                this.hedef = hedef;
                this.mesafe = mesafe;
            }
        }

        private final int n = GRAF_SEHIRLER_20.length;
        @SuppressWarnings({"unchecked", "rawtypes"})
        private final LinkedList<Kenar>[] komsuluk = new LinkedList[n];

        SehirAgiGraf() {
            for (int i = 0; i < n; i++) {
                komsuluk[i] = new LinkedList<>();
            }
            varsayilanVerileriYukle();
        }

        @Override
        public void varsayilanVerileriYukle() {
            for (int i = 0; i < n; i++) {
                komsuluk[i].clear();
            }
            kenarEkle(0, 1, 225);
            kenarEkle(0, 2, 148);
            kenarEkle(0, 3, 158);
            kenarEkle(0, 4, 75);
            kenarEkle(0, 5, 118);
            kenarEkle(0, 6, 110);
            kenarEkle(1, 7, 233);
            kenarEkle(1, 8, 450);
            kenarEkle(1, 6, 184);
            kenarEkle(1, 2, 260);
            kenarEkle(2, 11, 300);
            kenarEkle(2, 13, 348);
            kenarEkle(3, 18, 195);
            kenarEkle(3, 14, 315);
            kenarEkle(5, 12, 205);
            kenarEkle(12, 13, 69);
            kenarEkle(12, 14, 215);
            kenarEkle(7, 10, 150);
            kenarEkle(8, 10, 154);
            kenarEkle(9, 10, 328);
            kenarEkle(9, 11, 460);
            kenarEkle(15, 1, 405);
            kenarEkle(15, 16, 330);
            kenarEkle(16, 17, 290);
            kenarEkle(17, 18, 435);
            kenarEkle(18, 19, 245);
            kenarEkle(14, 19, 250);
        }

        boolean kenarEkle(int u, int v, int mesafe) {
            if (u < 0 || u >= n || v < 0 || v >= n || u == v || mesafe <= 0) {
                return false;
            }
            for (Kenar k : komsuluk[u]) {
                if (k.hedef == v) {
                    k.mesafe = mesafe;
                    for (Kenar k2 : komsuluk[v]) {
                        if (k2.hedef == u) {
                            k2.mesafe = mesafe;
                        }
                    }
                    return false;
                }
            }
            komsuluk[u].add(new Kenar(v, mesafe));
            komsuluk[v].add(new Kenar(u, mesafe));
            return true;
        }

        void sehirKodlariniYaz() {
            StringBuilder sb = new StringBuilder("Şehir kodları: ");
            for (int i = 0; i < n; i++) {
                sb.append(i).append("=").append(GRAF_SEHIRLER_20[i]);
                if (i + 1 < n) {
                    sb.append(", ");
                }
            }
            System.out.println(sb);
        }

        void bfs(int baslangic) {
            if (baslangic < 0 || baslangic >= n) {
                System.out.println("-> Geçersiz şehir kodu!");
                return;
            }
            boolean[] ziyaret = new boolean[n];
            Queue<Integer> q = new LinkedList<>();
            ziyaret[baslangic] = true;
            q.add(baslangic);
            int adim = 0;

            System.out.print("-> BFS Gezinti (" + GRAF_SEHIRLER_20[baslangic] + "): ");
            while (!q.isEmpty()) {
                int u = q.poll();
                adim++;
                System.out.print(GRAF_SEHIRLER_20[u] + " -> ");
                for (Kenar k : komsuluk[u]) {
                    if (!ziyaret[k.hedef]) {
                        ziyaret[k.hedef] = true;
                        q.add(k.hedef);
                    }
                }
            }
            System.out.println("BİTTİ (Ziyaret edilen düğüm: " + adim + ")");
        }

        void dfs(int baslangic) {
            if (baslangic < 0 || baslangic >= n) {
                System.out.println("-> Geçersiz şehir kodu!");
                return;
            }
            boolean[] ziyaret = new boolean[n];
            int[] adim = {0};
            System.out.print("-> DFS Gezinti (" + GRAF_SEHIRLER_20[baslangic] + "): ");
            dfsRec(baslangic, ziyaret, adim);
            System.out.println("BİTTİ (Ziyaret edilen düğüm: " + adim[0] + ")");
        }

        private void dfsRec(int u, boolean[] ziyaret, int[] adim) {
            ziyaret[u] = true;
            adim[0]++;
            System.out.print(GRAF_SEHIRLER_20[u] + " -> ");
            for (Kenar k : komsuluk[u]) {
                if (!ziyaret[k.hedef]) {
                    dfsRec(k.hedef, ziyaret, adim);
                }
            }
        }

        private int[] dijkstraHesapla(int kaynak, int[] onceki, int[] adimSayaci) {
            int[] dist = new int[n];
            boolean[] islendi = new boolean[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            Arrays.fill(onceki, -1);
            dist[kaynak] = 0;
            int adim = 0;

            for (int i = 0; i < n; i++) {
                int u = -1;
                int minMesafe = Integer.MAX_VALUE;
                for (int j = 0; j < n; j++) {
                    if (!islendi[j] && dist[j] < minMesafe) {
                        minMesafe = dist[j];
                        u = j;
                    }
                }
                if (u == -1) {
                    break;
                }
                islendi[u] = true;
                adim++;
                for (Kenar k : komsuluk[u]) {
                    if (!islendi[k.hedef] && dist[u] != Integer.MAX_VALUE && (long) dist[u] + k.mesafe < dist[k.hedef]) {
                        dist[k.hedef] = dist[u] + k.mesafe;
                        onceki[k.hedef] = u;
                        adim++;
                    }
                }
            }
            if (adimSayaci != null) {
                adimSayaci[0] = adim;
            }
            return dist;
        }

        void dijkstra(int kaynak, int hedef) {
            if (kaynak < 0 || kaynak >= n || hedef < 0 || hedef >= n) {
                System.out.println("-> Geçersiz şehir kodu!");
                return;
            }
            int[] onceki = new int[n];
            int[] adim = {0};
            int[] dist = dijkstraHesapla(kaynak, onceki, adim);

            if (dist[hedef] == Integer.MAX_VALUE) {
                System.out.println("-> " + GRAF_SEHIRLER_20[kaynak] + " ile " + GRAF_SEHIRLER_20[hedef] + " arasında yol bulunamadı! (Adım: " + adim[0] + ")");
                return;
            }

            LinkedList<String> rota = new LinkedList<>();
            for (int at = hedef; at != -1; at = onceki[at]) {
                rota.addFirst(GRAF_SEHIRLER_20[at]);
            }
            System.out.println("-> EN KISA ROTA (" + dist[hedef] + " km): " + String.join(" -> ", rota) + " (Dijkstra Adım: " + adim[0] + ")");
        }

        void tumSehirlereMesafeOzeti(int kaynak) {
            if (kaynak < 0 || kaynak >= n) {
                System.out.println("-> Geçersiz şehir kodu!");
                return;
            }
            int[] onceki = new int[n];
            int[] adim = {0};
            int[] dist = dijkstraHesapla(kaynak, onceki, adim);

            System.out.println("\n--- " + GRAF_SEHIRLER_20[kaynak] + " ÇIKIŞLI TÜM ŞEHİRLERE EN KISA MESAFE ÖZETİ ---");
            for (int i = 0; i < n; i++) {
                if (dist[i] == Integer.MAX_VALUE) {
                    System.out.printf("  [%2d] %-12s : Ulaşılamıyor\n", i, GRAF_SEHIRLER_20[i]);
                } else {
                    LinkedList<String> rota = new LinkedList<>();
                    for (int at = i; at != -1; at = onceki[at]) {
                        rota.addFirst(GRAF_SEHIRLER_20[at]);
                    }
                    System.out.printf("  [%2d] %-12s : %4d km | Rota: %s\n", i, GRAF_SEHIRLER_20[i], dist[i], String.join(" -> ", rota));
                }
            }
            System.out.println("Toplam Dijkstra Adımı: " + adim[0]);
        }

        void agListele() {
            if (!detayliCizimAktif) {
                System.out.println("\n[ŞEHİR ULAŞIM GRAFI]: Düğüm=" + n + " şehir | Aktif Bağlantı=" + toplamYolSayisi() + " yol");
                return;
            }
            System.out.println("\n--- TÜRKİYE ŞEHİRLER ARASI ULAŞIM GRAFI (TÜM " + n + " DÜĞÜM) ---");
            for (int i = 0; i < n; i++) {
                System.out.printf("[%2d] %-10s : ", i, GRAF_SEHIRLER_20[i]);
                for (int j = 0; j < komsuluk[i].size(); j++) {
                    Kenar k = komsuluk[i].get(j);
                    System.out.print(GRAF_SEHIRLER_20[k.hedef] + "(" + k.mesafe + "km)");
                    if (j + 1 < komsuluk[i].size()) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }
        }

        boolean kenarSil(int u, int v) {
            if (u < 0 || u >= n || v < 0 || v >= n || u == v) {
                return false;
            }
            boolean vardi = komsuluk[u].removeIf(k -> k.hedef == v);
            komsuluk[v].removeIf(k -> k.hedef == u);
            return vardi;
        }

        int enKisaMesafe(int kaynak, int hedef) {
            int[] dist = dijkstraHesapla(kaynak, new int[n], null);
            return dist[hedef] == Integer.MAX_VALUE ? -1 : dist[hedef];
        }

        long primMst(int baslangic, boolean sessiz) {
            if (baslangic < 0 || baslangic >= n) {
                if (!sessiz) {
                    System.out.println("-> Geçersiz şehir kodu!");
                }
                return -1;
            }
            boolean[] agdaVar = new boolean[n];
            int[] anahtar = new int[n];
            int[] ebeveyn = new int[n];
            Arrays.fill(anahtar, Integer.MAX_VALUE);
            Arrays.fill(ebeveyn, -1);
            anahtar[baslangic] = 0;
            long toplam = 0;
            int secilen = 0;
            if (!sessiz) {
                System.out.println("\n--- PRIM MİNİMUM YAYILIM AĞACI (" + GRAF_SEHIRLER_20[baslangic] + " çıkışlı) ---");
            }
            for (int i = 0; i < n; i++) {
                int u = -1;
                int min = Integer.MAX_VALUE;
                for (int j = 0; j < n; j++) {
                    if (!agdaVar[j] && anahtar[j] < min) {
                        min = anahtar[j];
                        u = j;
                    }
                }
                if (u == -1) {
                    break;
                }
                agdaVar[u] = true;
                secilen++;
                if (ebeveyn[u] != -1) {
                    toplam += anahtar[u];
                    if (!sessiz) {
                        System.out.println("  " + GRAF_SEHIRLER_20[ebeveyn[u]] + " <-> " + GRAF_SEHIRLER_20[u] + " (" + anahtar[u] + " km)");
                    }
                }
                for (Kenar k : komsuluk[u]) {
                    if (!agdaVar[k.hedef] && k.mesafe < anahtar[k.hedef]) {
                        anahtar[k.hedef] = k.mesafe;
                        ebeveyn[k.hedef] = u;
                    }
                }
            }
            if (!sessiz) {
                System.out.println("-> Toplam yol: " + toplam + " km | Bağlanan şehir: " + secilen + "/" + n);
                if (secilen < n) {
                    System.out.println("-> UYARI: Graf bağlantısız; ulaşılamayan şehirler ağaca dahil edilemedi.");
                }
            }
            return toplam;
        }

        int toplamYolSayisi() {
            int toplam = 0;
            for (int i = 0; i < n; i++) {
                toplam += komsuluk[i].size();
            }
            return toplam / 2;
        }

        void ozetYazdir() {
            System.out.println("\n[ŞEHİR ULAŞIM GRAFI]: Düğüm=" + n + " şehir | Aktif Bağlantı=" + toplamYolSayisi() + " yol");
        }

        public void menu() {
            menuDongusu();
        }

        @Override
        public void menuDongusu() {
            ozetYazdir();
            if (detayliCizimAktif) {
                agListele();
            }
            while (true) {
                System.out.println("==================== AĞIRLIKLI GRAF & DIJKSTRA ====================");
                System.out.println("1- Şehir Ağını ve Komşulukları Listele | 5- Yeni Yol / Mesafe Ekle");
                System.out.println("2- Genişlik Öncelikli Arama (BFS)      | 6- Tüm Şehirlere Mesafe Özeti");
                System.out.println("3- Derinlik Öncelikli Arama (DFS)      | 7- Yol Sil");
                System.out.println("4- Dijkstra En Kısa Yol Bul           | 8- Minimum Yayılım Ağacı (Prim)");
                System.out.println("0- Ana Menüye Dön");
                System.out.println("===================================================================");
                int sec = sayiOku("Seçiminiz: ");
                if (sec == 0) {
                    break;
                }
                switch (sec) {
                    case 1:
                        boolean oncekiMod = detayliCizimAktif;
                        detayliCizimAktif = true;
                        agListele();
                        detayliCizimAktif = oncekiMod;
                        break;
                    case 2:
                        sehirKodlariniYaz();
                        bfs(sayiOku("Başlangıç şehir kodu (0-19): "));
                        break;
                    case 3:
                        sehirKodlariniYaz();
                        dfs(sayiOku("Başlangıç şehir kodu (0-19): "));
                        break;
                    case 4:
                        sehirKodlariniYaz();
                        dijkstra(
                                sayiOku("Başlangıç şehir kodu (0-19): "),
                                sayiOku("Varış şehir kodu (0-19): ")
                        );
                        break;
                    case 5:
                        sehirKodlariniYaz();
                        int u = sayiOku("1. Şehir kodu (0-19): ");
                        int v = sayiOku("2. Şehir kodu (0-19): ");
                        int km = sayiOku("Mesafe (km): ");
                        if (u < 0 || u >= n || v < 0 || v >= n || u == v || km <= 0) {
                            System.out.println("-> Geçersiz şehir kodu veya mesafe!");
                        } else {
                            boolean yeniYol = kenarEkle(u, v, km);
                            System.out.println("-> Bağlantı " + (yeniYol ? "eklendi: " : "güncellendi: ") + GRAF_SEHIRLER_20[u] + " <-> " + GRAF_SEHIRLER_20[v] + " (" + km + " km)");
                        }
                        break;
                    case 6:
                        sehirKodlariniYaz();
                        tumSehirlereMesafeOzeti(sayiOku("Başlangıç şehir kodu (0-19): "));
                        break;
                    case 7:
                        sehirKodlariniYaz();
                        int silU = sayiOku("1. Şehir kodu (0-19): ");
                        int silV = sayiOku("2. Şehir kodu (0-19): ");
                        if (kenarSil(silU, silV)) {
                            System.out.println("-> Yol silindi: " + GRAF_SEHIRLER_20[silU] + " <-> " + GRAF_SEHIRLER_20[silV]);
                        } else {
                            System.out.println("-> Böyle bir yol yok veya şehir kodu geçersiz!");
                        }
                        break;
                    case 8:
                        sehirKodlariniYaz();
                        primMst(sayiOku("Başlangıç şehir kodu (0-19): "), false);
                        break;
                    default:
                        System.out.println("-> Geçersiz seçim!");
                }
                ozetYazdir();
                if (detayliCizimAktif) {
                    agListele();
                }
            }
        }
    }

    public static void main(String[] args) {
        TekYonluListe tekListe = new TekYonluListe();
        CiftYonluListe ciftListe = new CiftYonluListe();
        TekYonluDaireselListe tekDairesel = new TekYonluDaireselListe();
        CiftYonluDaireselListe ciftDairesel = new CiftYonluDaireselListe();
        IkiliAramaAgaci bstAgac = new IkiliAramaAgaci();
        GelismisHashTable hashTable = new GelismisHashTable(53);
        AvlAgaci avlAgac = new AvlAgaci();
        OncelikliKuyrukHeap heapKuyruk = new OncelikliKuyrukHeap();
        SehirAgiGraf sehirGraf = new SehirAgiGraf();

        try {
            while (true) {
                System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
                System.out.println("║         VERİ YAPILARI VE ALGORİTMALAR ANA MENÜSÜ             ║");
                System.out.println("╠══════════════════════════════════════════════════════════════╣");
                System.out.println("║  1 - Tek Yönlü Bağlı Liste         (50 Farklı İl Kaydı)      ║");
                System.out.println("║  2 - Çift Yönlü Bağlı Liste        (50 Ülke & Başkent)       ║");
                System.out.println("║  3 - Tek Yönlü Dairesel Liste      (50 Bilim/Tarih Kişisi)   ║");
                System.out.println("║  4 - Çift Yönlü Dairesel Liste     (50 Turistik Lokasyon)    ║");
                System.out.println("║  5 - İkili Arama Ağacı (BST)       (50 Yazılım Terimi)       ║");
                System.out.println("║  6 - Hash Table (Separate Chaining)(50 İsim Kaydı - Harf Mod)║");
                System.out.println("║  7 - AVL Ağacı (Otomatik Dengeli)  (50 Sistem Modülü)        ║");
                System.out.println("║  8 - Binary Heap (Öncelik Kuyruğu) (50 Sistem Görevi)        ║");
                System.out.println("║  9 - Ağırlıklı Graf & Dijkstra     (20 Şehir Ulaşım Ağı)     ║");
                System.out.println("║ 10 - Tam Çizim Modunu Aç/Kapat     (Şu an: " + (detayliCizimAktif ? "AÇIK " : "KAPALI") + ")" + (detayliCizimAktif ? "            " : "           ") + "║");
                System.out.println("║ 11 - Hızlı Uç Durum (Edge-Case) Testlerini Çalıştır          ║");
                System.out.println("║  0 - Programdan Çıkış                                        ║");
                System.out.println("╚══════════════════════════════════════════════════════════════╝");

                int anaSecim = sayiOku("Lütfen çalışmak istediğiniz veri yapısını seçin (0-11): ");

                switch (anaSecim) {
                    case 1:
                        tekListe.menu();
                        break;
                    case 2:
                        ciftListe.menu();
                        break;
                    case 3:
                        tekDairesel.menu();
                        break;
                    case 4:
                        ciftDairesel.menu();
                        break;
                    case 5:
                        bstAgac.menu();
                        break;
                    case 6:
                        hashTable.menu();
                        break;
                    case 7:
                        avlAgac.menu();
                        break;
                    case 8:
                        heapKuyruk.menu();
                        break;
                    case 9:
                        sehirGraf.menu();
                        break;
                    case 10:
                        detayliCizimAktif = !detayliCizimAktif;
                        System.out.println("-> Tam çizim modu: " + (detayliCizimAktif ? "AÇIK" : "KAPALI"));
                        break;
                    case 11:
                        ucDurumTestleriniCalistir();
                        break;
                    case 0:
                        System.out.println("Program sonlandırıldı. İyi çalışmalar!");
                        return;
                    default:
                        System.out.println("-> Hatalı seçim! Lütfen 0 ile 11 arasında bir numara giriniz.");
                }
            }
        } catch (GirdiSonuException e) {
            System.out.println("\n-> Girdi akışı kapandı, program sonlandırılıyor.");
        } finally {
            scanner.close();
        }
    }
}