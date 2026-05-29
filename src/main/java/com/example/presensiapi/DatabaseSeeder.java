package com.example.presensiapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private PresensiRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            System.out.println("Data sudah ada, seeding dilewati.");
            return;
        }

        String[] courses = {
                "Mobile Programming",
                "Web Programming",
                "Database System",
                "Computer Network",
                "Software Engineering"
        };

        String[] kodeMk = {
                "TRPL205",
                "TRPL203",
                "TRPL201",
                "TRPL204",
                "TRPL202"
        };

        String[] dosen = {
                "Bpk. Budi",
                "Ibu Rina",
                "Bpk. Andi",
                "Ibu Siti",
                "Bpk. Joko"
        };

        String[] statusList = {
                "Present",
                "Present",
                "Present",
                "Late",
                "Absent"
        };

        Random random = new Random();

        for (int i = 1; i <= 200; i++) {
            int index = random.nextInt(courses.length);

            Presensi presensi = new Presensi();
            presensi.setKodeMk(kodeMk[index]);
            presensi.setCourse(courses[index]);
            presensi.setDate(LocalDate.now().minusDays(random.nextInt(30)).toString());
            presensi.setJamPresensi(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            presensi.setPertemuanKe((i % 14) + 1);
            presensi.setStatus(statusList[random.nextInt(statusList.length)]);
            presensi.setNimMhs("0920240020");
            presensi.setRuangan("Lab Komputer " + (random.nextInt(3) + 1));
            presensi.setDosenPengampu(dosen[index]);

            repository.save(presensi);
        }

        System.out.println("Berhasil generate 200 data presensi.");
    }
}