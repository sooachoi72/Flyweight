package hw.ch20;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BigChar {
    private char charname;
    private String fontdata; // 내재 상태 (공유됨)

    // 생성자 
    public BigChar(char charname) {
        this.charname = charname;
        try {
            String filename = "big" + charname + ".txt";
            StringBuilder sb = new StringBuilder();
            for (String line: Files.readAllLines(Path.of(filename))) {
                sb.append(line);
                sb.append("\n");
            }
            this.fontdata = sb.toString();
        } catch (IOException e) {
            this.fontdata = charname + "?";
        }
    }

    // 기존 출력 메서드 (유지)
    public void print() {
        System.out.print(fontdata);
    }

    // 외재 상태(색상)를 받아와서 출력하는 오버로드 메서드 추가
    public void print(String colorCode) {
        String RESET = "\u001B[0m"; // 색상 리셋 코드
        System.out.print(colorCode + fontdata + RESET);
    }
}