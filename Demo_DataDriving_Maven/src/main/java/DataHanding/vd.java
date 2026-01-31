package DataHanding;

import java.io.IOException;
import java.util.List;

public class vd {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 List<String[]> allData = DataReaders.getCSVData("Data\\Login.csv", 0); //0 là vì file không có tiêu đ�?
			String[][] data = new String[allData.size()][allData.get(0).length];
			// read data in 2D array
			int i = 0;
			for (String[] row : allData) {
				int j = 0;
				for (String cell : row) {
					data[i][j] = cell;
					j = j + 1;
				}
				i = i + 1;
			}
			System.out.println(allData.get(0));
	}

}
