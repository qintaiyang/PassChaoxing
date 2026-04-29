package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ForwardSetting implements Parcelable {
    public static final Parcelable.Creator<ForwardSetting> CREATOR = new C8292a();
    private String bbsid;
    private String chapterid;
    private String chatid;
    private CourseList course;

    /* renamed from: id */
    private String f27085id;
    private int isretire;
    private boolean isstart;
    private int isthirdaq;
    private int state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.ForwardSetting$a */
    public class C8292a implements Parcelable.Creator<ForwardSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardSetting createFromParcel(Parcel parcel) {
            return new ForwardSetting(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardSetting[] newArray(int i11) {
            return new ForwardSetting[i11];
        }
    }

    public ForwardSetting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardSetting(Parcel parcel) {
        this.bbsid = parcel.readString();
        this.chatid = parcel.readString();
        this.f27085id = parcel.readString();
        this.isretire = parcel.readInt();
        this.isstart = parcel.readByte() != 0;
        this.isthirdaq = parcel.readInt();
        this.state = parcel.readInt();
        this.chapterid = parcel.readString();
        this.course = (CourseList) parcel.readParcelable(CourseList.class.getClassLoader());
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getChapterid() {
        return this.chapterid;
    }

    public String getChatid() {
        return this.chatid;
    }

    public CourseList getCourse() {
        return this.course;
    }

    public String getId() {
        return this.f27085id;
    }

    public int getIsretire() {
        return this.isretire;
    }

    public int getIsthirdaq() {
        return this.isthirdaq;
    }

    public int getState() {
        return this.state;
    }

    public boolean isstart() {
        return this.isstart;
    }

    public void setBbsid(String str) {
        this.bbsid = str;
    }

    public void setChapterid(String str) {
        this.chapterid = str;
    }

    public void setChatid(String str) {
        this.chatid = str;
    }

    public void setCourse(CourseList courseList) {
        this.course = courseList;
    }

    public void setId(String str) {
        this.f27085id = str;
    }

    public void setIsretire(int i11) {
        this.isretire = i11;
    }

    public void setIsstart(boolean z11) {
        this.isstart = z11;
    }

    public void setIsthirdaq(int i11) {
        this.isthirdaq = i11;
    }

    public void setState(int i11) {
        this.state = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bbsid);
        parcel.writeString(this.chatid);
        parcel.writeString(this.f27085id);
        parcel.writeInt(this.isretire);
        parcel.writeByte(this.isstart ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isthirdaq);
        parcel.writeInt(this.state);
        parcel.writeString(this.chapterid);
        parcel.writeParcelable(this.course, i11);
    }
}
