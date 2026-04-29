package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetClass implements Parcelable {
    public static final Parcelable.Creator<MeetClass> CREATOR = new C11256a();
    public String chatId;
    public String classId;
    public String className;
    public int clazzMemberRole;
    public String courseId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetClass$a */
    public class C11256a implements Parcelable.Creator<MeetClass> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetClass createFromParcel(Parcel in2) {
            return new MeetClass(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetClass[] newArray(int size) {
            return new MeetClass[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MeetClass{chatId='" + this.chatId + "', classId='" + this.classId + "', className='" + this.className + "', courseId='" + this.courseId + "', clazzMemberRole=" + this.clazzMemberRole + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.chatId);
        dest.writeString(this.classId);
        dest.writeString(this.className);
        dest.writeString(this.courseId);
        dest.writeInt(this.clazzMemberRole);
    }

    public MeetClass(Parcel in2) {
        this.chatId = in2.readString();
        this.classId = in2.readString();
        this.className = in2.readString();
        this.courseId = in2.readString();
        this.clazzMemberRole = in2.readInt();
    }
}
