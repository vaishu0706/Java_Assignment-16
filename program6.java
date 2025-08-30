import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=(row*2-1); i++) {


			int col = 0;
			if(i<=row) {
				col = row-i;
			} else {
				col = i-row;
			}
			for(int sp=1; sp<=col ; sp++) {
				System.out.print("\t");
			}

		if(i<=row) {
			col = i;
		} else {
			col = row*2-i;
		}

		for(int j=1; j<=col; j++) {
			System.out.print(j+"\t");
		}
		System.out.println("");
		}
	}
}

