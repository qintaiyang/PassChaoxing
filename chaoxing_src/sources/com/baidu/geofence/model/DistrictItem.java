package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.baidu.geofence.model.DistrictItem.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DistrictItem createFromParcel(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DistrictItem[] newArray(int i11) {
            return new DistrictItem[0];
        }
    };

    /* renamed from: a */
    private String f10292a;

    /* renamed from: b */
    private String f10293b;

    /* renamed from: c */
    private String f10294c;

    private DistrictItem(Parcel parcel) {
        this.f10292a = parcel.readString();
        this.f10293b = parcel.readString();
        this.f10294c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f10292a);
        parcel.writeString(this.f10293b);
        parcel.writeString(this.f10294c);
    }
}
