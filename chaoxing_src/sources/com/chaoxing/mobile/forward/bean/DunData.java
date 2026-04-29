package com.chaoxing.mobile.forward.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DunData implements Parcelable {
    public static final Parcelable.Creator<DunData> CREATOR = new C13437a();
    public static int TYPE_NOTE = 1;
    public static int TYPE_NOTEBOOK = 2;
    public String cid;
    public int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.bean.DunData$a */
    public class C13437a implements Parcelable.Creator<DunData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DunData createFromParcel(Parcel in2) {
            return new DunData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DunData[] newArray(int size) {
            return new DunData[size];
        }
    }

    public DunData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DunData(Parcel in2) {
        this.type = in2.readInt();
        this.cid = in2.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public int getType() {
        return this.type;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeString(this.cid);
    }
}
