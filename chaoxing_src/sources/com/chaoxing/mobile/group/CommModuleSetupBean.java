package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommModuleSetupBean implements Parcelable {
    public static final Parcelable.Creator<CommModuleSetupBean> CREATOR = new C13496a();
    private int open;
    private String showName;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.CommModuleSetupBean$a */
    public class C13496a implements Parcelable.Creator<CommModuleSetupBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommModuleSetupBean createFromParcel(Parcel source) {
            return new CommModuleSetupBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommModuleSetupBean[] newArray(int size) {
            return new CommModuleSetupBean[size];
        }
    }

    public CommModuleSetupBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommModuleSetupBean(Parcel in2) {
        this.open = in2.readInt();
        this.showName = in2.readString();
        this.type = in2.readInt();
    }

    public int getOpen() {
        return this.open;
    }

    public String getShowName() {
        return this.showName;
    }

    public int getType() {
        return this.type;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.open);
        dest.writeString(this.showName);
        dest.writeInt(this.type);
    }

    public void readFromParcel(Parcel source) {
        this.open = source.readInt();
        this.showName = source.readString();
        this.type = source.readInt();
    }

    public void setShowName(String showName) {
    }
}
