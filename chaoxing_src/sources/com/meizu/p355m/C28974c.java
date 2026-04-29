package com.meizu.p355m;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushsdk.handler.MessageV3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28974c implements Parcelable {
    public static final Parcelable.Creator<C28974c> CREATOR = new a();

    /* renamed from: a */
    private MessageV3 f109023a;

    /* renamed from: b */
    private String f109024b;

    /* renamed from: c */
    private int f109025c;

    /* renamed from: d */
    private int f109026d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.c$a */
    public class a implements Parcelable.Creator<C28974c> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28974c createFromParcel(Parcel parcel) {
            return new C28974c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C28974c[] newArray(int i11) {
            return new C28974c[i11];
        }
    }

    public C28974c(Parcel parcel) {
        this.f109023a = (MessageV3) parcel.readParcelable(MessageV3.class.getClassLoader());
        this.f109024b = parcel.readString();
        this.f109025c = parcel.readInt();
        this.f109026d = parcel.readInt();
    }

    /* renamed from: a */
    public MessageV3 m115936a() {
        return this.f109023a;
    }

    /* renamed from: b */
    public int m115939b() {
        return this.f109025c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C28974c(MessageV3 messageV3) {
        this.f109023a = messageV3;
    }

    /* renamed from: a */
    public void m115937a(int i11) {
        this.f109025c = i11;
    }

    /* renamed from: b */
    public void m115940b(int i11) {
        this.f109026d = i11;
    }

    /* renamed from: c */
    public int m115941c() {
        return this.f109026d;
    }

    public String toString() {
        return "NotificationState{messageV3=" + this.f109023a + ", notificationPkg='" + this.f109024b + "', notificationId='" + this.f109025c + "', state='" + this.f109026d + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f109023a, i11);
        parcel.writeString(this.f109024b);
        parcel.writeInt(this.f109025c);
        parcel.writeInt(this.f109026d);
    }

    /* renamed from: a */
    public void m115938a(String str) {
        this.f109024b = str;
    }
}
