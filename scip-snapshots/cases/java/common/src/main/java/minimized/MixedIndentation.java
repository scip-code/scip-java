package minimized;

public class MixedIndentation {
	public void tabThenSpaceBrace() {
		int a = 1;
    }
	public void deepStart() {
		Runnable r = new Runnable() {
			public void run() {
				int b = 2;
	}
		};
	}
  	int spaceThenTab = 3;
	int	midTab = 5;
	private String multi =
		"a"
    + "b";
}
