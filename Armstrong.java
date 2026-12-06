import java.io.*;
class Armstrong{
public static void main(String []args){
int n=153;
int temp=n;
int Sum=0;
while(n>0){
int digit=n%10;
Sum=Sum+(digit*digit*digit);
n=n/10;
}
if(temp==Sum){
System.out.println(temp);
}
}
}