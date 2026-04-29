package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BaseTopChooseClassItem implements Parcelable {
    public static final Parcelable.Creator<BaseTopChooseClassItem> CREATOR = new C13680a();
    private int bId;
    private String bName;
    private boolean isSelect;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.BaseTopChooseClassItem$a */
    public class C13680a implements Parcelable.Creator<BaseTopChooseClassItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseTopChooseClassItem createFromParcel(Parcel in2) {
            return new BaseTopChooseClassItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseTopChooseClassItem[] newArray(int size) {
            return new BaseTopChooseClassItem[size];
        }
    }

    public BaseTopChooseClassItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseTopChooseClassItem(Parcel in2) {
        this.bId = in2.readInt();
        this.bName = in2.readString();
        this.isSelect = in2.readByte() != 0;
    }

    public int getbId() {
        return this.bId;
    }

    public String getbName() {
        return this.bName;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean select) {
        this.isSelect = select;
    }

    public void setbId(int bId) {
        this.bId = bId;
    }

    public void setbName(String bName) {
        this.bName = bName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.bId);
        parcel.writeString(this.bName);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
    }
}
