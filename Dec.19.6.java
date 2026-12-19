    public static int nibbleInByte(int num){

        return ((num&0x0f)<<4 | (num&0xf0)>>4);
    }

    public static int findPivot(int left,int right,int []arr){

        int pivot = arr[right];
        int i = left;

        for(int j=left;j<=right;j++){

            if(arr[j]<pivot){

                //swap i and j then i++ for put less value lweft side and =>  right value 
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
            }
        }
