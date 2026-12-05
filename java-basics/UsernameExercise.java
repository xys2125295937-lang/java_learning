import java.util.List;

public class UsernameExercise {

    public static boolean usernameExists(List<String> usernames, String target) {
        // 遍历列表，判断用户名是否存在
        for(String username : usernames){
            if(username.equals(target)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<String> usernames = List.of("alice", "bob", "张三");

        System.out.println(usernameExists(usernames, "bob"));  // 应输出 true
        System.out.println(usernameExists(usernames, "tom"));  // 应输出 false
        System.out.println(usernameExists(usernames, "张三")); // 应输出 true
    }
}
