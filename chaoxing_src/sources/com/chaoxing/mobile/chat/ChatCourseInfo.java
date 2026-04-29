package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import p1101xw.InterfaceC41489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatCourseInfo extends AttCourseInfo {
    public static final Parcelable.Creator<ChatCourseInfo> CREATOR = new C8529a();

    @InterfaceC41489a
    private String chatid;

    @InterfaceC41489a
    private int classscore;

    @InterfaceC41489a
    private String clazzName;

    @InterfaceC41489a
    private String courseSquareUrl;

    @InterfaceC41489a
    private int isCourseSquare;

    @InterfaceC41489a
    private int isMirror;

    @InterfaceC41489a
    private boolean isTeacher;
    private int role;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatCourseInfo$a */
    public class C8529a implements Parcelable.Creator<ChatCourseInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatCourseInfo createFromParcel(Parcel source) {
            return new ChatCourseInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatCourseInfo[] newArray(int size) {
            return new ChatCourseInfo[size];
        }
    }

    public ChatCourseInfo() {
        this.isTeacher = false;
    }

    @Override // com.chaoxing.mobile.attachment.bean.AttCourseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChatid() {
        return this.chatid;
    }

    public int getClassscore() {
        return this.classscore;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public String getCourseSquareUrl() {
        return this.courseSquareUrl;
    }

    public int getIsCourseSquare() {
        return this.isCourseSquare;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public int getRole() {
        return this.role;
    }

    public boolean isTeacher() {
        return this.isTeacher;
    }

    public void setChatid(String chatid) {
        this.chatid = chatid;
    }

    public void setClassscore(int classscore) {
        this.classscore = classscore;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setCourseSquareUrl(String courseSquareUrl) {
        this.courseSquareUrl = courseSquareUrl;
    }

    public void setIsCourseSquare(int isCourseSquare) {
        this.isCourseSquare = isCourseSquare;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setIsTeacher(boolean isTeacher) {
        this.isTeacher = isTeacher;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public ChatCourseInfo(Parcel in2) {
        super(in2);
        this.isTeacher = false;
        this.chatid = in2.readString();
        this.isTeacher = in2.readByte() != 0;
        this.classscore = in2.readInt();
        this.clazzName = in2.readString();
        this.isMirror = in2.readInt();
        this.isCourseSquare = in2.readInt();
        this.courseSquareUrl = in2.readString();
        this.role = in2.readInt();
    }

    @Override // com.chaoxing.mobile.attachment.bean.AttCourseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.chatid);
        parcel.writeByte(this.isTeacher ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.classscore);
        parcel.writeString(this.clazzName);
        parcel.writeInt(this.isMirror);
        parcel.writeInt(this.isCourseSquare);
        parcel.writeString(this.courseSquareUrl);
        parcel.writeInt(this.role);
    }
}
