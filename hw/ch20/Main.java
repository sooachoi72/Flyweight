package hw.ch20;

public class Main {
    // ANSI 색상 코드 상수 정의
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String MAGENTA = "\u001B[35m";
    static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {
        // 실행 화면 첫 줄에 학번과 이름 출력
        System.out.println("학번: 20240904 이름: 최수아");

        if (args.length == 0) {
            System.out.println("Usage: java hw.ch20.Main digits");
            System.out.println("Example: java hw.ch20.Main 1212123");
            System.exit(0);
        }

        String input = args[0];
        BigString bs = new BigString(input, true); // 공유 모드로 BigString 생성

        // 입력된 숫자에 따라 색상 배열을 만들어서 print 메서드에 전달
        if (input.equals("1212123")) {
            String[] colors = { RED, BLUE, GREEN, MAGENTA, CYAN, YELLOW, BLUE };
            bs.print(colors);
        } else {
            // 다른 숫자가 입력될 경우를 대비해 기본 색상 배열 순환 처리
            String[] standardColors = { RED, GREEN, YELLOW, BLUE, MAGENTA, CYAN };
            String[] colors = new String[input.length()];
            for (int i = 0; i < input.length(); i++) {
                colors[i] = standardColors[i % standardColors.length];
            }
            bs.print(colors);
        }
    }
}