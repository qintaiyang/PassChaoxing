package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineWay implements Parcelable {
    public static final Parcelable.Creator<OnlineWay> CREATOR = new C11546a();
    private int onlineType;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.OnlineWay$a */
    public class C11546a implements Parcelable.Creator<OnlineWay> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OnlineWay createFromParcel(Parcel in2) {
            return new OnlineWay(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OnlineWay[] newArray(int size) {
            return new OnlineWay[size];
        }
    }

    public OnlineWay() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OnlineWay(Parcel in2) {
        this.onlineType = in2.readInt();
        this.title = in2.readString();
    }

    public int getOnlineType() {
        return this.onlineType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setOnlineType(int onlineType) {
        this.onlineType = onlineType;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.onlineType);
        dest.writeString(this.title);
    }
}
