package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageStudent implements Parcelable {
    public static final Parcelable.Creator<ClassManageStudent> CREATOR = new C12282a();
    private int addScore;
    private int averageWork;
    private String img;
    private float integral;
    private boolean isGroupLeader;
    private String loginName;
    private String name;
    private String personId;
    private int role;
    private int type;
    private String uid;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.ClassManageStudent$a */
    public class C12282a implements Parcelable.Creator<ClassManageStudent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassManageStudent createFromParcel(Parcel in2) {
            return new ClassManageStudent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassManageStudent[] newArray(int size) {
            return new ClassManageStudent[size];
        }
    }

    public ClassManageStudent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassManageStudent(Parcel in2) {
        this.addScore = in2.readInt();
        this.img = in2.readString();
        this.integral = in2.readFloat();
        this.loginName = in2.readString();
        this.name = in2.readString();
        this.uid = in2.readString();
        this.averageWork = in2.readInt();
        this.personId = in2.readString();
        this.url = in2.readString();
        this.type = in2.readInt();
        this.role = in2.readInt();
        this.isGroupLeader = in2.readByte() != 0;
    }

    public int getAddScore() {
        return this.addScore;
    }

    public int getAverageWork() {
        return this.averageWork;
    }

    public String getImg() {
        return this.img;
    }

    public float getIntegral() {
        return this.integral;
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getName() {
        return this.name;
    }

    public String getPersonId() {
        return this.personId;
    }

    public int getRole() {
        return this.role;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isGroupLeader() {
        return this.isGroupLeader;
    }

    public void setAddScore(int addScore) {
        this.addScore = addScore;
    }

    public void setAverageWork(int averageWork) {
        this.averageWork = averageWork;
    }

    public void setGroupLeader(boolean groupLeader) {
        this.isGroupLeader = groupLeader;
    }

    public void setImg(String imhg) {
        this.img = imhg;
    }

    public void setIntegral(float integral) {
        this.integral = integral;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.addScore);
        parcel.writeString(this.img);
        parcel.writeFloat(this.integral);
        parcel.writeString(this.loginName);
        parcel.writeString(this.name);
        parcel.writeString(this.uid);
        parcel.writeInt(this.averageWork);
        parcel.writeString(this.personId);
        parcel.writeString(this.url);
        parcel.writeInt(this.type);
        parcel.writeInt(this.role);
        parcel.writeByte(this.isGroupLeader ? (byte) 1 : (byte) 0);
    }
}
