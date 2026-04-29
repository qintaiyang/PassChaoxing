package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttShareTeacherScreenData implements Parcelable {
    public static final Parcelable.Creator<AttShareTeacherScreenData> CREATOR = new C8287a();
    public static final int STUDENT_SHOW = 1;
    public static final int TEACHER_SHARE_SCRREN = 0;
    private String classId;
    private String courseId;
    private int ftType;
    private String rtsppath;
    private int rtspport;
    private int screenShareType;
    private ArrayList<String> teacherip;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData$a */
    public class C8287a implements Parcelable.Creator<AttShareTeacherScreenData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttShareTeacherScreenData createFromParcel(Parcel parcel) {
            return new AttShareTeacherScreenData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttShareTeacherScreenData[] newArray(int i11) {
            return new AttShareTeacherScreenData[i11];
        }
    }

    public AttShareTeacherScreenData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttShareTeacherScreenData(Parcel parcel) {
        this.classId = parcel.readString();
        this.courseId = parcel.readString();
        this.teacherip = parcel.createStringArrayList();
        this.rtspport = parcel.readInt();
        this.rtsppath = parcel.readString();
        this.screenShareType = parcel.readInt();
        this.uid = parcel.readString();
        this.ftType = parcel.readInt();
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public int getFtType() {
        return this.ftType;
    }

    public String getRtsppath() {
        return this.rtsppath;
    }

    public int getRtspport() {
        return this.rtspport;
    }

    public int getScreenShareType() {
        return this.screenShareType;
    }

    public ArrayList<String> getTeacherip() {
        return this.teacherip;
    }

    public String getUid() {
        return this.uid;
    }

    public void setClassId(String str) {
        this.classId = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setFtType(int i11) {
        this.ftType = i11;
    }

    public void setRtsppath(String str) {
        this.rtsppath = str;
    }

    public void setRtspport(int i11) {
        this.rtspport = i11;
    }

    public void setScreenShareType(int i11) {
        this.screenShareType = i11;
    }

    public void setTeacherip(ArrayList<String> arrayList) {
        this.teacherip = arrayList;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.classId);
        parcel.writeString(this.courseId);
        parcel.writeStringList(this.teacherip);
        parcel.writeInt(this.rtspport);
        parcel.writeString(this.rtsppath);
        parcel.writeInt(this.screenShareType);
        parcel.writeString(this.uid);
        parcel.writeInt(this.ftType);
    }
}
