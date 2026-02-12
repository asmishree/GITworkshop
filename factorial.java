//write a class factorial with data member n . member function fact() and print the factorial of a number
 class factorial {
    int n=5,i, val=1;
    void fact(){
        for(i=1;i<=n;i++)
            val=val*i;
        System.out.println("the Factorial of "+ n +" is ="+val);
    }

    public static void main(String[] args) {
    factorial obj= new factorial();
    obj.fact(); 
  }}
