package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NameListBean implements Parcelable {
    public static final Parcelable.Creator<NameListBean> CREATOR = new C13554a();
    private String name;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NameListBean$a */
    public class C13554a implements Parcelable.Creator<NameListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NameListBean createFromParcel(Parcel source) {
            return new NameListBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NameListBean[] newArray(int size) {
            return new NameListBean[size];
        }
    }

    public NameListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NameListBean(Parcel in2) {
        this.name = in2.readString();
        this.puid = in2.readString();
    }

    public String getName() {
        return this.name;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.puid);
    }

    public void readFromParcel(Parcel source) {
        this.name = source.readString();
        this.puid = source.readString();
    }
}
