package binaryseach;
public class LowerBound {

    public static int findLower(int[] arr,int target)
    {
           int len = arr.length;
           int index = -1;
           for(int i=0;i<len;i++)
            {
                  if(arr[i]>=target)
                  {
                     index = i;
                     break;
                  }
            }  

            return index;
    }

    public static void main(String[] args) {
           int arr[] = {3,5,8,15,19};
           int target = 9;
             System.out.println(findLower(arr,target));
    }
}
