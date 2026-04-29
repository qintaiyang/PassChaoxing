package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ListTagInfo implements Parcelable {
    public static final Parcelable.Creator<ListTagInfo> CREATOR = new C17311a();
    private int isActive;
    private String name;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.ListTagInfo$a */
    public class C17311a implements Parcelable.Creator<ListTagInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListTagInfo createFromParcel(Parcel source) {
            return new ListTagInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ListTagInfo[] newArray(int size) {
            return new ListTagInfo[size];
        }
    }

    public ListTagInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ListTagInfo(Parcel in2) {
        this.name = in2.readString();
        this.uuid = in2.readString();
        this.isActive = in2.readInt();
    }

    public String getName() {
        return this.name;
    }

    public int getSelected() {
        return this.isActive;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setSelected(int pSelected) {
        this.isActive = pSelected;
    }

    public void setUuid(String pUuid) {
        this.uuid = pUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.uuid);
        dest.writeInt(this.isActive);
    }

    public void readFromParcel(Parcel source) {
        this.name = source.readString();
        this.uuid = source.readString();
        this.isActive = source.readInt();
    }
}
