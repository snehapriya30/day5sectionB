import java.util.Arrays;

public class Task1 {
    public static void main(String[] args) {
        int[] arr={-1,0,1,2,4,-1,-1};
        set<String>set=new linkedhastset<>();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                for(int k=j+1;k<arr.length;k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                        int[] temp={
                            arr[i],arr[j],arr[k]
                        };
                        Arrays.sort(temp);
                        set.add(Arrays.toString(temp));
                    }
                }
            }
        }
    }
    
}
