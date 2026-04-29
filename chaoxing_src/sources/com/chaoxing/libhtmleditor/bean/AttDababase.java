package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttDababase implements Parcelable {
    public static final Parcelable.Creator<AttDababase> CREATOR = new C7663a();
    private String dataName;
    private int dataSize;
    private String dataType;
    private String objectid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.AttDababase$a */
    public class C7663a implements Parcelable.Creator<AttDababase> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttDababase createFromParcel(Parcel parcel) {
            return new AttDababase(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttDababase[] newArray(int i11) {
            return new AttDababase[i11];
        }
    }

    public AttDababase() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttDababase(Parcel parcel) {
        this.dataSize = parcel.readInt();
        this.dataName = parcel.readString();
        this.dataType = parcel.readString();
        this.objectid = parcel.readString();
    }

    public String getDataName() {
        return this.dataName;
    }

    public float getDataSize() {
        return this.dataSize;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public void setDataName(String str) {
        this.dataName = str;
    }

    public void setDataSize(int i11) {
        this.dataSize = i11;
    }

    public void setDataType(String str) {
        this.dataType = str;
    }

    public void setObjectid(String str) {
        this.objectid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.dataSize);
        parcel.writeString(this.dataName);
        parcel.writeString(this.dataType);
        parcel.writeString(this.objectid);
    }
}
