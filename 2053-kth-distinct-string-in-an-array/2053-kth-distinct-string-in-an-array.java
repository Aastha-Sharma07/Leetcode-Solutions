class Solution {
    public String kthDistinct(String[] arr, int k) {
        String[] result = new String[arr.length];
        for(int i=0;i<arr.length;i++){
            result[i] = arr[i];
        }
        for(int i=0; i<arr.length-1;i++){
            String target = arr[i];
            for(int j=i+1; j<arr.length; j++){
                if(target.equals(arr[j])){
                    result[i] = "";
                    result[j] = "";
                }
            }
        }
        for(int i=0; i<arr.length; i++){
            if(!result[i].equals("")){
                k--;
                if(k==0){
                    return result[i];
                }
            }
        }
        return "";
    }
}