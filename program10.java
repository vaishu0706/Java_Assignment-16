import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();
		int num = row;
		int num2 = row+1;
		for(int i=1; i<=(row*2-1); i++) {

			int col = 0;
			if(i<=row){
				col = row-i;

			} else {
				col = i-row;
			}

			for(int sp=1; sp<=col; sp++) {
				System.out.print("\t");
			}
		int n = 0;
		if(i<=row) {
			col = i;
			n = 64+num;
		} else {
			col = row*2-i;
			n = 65 + num2;
		}

		for(int j=1; j<=col; j++) {
			
				System.out.print((char)n+++"\t");
	
		}
		System.out.println("");
		num--;
		//num2--;

		}
	}
}



