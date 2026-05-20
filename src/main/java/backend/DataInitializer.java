package backend;

import backend.model.*;
import backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    // U DataInitializer.java zameni initDatabase metod ovim:
@Bean
CommandLineRunner initDatabase(ProizvodRepository pRepo, KategorijaRepository kRepo) {
    return args -> {
        Kategorija k1 = kRepo.save(new Kategorija("Edukativne"));
        Kategorija k2 = kRepo.save(new Kategorija("Sportske"));
        Kategorija k3 = kRepo.save(new Kategorija("Ostalo"));

        pRepo.save(new Proizvod("Drveni šareni ksilofon", 490, "https://static.ananas.rs/assets/Product_Images/BabyKidsToys/speedy_monkey_decija_igracka_ksilofon_12m_27x11x2_5_cm/8cbf15dbf7319c53.jpeg", k1));
        pRepo.save(new Proizvod("Drvena kuhinja", 7990, "https://www.decjisajt.rs/files/watermark/files/thumbs/files/images/2021/2/5/thumbs_1200/thumbs_w/drvena-kuhinja-lux-22020_1200_1200px_w.jpg", k3));
        pRepo.save(new Proizvod("Pametna zvučna tabla", 2290, "https://c.cdnmp.net/241860914/p/l/8/pametna-zvucna-tabla-milion-zasto-sa-robijem-11-98312~100511158.jpg", k1));
        pRepo.save(new Proizvod("Defa lutka - Disco dance", 1690, "https://superigracke.rs/cdn/shop/files/Defalutka-Discodance2.png?v=1760881415&width=1445", k3));
        pRepo.save(new Proizvod("Carotina edukativni stočić", 3290, "https://superigracke.rs/cdn/shop/files/Carotina-Edukativniministocicfarma3.webp?v=1760597811&width=1445", k1));
        pRepo.save(new Proizvod("Space Pinball fliper", 1250, "https://www.toystreet.co.uk/wp-content/uploads/2017/11/SPACE-PINBALL-500x500.jpg", k3));
        pRepo.save(new Proizvod("Set za igru - svemirska vozila", 990, "https://img.ep-cdn.com/i/500/500/cg/cgezmsqrjpoutbxlwfay/set-za-igru-mac-pistolj-i-maska-mkt843279-cene.jpg", k3));
        pRepo.save(new Proizvod("5 u 1 trotinet Bubamara", 2990, "https://piccolomondo.rs/wp-content/uploads/2025/10/BUBAMARA-TROTINET-SA-SEDISTEM-I-RUCICOM-5-U-1-ROZE-PINK-01.jpg", k2));
        pRepo.save(new Proizvod("Žaba koja pravi balone", 1490, "https://superigracke.rs/cdn/shop/files/Cute-Funny-Frog-Shape-Music-Bubble-Maker-Machine-Blower-Toy-with-Songs-for-Children-Kids-Baby-1.jpg?v=1753873919&width=1445", k3));
        pRepo.save(new Proizvod("Društvena igra Pie Face", 990, "https://www.decjisajt.rs/files/watermark/files/thumbs/files/images/slike_proizvoda/thumbs_1200/thumbs_w/drustvena-igra-pie-face-hasbro-947057-1_1200_1200px_w.jpg", k3));
        pRepo.save(new Proizvod("Frizbi za plažu", 450, "https://contents.mediadecathlon.com/p2395603/k$2be2753490e8d626a0d450998cf33295/ljubicasti-meki-frizbi.jpg", k2));
        pRepo.save(new Proizvod("Košarkaška lopta", 1800, "https://contents.mediadecathlon.com/p3035824/k$7dc0c2fc47ac166a989fc25f9ba3e776/kosarkaska-lopta-k900-wizzy.jpg", k2));
        pRepo.save(new Proizvod("Dečiji teniski set", 1200, "https://images.kupujemprodajem.com/photos/oglasi/3/59/119909593/big-119909593_60f4227e5ea608-882886671626612082647.jpg", k2));
        pRepo.save(new Proizvod("Fudbalska lopta", 1500, "https://contents.mediadecathlon.com/p2379938/k$5e35013355e799fa17a3fabbcae71e38/lopta-za-ucenje-fudbala-erratik-velicina-5-lagana-menta-zelena.jpg", k2));
        pRepo.save(new Proizvod("Vijača za preskakanje", 350, "https://pulseserbia.com/login/images/6970914821005_1.png", k2));
        pRepo.save(new Proizvod("Plišani meda", 1500, "https://www.nasmejanisvet.rs/image/cache/catalog/proizvodi/undefined/undefined/tiamo-CP3860-plisani-meda-35cm-nasmejani-svet-4-640x640.jpg.webp", k3));
        pRepo.save(new Proizvod("Set kockica za slaganje", 2100, "https://www.okov.rs/img/products/PP50441_-_set_kockica.jpg", k1));
        pRepo.save(new Proizvod("Vodeni pištolj", 800, "https://images.kupujemprodajem.com/photos/oglasi/4/57/164549574/big-164549574_65f616f074b994-3751447799430427-be04-4.webp", k3));
        pRepo.save(new Proizvod("Yo-Yo svetleći", 400, "https://www.knjizaraprima.rs/files/watermark/files/images/products/thumbs_w/MAR948717_w_800_800px.jpg", k3));
        pRepo.save(new Proizvod("Dečiji dvogled", 1100, "https://pertinitoys.com/fajlovi/product/dvogled-beli-2320-dvogledbeli-w_612f3eeccc6e0.jpg", k3));
        
    };
}
    }
