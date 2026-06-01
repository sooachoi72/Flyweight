package hw.ch20;

public class BigString {
    private BigChar[] bigchars;

    public BigString(String string) {
        initShared(string);
    }

    public BigString(String string, boolean shared) {
        if (shared) {
            initShared(string);
        } else {
            initUnshared(string);
        }
    }

    private void initShared(String string) {
        BigCharFactory factory = BigCharFactory.getInstance();
        bigchars = new BigChar[string.length()];
        for (int i = 0; i < bigchars.length; i++) {
            bigchars[i] = factory.getBigChar(string.charAt(i));
        }
    }

    private void initUnshared(String string) {
        bigchars = new BigChar[string.length()];
        for (int i = 0; i < bigchars.length; i++) {
            bigchars[i] = new BigChar(string.charAt(i));
        }
    }

    // 기존 출력 메서드 (유지)
    public void print() {
        for (BigChar bc: bigchars) {
            bc.print();
        }
    }

    // [Step 2] 색상 배열을 외재 상태로 받아 처리하는 오버로드 메서드 추가
    public void print(String[] colors) {
        for (int i = 0; i < bigchars.length; i++) {
            bigchars[i].print(colors[i]); // bigchars[i].print(colors[i]) 형태 구현
        }
    }
}