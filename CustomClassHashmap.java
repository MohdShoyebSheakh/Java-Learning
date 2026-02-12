package Employee;

import java.util.HashMap;
import java.util.Map;

class MyCollege {
	int regNo;

	MyCollege(int regNo) {
		this.regNo = regNo;
	}
}

class MyRank {
	int rank;

	MyRank(int rank) {
		this.rank = rank;
	}
}

public class CustomClassHashmap {

	public static void main(String a[]) {

		HashMap<MyCollege, MyRank> map = new HashMap<>();

		map.put(new MyCollege(27), new MyRank(1));
		map.put(new MyCollege(12), new MyRank(12));
		map.put(new MyCollege(235), new MyRank(11));
		map.put(new MyCollege(237), new MyRank(7));
		map.put(new MyCollege(656), new MyRank(4));
	}

}
