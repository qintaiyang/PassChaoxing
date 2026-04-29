package com.chaoxing.study.contacts.coursebean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StudentClassMember implements Parcelable {
    public static final Parcelable.Creator<StudentClassMember> CREATOR = new C24167a();
    private int addScore;
    private int averageWork;
    private String img;
    private int integral;
    private String loginName;
    private String name;
    private String personId;
    private int role;
    private int type;
    private String uid;
    private String url;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.coursebean.StudentClassMember$a */
    public class C24167a implements Parcelable.Creator<StudentClassMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentClassMember createFromParcel(Parcel in2) {
            return new StudentClassMember(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentClassMember[] newArray(int size) {
            return new StudentClassMember[size];
        }
    }

    public StudentClassMember() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentClassMember(Parcel in2) {
        this.addScore = in2.readInt();
        this.img = in2.readString();
        this.role = in2.readInt();
        this.integral = in2.readInt();
        this.loginName = in2.readString();
        this.name = in2.readString();
        this.uid = in2.readString();
        this.userId = in2.readString();
        this.averageWork = in2.readInt();
        this.personId = in2.readString();
        this.url = in2.readString();
        this.type = in2.readInt();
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

    public int getIntegral() {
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

    public String getUserId() {
        return this.userId;
    }

    public void setAddScore(int addScore) {
        this.addScore = addScore;
    }

    public void setAverageWork(int averageWork) {
        this.averageWork = averageWork;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setIntegral(int integral) {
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

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.addScore);
        dest.writeString(this.img);
        dest.writeInt(this.role);
        dest.writeInt(this.integral);
        dest.writeString(this.loginName);
        dest.writeString(this.name);
        dest.writeString(this.uid);
        dest.writeString(this.userId);
        dest.writeInt(this.averageWork);
        dest.writeString(this.personId);
        dest.writeString(this.url);
        dest.writeInt(this.type);
    }
}
