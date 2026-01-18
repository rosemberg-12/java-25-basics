void main(){
    int[] array= new int[5];
    processArray(array);
    printArray(array);

    int[] arrayInline= {9,8,7};
    printArray(arrayInline);
}

void processArray(int[] array){
    for(int i=0;i<array.length;i++){
        array[i]=i+1;
    }
}

void printArray(int[] array){
    IO.println("The length is - "+array.length);
    for (int value: array){
        IO.println(value);
    }
}