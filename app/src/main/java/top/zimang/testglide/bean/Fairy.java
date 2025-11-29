package top.zimang.testglide.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import top.zimang.testglide.constants.Constants;

public class Fairy {
    private int fairyId;

    public int getFairyId() {
        return fairyId;
    }

    public void setFairyId(int fairyId) {
        this.fairyId = fairyId;
    }

    @Override
    public String toString() {
        return "Fairy{" +
                "fairyId=" + fairyId +
                '}';
    }

    public static List<Fairy> getRandonFairyList(){
        List<Fairy> fairyList = new ArrayList<>();
        Random random = new Random();

        // 先生成 10 个随机 Fairy
        for (int i = 0; i < 11; i++) {
            Fairy fairy = new Fairy();
            fairy.setFairyId(random.nextInt(100)); // 0~99 随机，可调节
            fairyList.add(fairy);
        }

        // 随机选一个位置，把指定 fairyId 放进去
        int pos = random.nextInt(fairyList.size()-1);
        fairyList.get(pos).setFairyId(Constants.TARGET);
        fairyList.get(fairyList.size()-1).setFairyId(Constants.TARGET1);
        return fairyList;
    }
}
