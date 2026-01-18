void main(){
    int[][] values= new int[6][];
    IO.println("The length is - "+values.length);

    populateMatrix(values);
    printMatrix(values);
}

void populateMatrix(int[][] values){
    for (int row=0; row<values.length; row++){
        values[row]=new int[row+1];
        for (int col=0; col<values[row].length; col++){
            values[row][col]=9;
        }
    }
}

void printMatrix(int [][] values){
    for (int i=0; i<values.length; i++){
        for (int j=0; j<values[i].length; j++){
            IO.print(values[i][j]);
        }
        IO.println();
    }
}