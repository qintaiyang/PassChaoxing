package com.chaoxing.aicore.platform.robot.model;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotInfo implements Serializable {
    private String avatar;
    private String robotNickname;
    private List<String> welText;
    private String welcomeList;

    public String getAvatar() {
        return this.avatar;
    }

    public String getRobotNickname() {
        return this.robotNickname;
    }

    public List<String> getWelText() {
        return this.welText;
    }

    public String getWelcomeList() {
        return this.welcomeList;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setRobotNickname(String robotNickname) {
        this.robotNickname = robotNickname;
    }

    public void setWelText(List<String> welText) {
        this.welText = welText;
    }

    public void setWelcomeList(String welcomeList) {
        this.welcomeList = welcomeList;
    }
}
