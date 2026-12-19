    public static int hourGlass(int grid[][]){

        int row = grid.length;
        int col = grid[0].length;

        if(row<3 || col<3){
            return -1;
        }

        int maxProduct = Integer.MIN_VALUE;

        for(int i=0;i<row-2;i++){

            for(int j=0;j<col-2;j++){

                int currProduct = grid[i][j] + grid[i][j+1]+grid[i][j+2] +
                                  grid[i+1][j+1] +
                                  grid[i+2][j]+grid[i+2][j+1]+grid[i+2][j+2];
                
                maxProduct = Math.max(maxProduct,currProduct);
            }
        }

        return maxProduct;
    }
