import java.util.HashMap;

public class CountCharacterOccurance_05 {
    public static void main(String[] args) {
        String input = "success";
        //s3u1c2e1

        HashMap<Character , Integer> hash = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            // if key present
            if (hash.get(input.charAt(i))!=null){
                hash.put( input.charAt(i) ,hash.get(input.charAt(i)) + 1);
            }else{
                hash.put( input.charAt(i) , 1);
            }
        }

//        System.out.println(hash);

//        List<Integer> collect = hash.entrySet()
//                .stream()
//                .map(entry -> entry.getKey() + entry.getValue()).collect(Collectors.toList());
        hash.entrySet()
                .stream()
                .forEach(entry->{
                    System.out.print(entry.getKey()+""+ entry.getValue());
                });
//        System.out.println(collect);

    }
}
