package Tasks.TaskTwo;

import com.google.gson.Gson;

import java.io.IOException;

public class TaskTwo {

    public static void main() throws IOException {
        String lastLikeInfoStr = "{ \"user\": \"Алексей\", \"hours\": 12, \"minutes\": 30}";

        // код для десериализации
        Gson gson = new Gson();
        LastLikeInfo lastLikeInfo = gson.fromJson(lastLikeInfoStr, LastLikeInfo.class);

        LikesInfo likesInfo = new LikesInfo();
        likesInfo.setRepostsCount(10);
        likesInfo.setHasOwnerLiked(true);
        likesInfo.setLikes(new Like[]{
                new Like("Алексей", "http://example.com/avatars/aleksey.jpg"),
                new Like("Елена", "http://example.com/avatars/elena.jpg"),
                new Like("Света", "http://example.com/avatars/sveta.jpg"),
        });

        likesInfo.setLastLikeInfo(lastLikeInfo);

        // код сериализации и вывода на экран
        String serialized = gson.toJson(likesInfo);
        System.out.println(serialized);
    }
}
