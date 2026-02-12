class siconstructor {
    int p,r,t;
    //constructor
    siconstructor(int p, int r, int t)
    {
        this.p=p;
        this.r=r;
        this.t=t;
    }
    void calculate(){
        int si= (p*r*t)/100;
        System.out.println("SI="+ si);
    }
    public static void main(String[] args) {
        siconstructor i= new siconstructor(500,10,5);
        i.calculate();
    }
}
