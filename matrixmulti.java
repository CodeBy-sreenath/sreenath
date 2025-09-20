
import java.util.*;
import java.io.*;
class matrixmulti
{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("enter the order -m1");
int m1=s.nextInt();
System.out.println("enter the order-n1");
int n1=s.nextInt();
System.out.println("enter the order-m2");
int m2=s.nextInt();
System.out.println("enter the order-n2");
int n2=s.nextInt();
if(n1!=m2)
{
System.out.println("no multiplication");
}
int A[][]=new int[m1][n1];
int B[][]=new int[m2][n2];
int C[][]=new int[m1][n2];
System.out.println("Read matrix A");
for(int i=0;i<m1;i++)
{
for(int j=0;j<n1;j++)
{
System.out.println("A["+i+"]=");
A[i][j]=s.nextInt();
}}
System.out.println("read matrix B");
for(int i=0;i<m2;i++)
{
for(int j=0;j<n2;j++)
{
System.out.println("A["+i+"]=");
B[i][j]=s.nextInt();
}}
for(int i=0;i<m1;i++)
{
for(int j=0;j<n2;j++)
{
C[i][j]=0;
for(int k=0;k<n2;k++)
{
C[i][j]+=A[i][k]*B[k][j];
}}}
System.out.println("Matrix A");
for(int i=0;i<m1;i++)
{
for(int j=0;j<n1;j++)
{
System.out.println(A[i][j]+"\t");
}
System.out.println();
}
System.out.println("Matrix B");
for(int i=0;i<m2;i++)
{
for(int j=0;j<n2;j++)
{
System.out.println(A[i][j]+"\t");
}
System.out.println();
}
System.out.println("Matrix c");
for(int i=0;i<m1;i++)
{
for(int j=0;j<n2;j++)
{
System.out.println(C[i][j]+"\t");
}
System.out.println();
}
}
}
