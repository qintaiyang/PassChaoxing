package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CateInfo implements Parcelable {
    public static final Parcelable.Creator<CateInfo> CREATOR = new C25882a();
    protected String cId;
    protected String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.CateInfo$a */
    public class C25882a implements Parcelable.Creator<CateInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CateInfo createFromParcel(Parcel source) {
            return new CateInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CateInfo[] newArray(int size) {
            return new CateInfo[size];
        }
    }

    public CateInfo(Parcel source) {
        this.cId = source.readString();
        this.name = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getcId() {
        return this.cId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setcId(String cId) {
        this.cId = cId;
    }

    public String toString() {
        return "[CateInfo: cId=" + this.cId + ", name=" + this.name + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cId);
        dest.writeString(this.name);
    }

    public CateInfo() {
    }
}
