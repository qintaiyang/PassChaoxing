package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Circle implements Parcelable {
    public static final Parcelable.Creator<Circle> CREATOR = new C8472a();

    /* renamed from: id */
    private int f27648id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.Circle$a */
    public class C8472a implements Parcelable.Creator<Circle> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Circle createFromParcel(Parcel parcel) {
            return new Circle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Circle[] newArray(int i11) {
            return new Circle[i11];
        }
    }

    public Circle() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Circle(Parcel source) {
        this.f27648id = source.readInt();
        this.name = source.readString();
    }

    public int getId() {
        return this.f27648id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int cId) {
        this.f27648id = cId;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        dest.writeInt(this.f27648id);
        dest.writeString(this.name);
    }
}
