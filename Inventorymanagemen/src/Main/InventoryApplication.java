package Main;

import java.io.IOException;

import Utility.MenuUtil;

public class InventoryApplication {

	public static void main(String[] args) {
		 
		try {
			MenuUtil menu = new MenuUtil();
			menu.showMainMenu();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
