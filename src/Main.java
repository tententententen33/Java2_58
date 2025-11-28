interface Greetable {
	void greet();
}

class EnglishGreeter implements Greetable {
	@Override
	public void greet() {
		System.out.println("Hello!");
	}
}

class JapaneseGreeter implements Greetable {
	@Override
	public void greet() {
		System.out.println("こんにちは!");
	}
}

class ChineseGreeter implements Greetable {
	@Override
	public void greet() {
		System.out.println("你好!");
	}
}

public class Main {
	public static void main(String[] args) {
		Greetable g1 = new EnglishGreeter();
		Greetable g2 = new JapaneseGreeter();
		Greetable g3 = new ChineseGreeter();

		g1.greet();
		g2.greet();
		g3.greet();
	}
}