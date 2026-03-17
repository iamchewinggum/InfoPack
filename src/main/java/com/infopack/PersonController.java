package com.infopack;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.ResponseEntity;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import java.nio.file.Files;
import java.nio.file.Paths;





@RestController
@RequestMapping("/api/people")
@CrossOrigin(origins = "*")
public class PersonController { //start start start start start start start start

    private final List<PersonResponse> people = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);


    // Download PDF (GET)
    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadPDF() {
        // build the text content from all people
        StringBuilder sb = new StringBuilder();
        sb.append("InfoPack - People List\n\n");

        for (PersonResponse p : people) {
            sb.append("Name: " + p.name + "\n");
            sb.append("Age: " + p.age + "\n");
            sb.append("Birthday: " + p.birthday + "\n");
            sb.append("Phone: " + p.phone + "\n");
            sb.append("Email: " + p.email + "\n");
            sb.append("Address: " + p.address + "\n");
            sb.append("Allergies: " + p.allergies + "\n");
            sb.append("Medication: " + p.medication + "\n");
            sb.append("Special Needs: " + p.specialNeeds + "\n");
            sb.append("Insurance: " + p.insuranceCompany + "\n");
            sb.append("----------------------------\n");
        }

        // create the PDF
        String outputPath = "infopack.pdf";
        TestPDF.createPDF(sb.toString(), outputPath);

        // read the PDF and send it back
        try {
            byte[] pdfBytes = Files.readAllBytes(Paths.get(outputPath));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "infopack.pdf");

            return ResponseEntity.ok().headers(headers).body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }











    // Create (POST) - frontend sends JSON -> backend stores it -> returns saved object
    @PostMapping
    public PersonResponse createPerson(@RequestBody PersonRequest req) {
        long id = idCounter.getAndIncrement();

        PersonResponse saved = new PersonResponse(
                id,
                req.name,
                req.age,
                req.birthday,
                req.phone,
                req.email,
                req.address,
                req.allergies,
                req.medication,
                req.specialNeeds,
                req.insuranceCompany
        );

        people.add(saved);
        return saved;
    }











    // Read all (GET)
    @GetMapping
    public List<PersonResponse> getAllPeople() {
        return people;
    }









    // Read one (GET)
    @GetMapping("/{id}")
    public PersonResponse getOne(@PathVariable long id) {
        return people.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Person not found: " + id));
    }









    // Simple DTOs for API (keeps your existing Person class untouched)
    public static class PersonRequest {
        public String name;
        public Integer age;
        public String birthday;
        public String phone;
        public String email;
        public String address;
        public String allergies;
        public String medication;
        public String specialNeeds;
        public String insuranceCompany;
    }
















    public static class PersonResponse {
        public long id;
        public String name;
        public Integer age;
        public String birthday;
        public String phone;
        public String email;
        public String address;
        public String allergies;
        public String medication;
        public String specialNeeds;
        public String insuranceCompany;

        public PersonResponse(long id, String name, Integer age, String birthday, String phone, String email,
                              String address, String allergies, String medication, String specialNeeds, String insuranceCompany) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.birthday = birthday;
            this.phone = phone;
            this.email = email;
            this.address = address;
            this.allergies = allergies;
            this.medication = medication;
            this.specialNeeds = specialNeeds;
            this.insuranceCompany = insuranceCompany;
        }
    }












    // Delete one (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOne(@PathVariable long id) {
        boolean removed = people.removeIf(p -> p.id == id);
        if (!removed) {
            throw new RuntimeException("Person not found: " + id);
        }
        return ResponseEntity.noContent().build(); // 204
    }














    // Update one (PUT)
    @PutMapping("/{id}")
    public PersonResponse updateOne(@PathVariable long id, @RequestBody PersonRequest req) {
        PersonResponse person = people.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Person not found: " + id));

        person.name = req.name;
        person.age = req.age;
        person.birthday = req.birthday;
        person.phone = req.phone;
        person.email = req.email;
        person.address = req.address;
        person.allergies = req.allergies;
        person.medication = req.medication;
        person.specialNeeds = req.specialNeeds;
        person.insuranceCompany = req.insuranceCompany;

        return person;
    }




} //end end end end end end end end end end end end end end end end

