package com.sisa;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class PersonMenuTest {

    public static void main(String[] args) throws Exception {

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PersonMenu menu = new PersonMenu();
        int noSeq = 1;

        while (true) {
            System.out.println("\n<사람메뉴>");
            System.out.println("1.추가 2.검색 3.수정 4.삭제 5.종료");
            System.out.print("번호입력==> ");

            int choice = Integer.parseInt(in.readLine());

            switch (choice) {
                case 1:
                    System.out.print("이름: ");
                    String name = in.readLine();

                    System.out.print("나이: ");
                    int age = Integer.parseInt(in.readLine());

                    System.out.print("직업: ");
                    String job = in.readLine();

                    menu.insert(new Person(noSeq++, name, age, job));
                    break;

                case 2:
                    menu.select();
                    break;

                case 3:
                    System.out.print("수정할 번호: ");
                    int uNo = Integer.parseInt(in.readLine());

                    System.out.print("나이: ");
                    int uAge = Integer.parseInt(in.readLine());

                    System.out.print("직업: ");
                    String uJob = in.readLine();

                    menu.update(uNo, uAge, uJob);
                    break;

                case 4:
                    System.out.print("삭제할 번호: ");
                    int dNo = Integer.parseInt(in.readLine());
                    menu.delete(dNo);
                    break;

                case 5:
                    System.out.println("-- END --");
                    return;

                default:
                    System.out.println("번호를 다시 입력하세요.");
            }
        }
    }
}
