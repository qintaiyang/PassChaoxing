package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Clazz2 implements Parcelable {
    public static final Parcelable.Creator<Clazz2> CREATOR = new C6950a();
    public String bbsid;
    public String chatid;

    /* renamed from: id */
    public String f21925id;
    public String invitecode;
    public int isfiled;
    public boolean isstart;
    public String name;
    public int state;
    public int studentcount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.Clazz2$a */
    public class C6950a implements Parcelable.Creator<Clazz2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Clazz2 createFromParcel(Parcel in2) {
            return new Clazz2(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Clazz2[] newArray(int size) {
            return new Clazz2[size];
        }
    }

    public Clazz2() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Clazz2(Parcel in2) {
        this.f21925id = in2.readString();
        this.name = in2.readString();
        this.state = in2.readInt();
        this.isstart = in2.readByte() != 0;
        this.isfiled = in2.readInt();
        this.chatid = in2.readString();
        this.bbsid = in2.readString();
        this.studentcount = in2.readInt();
        this.invitecode = in2.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f21925id);
        parcel.writeString(this.name);
        parcel.writeInt(this.state);
        parcel.writeByte(this.isstart ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isfiled);
        parcel.writeString(this.chatid);
        parcel.writeString(this.bbsid);
        parcel.writeInt(this.studentcount);
        parcel.writeString(this.invitecode);
    }
}
