class User{
    int id;
    String name;
    long phone;
    Address a;
    DebitCard dc;
    CreaditCard cc;
   Upi up;
    User(int id,String name,long phone,DebitCard dc,CreaditCard cc,Upi up
        ){
        this.id=id;
        this.name=name;
        this.phone=phone;
        this.a=null;
        this.dc=dc;
       this.cc=cc;
       this.up=up;
    }
    public void setAddress(Address a) {
        this.a = a;
    }
}