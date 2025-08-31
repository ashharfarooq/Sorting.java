public class Selectionsort{
	public static void main(String[] args){
		int[] num ={1,5,3,7,2,8,10};
	for(int i=0;i<num.length;i++){
		int minindex =i;
		for(int j=i+1;j<num.length;j++){
	if(num[j]<num[minindex]){
minindex=j;
}
}
int temp = num[minindex];
num[minindex]=num[i];
num[i]=temp;
}
for(int i=0;i<num.length;i++){
System.out.println(num[i] + " ");
} 

}
}