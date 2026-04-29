package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ExternalReadListInfo implements Parcelable {
    public static final Parcelable.Creator<ExternalReadListInfo> CREATOR = new C19028a();
    private String configSort;
    private int count;
    private String icon;

    /* renamed from: id */
    private int f69645id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ExternalReadListInfo$a */
    public class C19028a implements Parcelable.Creator<ExternalReadListInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExternalReadListInfo createFromParcel(Parcel source) {
            return new ExternalReadListInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExternalReadListInfo[] newArray(int size) {
            return new ExternalReadListInfo[size];
        }
    }

    public ExternalReadListInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExternalReadListInfo(Parcel in2) {
        this.configSort = in2.readString();
        this.count = in2.readInt();
        this.icon = in2.readString();
        this.f69645id = in2.readInt();
        this.name = in2.readString();
    }

    public String getConfigSort() {
        return this.configSort;
    }

    public int getCount() {
        return this.count;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f69645id;
    }

    public String getName() {
        return this.name;
    }

    public void setConfigSort(String pConfigSort) {
        this.configSort = pConfigSort;
    }

    public void setCount(int pCount) {
        this.count = pCount;
    }

    public void setIcon(String pIcon) {
        this.icon = pIcon;
    }

    public void setId(int pId) {
        this.f69645id = pId;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.configSort);
        dest.writeInt(this.count);
        dest.writeString(this.icon);
        dest.writeInt(this.f69645id);
        dest.writeString(this.name);
    }
}
