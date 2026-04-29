package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ActiveLinkItem implements Parcelable {
    public static final Parcelable.Creator<ActiveLinkItem> CREATOR = new C11243a();
    private String name;
    private boolean show;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.ActiveLinkItem$a */
    public class C11243a implements Parcelable.Creator<ActiveLinkItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveLinkItem createFromParcel(Parcel in2) {
            return new ActiveLinkItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActiveLinkItem[] newArray(int size) {
            return new ActiveLinkItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isShow() {
        return this.show;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShow(boolean show) {
        this.show = show;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "{name='" + this.name + "', show=" + this.show + ", url='" + this.url + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeByte(this.show ? (byte) 1 : (byte) 0);
        parcel.writeString(this.url);
    }

    public ActiveLinkItem(Parcel in2) {
        boolean z11;
        this.name = in2.readString();
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.show = z11;
        this.url = in2.readString();
    }
}
