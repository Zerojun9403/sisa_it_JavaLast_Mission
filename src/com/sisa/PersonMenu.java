package com.sisa;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersonMenu {

    private List<Person> persons;
    private final String FILE_NAME = "persons.dat";

    public PersonMenu() {
        persons = load();
    }

    // 추가
    public void insert(Person p) {
        persons.add(p);
        save();
    }

    // 검색
    public void select() {
        if (persons.isEmpty()) {
            System.out.println("조회할 내용이 없습니다.");
            return;
        }

        System.out.println("#사람목록");
        for (Person p : persons) {
            System.out.println(p.getNo() + ": " + p);
        }
    }

    // 수정
    public void update(int no, int age, String job) {
        for (Person p : persons) {
            if (p.getNo() == no) {
                p.setAge(age);
                p.setJob(job);
                save();
                return;
            }
        }
        System.out.println("수정할 번호가 없습니다.");
    }

    // 삭제
    public void delete(int no) {
        for (Person p : persons) {
            if (p.getNo() == no) {
                persons.remove(p);
                save();
                return;
            }
        }
        System.out.println("삭제할 번호가 없습니다.");
    }

    // 파일 저장
    private void save() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(persons);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 파일 불러오기
    @SuppressWarnings("unchecked")
    private List<Person> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Person>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
