package com.chaoxing.aicore.xuegong.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StudentAffairsRobot implements Parcelable {
    public static final Parcelable.Creator<StudentAffairsRobot> CREATOR = new C5944a();
    private String appId;
    private String appKey;
    private String avatar;
    private int focusFlag;
    private int openType;
    private String robotId;
    private String robotName;
    private int robotType;
    private String webURL;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.xuegong.model.StudentAffairsRobot$a */
    public class C5944a implements Parcelable.Creator<StudentAffairsRobot> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentAffairsRobot createFromParcel(Parcel in2) {
            return new StudentAffairsRobot(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentAffairsRobot[] newArray(int size) {
            return new StudentAffairsRobot[size];
        }
    }

    public StudentAffairsRobot() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (o11 != null && getClass() == o11.getClass()) {
            StudentAffairsRobot studentAffairsRobot = (StudentAffairsRobot) o11;
            if (Objects.equals(this.appId, studentAffairsRobot.appId) && Objects.equals(this.appKey, studentAffairsRobot.appKey) && Objects.equals(this.robotId, studentAffairsRobot.robotId)) {
                return true;
            }
        }
        return false;
    }

    public StudentAffairsRobot(Parcel in2) {
        this.appId = in2.readString();
        this.appKey = in2.readString();
        this.robotId = in2.readString();
        this.avatar = in2.readString();
        this.robotName = in2.readString();
        this.robotType = in2.readInt();
        this.webURL = in2.readString();
        this.focusFlag = in2.readInt();
        this.openType = in2.readInt();
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getFocusFlag() {
        return this.focusFlag;
    }

    public int getOpenType() {
        return this.openType;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getRobotName() {
        return this.robotName;
    }

    public int getRobotType() {
        return this.robotType;
    }

    public String getWebURL() {
        return this.webURL;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setFocusFlag(int focusFlag) {
        this.focusFlag = focusFlag;
    }

    public void setOpenType(int openType) {
        this.openType = openType;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public void setRobotType(int robotType) {
        this.robotType = robotType;
    }

    public void setWebURL(String webURL) {
        this.webURL = webURL;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.appId);
        dest.writeString(this.appKey);
        dest.writeString(this.robotId);
        dest.writeString(this.avatar);
        dest.writeString(this.robotName);
        dest.writeInt(this.robotType);
        dest.writeString(this.webURL);
        dest.writeInt(this.focusFlag);
        dest.writeInt(this.openType);
    }
}
