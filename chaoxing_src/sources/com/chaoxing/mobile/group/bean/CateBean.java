package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CateBean implements Parcelable {
    public static final Parcelable.Creator<CateBean> CREATOR = new C13681a();

    /* renamed from: id */
    private int f46912id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.CateBean$a */
    public class C13681a implements Parcelable.Creator<CateBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CateBean createFromParcel(Parcel in2) {
            return new CateBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CateBean[] newArray(int size) {
            return new CateBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.f46912id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int id2) {
        this.f46912id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f46912id);
        dest.writeString(this.name);
    }

    public CateBean(Parcel in2) {
        this.f46912id = in2.readInt();
        this.name = in2.readString();
    }
}
