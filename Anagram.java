import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        anagram(str1, str2);
    }
    static void anagram(String x, String y){
        int hash[] = new int[26];
        for(int i=0; i<x.length(); i++){
            char ch = x.charAt(i);
            if(ch>='A' && ch<='Z'){
                ch = (char)(ch+32);
            }
            if(ch>='a' && ch<='z'){
                hash[ch-'a']++;
            }
        }
        for(int i=0; i<y.length(); i++){
            char ch = y.charAt(i);
            if(ch>='A' && ch<='Z'){
                ch = (char)(ch+32);
            }
            if(ch>='a' && ch<='z'){
                hash[ch-'a']--;
            }
        }
        boolean flag=true;
        for(int j=0;j<26;j++){
            if(hash[j]!=0){
                flag=false;
                break;
            }
        }
        if(flag)
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}