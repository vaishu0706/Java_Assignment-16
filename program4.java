import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = row+1;
		for(int i=1; i<=(row*2-1); i++) {

			int col = 0;
			if(i<=row) {
				col = i;
				num--;
			} else {
				col = row*2-i;
				num++;
			}
		
		for(int j=1; j<=col; j++) {
		
			if(i<=row) {
				System.out.print(num+"\t");
			} else {
				System.out.print(num+"\t");
			}
		}
		System.out.println("");
		}
	}
}
