package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClassTheme implements Parcelable {
    public static final Parcelable.Creator<ClassTheme> CREATOR = new C8547a();
    private String chatId;
    private int ctId;
    private long endTime;
    private int result;
    private long startTime;
    private int status;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ClassTheme$a */
    public class C8547a implements Parcelable.Creator<ClassTheme> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassTheme createFromParcel(Parcel source) {
            return new ClassTheme(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassTheme[] newArray(int size) {
            return new ClassTheme[size];
        }
    }

    public ClassTheme() {
        this.status = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChatId() {
        return this.chatId;
    }

    public int getCtId() {
        return this.ctId;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getResult() {
        return this.result;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUid() {
        return this.uid;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setCtId(int ctId) {
        this.ctId = ctId;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.chatId);
        dest.writeInt(this.ctId);
        dest.writeInt(this.result);
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
        dest.writeInt(this.status);
        dest.writeString(this.uid);
    }

    public ClassTheme(Parcel in2) {
        this.status = -1;
        this.chatId = in2.readString();
        this.ctId = in2.readInt();
        this.result = in2.readInt();
        this.startTime = in2.readLong();
        this.endTime = in2.readLong();
        this.status = in2.readInt();
        this.uid = in2.readString();
    }
}
