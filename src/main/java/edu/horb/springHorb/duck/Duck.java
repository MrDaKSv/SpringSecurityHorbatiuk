package edu.horb.springHorb.duck;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

//@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "duck")
public class Duck {
    @Id
    private String id;
    private String name;
    private String description;

    public Duck(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Duck duck = (Duck) o;
        return Objects.equals(id, duck.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
