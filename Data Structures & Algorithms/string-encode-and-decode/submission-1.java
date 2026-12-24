class Solution {

    public String encode(List<String> strs) {
        if(strs.isEmpty() || strs==null)
            return "";
        StringBuilder sb=new StringBuilder();
        for(String str:strs){
            sb.append(str.length()).append('#').append(str);
        }
        System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str.length()==0)
            return new ArrayList<>();
        List<String> strList=new ArrayList<String>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
            int len=Integer.parseInt(str.substring(i,j));
            i=j+1;
            j=i+len;
            strList.add(str.substring(i,j));
            i=j;
        }
        return strList;
    }
}
