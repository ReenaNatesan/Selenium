package Demo;

import java.io.FileInputStream;

public class ExcellLibrary {
	private static final String Workbookfactory = null;

	public static void main(String[] args) {
		try {
			FileInputStream fis=new FileInputStream("C:\\class selenium\\ExcelSheet");
	       Object wb = Workbookfactory.ccreate(fis);
		}
	}

}
