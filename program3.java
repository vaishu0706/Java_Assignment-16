import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=(row*2-1); i++) {

			int col = 0;
			if(i<=row){
				col = i;
			} else {
				col = row*2-i;
			}
		int num = col;
		for(int j=1; j<=col; j++) {
			System.out.print(num--+"\t");
		}
		System.out.println("");
		}
	}
}
