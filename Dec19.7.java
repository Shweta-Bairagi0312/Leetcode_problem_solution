    public static void swap(int left,int right,int arr[]){

        while (left<=right) {
            
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
    public static void leftRotation(int arr[],int d){

        int n = arr.length;
        d = d%n;

        swap(0,d-1,arr);
        swap(d,n-1,arr);
        swap(0,n-1,arr);
    }

    public static void rightRotation(int arr[],int d){

        int n = arr.length;
        d = d%n;

        swap(0,n-d-1,arr);
        swap(n-d,n-1,arr);
        swap(0,n-1,arr);
    }
