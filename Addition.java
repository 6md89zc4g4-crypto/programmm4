import java.util.scanner;
class Addition{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter the size of arrays:");
int n=sc.nextInt();
int[][]A=new int[n][n];
int[][]B=new int[n][n];
int[][]C=new int[n][n];
System.out.println("Enter the elements of Matrix A:");
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
A[i][j]=sc.nextInt();
}
}
System.out.println("Enter the elements of Matrix B:");
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
B[i][j]=sc.nextInt();
}
}
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
C[i][j]=A[i][j]+B[i][j];
}
}
System.out.println("Matrix C(A+B):");
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
System.out.print(C[i][j]+"");
}
System.out.print(C[i][j]+"");
}
System.out.println();
}
sc.close();
}
}



