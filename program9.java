import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = row-1;
		int val = 0;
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
		int num2 = num;
		int val2 = val;
		if(i<=row) {
			col = i;
			num2--;
		} else {
			col = row*2-i;
			num2++;
		}

		for(int j=1; j<=col; j++) {
			
			if(i<=row){
				System.out.print(num2+++"\t");
			} else {
				System.out.print(num2+"\t");
				//val2++;
			}
		}
		System.out.println("");
		num--;
		//val++;
		}
	}
}


