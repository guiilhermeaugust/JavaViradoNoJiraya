package maratonajava.java.javacore.ZZDOptional.test;

import maratonajava.java.javacore.ZZDOptional.dominio.Manga;
import maratonajava.java.javacore.ZZDOptional.repositorio.MangaRepository;

import java.util.Optional;

public class OptionalTest02 {
    public static void main(String[] args) {

        Optional<Manga> mangaByTitle = MangaRepository.findByTitle("Naruto");
        mangaByTitle.ifPresent(m -> m.setTitle("Naruto"));
        System.out.println(mangaByTitle);

        Manga mangaById = MangaRepository.findById(2).orElseThrow(IllegalArgumentException::new);
        System.out.println(mangaById);

        Manga newManga = MangaRepository.findByTitle("Papacapim").orElseGet(() -> new Manga(5, "Papacapim", 1000));
        System.out.println(newManga);
    }
}
