public class Rotate {
    public static void main(String[] args){
        int[][] arr={{1,2 ,3},
                {4,5,6},{7,8,9}};
        arrayRotate(arr);
        for(int k=0;k<arr.length;k++){
            for(int l=0;l<arr[0].length;l++){
                System.out.print(arr[k][l]+" ");
            }
            System.out.println();

        }

    }
    public static void arrayRotate(int[] [] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int temp=arr[i][j];
               arr[i][j]=arr[j][i];
               arr[j][i]=temp;

            }
        }
        for(int x=0;x<arr.length;x++) {
            int i = 0;
                int j = arr.length - 1;

                while(i<j) {

                    int temp = arr[x][i];
                    arr[x][i] = arr[x][j];
                    arr[x][j] = temp;
                    i++;
                    j--;
                }
            }
        }
int max=Integer.MAX_VALUE;

    }

