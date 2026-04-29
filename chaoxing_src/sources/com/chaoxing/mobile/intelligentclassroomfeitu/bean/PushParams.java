package com.chaoxing.mobile.intelligentclassroomfeitu.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PushParams implements Parcelable {
    public static final Parcelable.Creator<PushParams> CREATOR = new C16228a();
    private int audioType;
    private String classId;
    private int command;
    private String connectCode;
    private String courseId;

    /* renamed from: ip */
    private String f58074ip;
    private int port;
    private String screenName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams$a */
    public class C16228a implements Parcelable.Creator<PushParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PushParams createFromParcel(Parcel source) {
            return new PushParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PushParams[] newArray(int size) {
            return new PushParams[size];
        }
    }

    public PushParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PushParams(PushParams pushParams) {
        this.f58074ip = pushParams.f58074ip;
        this.port = pushParams.port;
        this.classId = pushParams.classId;
        this.courseId = pushParams.courseId;
        this.command = pushParams.command;
        this.audioType = pushParams.audioType;
        this.screenName = pushParams.screenName;
        this.connectCode = pushParams.connectCode;
    }

    public int getAudioType() {
        return this.audioType;
    }

    public String getClassId() {
        return this.classId;
    }

    public int getCommand() {
        return this.command;
    }

    public String getConnectCode() {
        return this.connectCode;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getIp() {
        return this.f58074ip;
    }

    public int getPort() {
        return this.port;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public void setAudioType(int audioType) {
        this.audioType = audioType;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    public void setConnectCode(String connectCode) {
        this.connectCode = connectCode;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setIp(String ip2) {
        this.f58074ip = ip2;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f58074ip);
        dest.writeInt(this.port);
        dest.writeString(this.classId);
        dest.writeString(this.courseId);
        dest.writeInt(this.command);
        dest.writeInt(this.audioType);
        dest.writeString(this.screenName);
        dest.writeString(this.connectCode);
    }

    public PushParams(Parcel in2) {
        this.f58074ip = in2.readString();
        this.port = in2.readInt();
        this.classId = in2.readString();
        this.courseId = in2.readString();
        this.command = in2.readInt();
        this.audioType = in2.readInt();
        this.screenName = in2.readString();
        this.connectCode = in2.readString();
    }
}
