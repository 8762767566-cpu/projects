class recursionremvdupli{
    public static void remv(String str,int index,String newstr){
        if(index==str.length()){
            System.out.println(newstr);
            return;
        }
        char currchar=str.charAt(index);
        if(newstr.length()==0 || newstr.charAt(newstr.length()-1)!=currchar){
            remv(str,index+1,newstr+currchar);
        }else{
            remv(str,index+1,newstr);
        }
    }
    public static void main(String args[]){
        String str="aaabbbccdaa";
        remv(str,0,"");
    }
    
    
}
