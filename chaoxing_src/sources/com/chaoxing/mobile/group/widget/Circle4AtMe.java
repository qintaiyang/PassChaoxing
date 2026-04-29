package com.chaoxing.mobile.group.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Circle4AtMe implements Parcelable {
    public static final Parcelable.Creator<Circle4AtMe> CREATOR = new C15969a();

    /* renamed from: id */
    private int f56950id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.Circle4AtMe$a */
    public class C15969a implements Parcelable.Creator<Circle4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Circle4AtMe createFromParcel(Parcel in2) {
            return new Circle4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Circle4AtMe[] newArray(int size) {
            return new Circle4AtMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.f56950id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int id2) {
        this.f56950id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f56950id);
        dest.writeString(this.name);
    }

    public Circle4AtMe(Parcel in2) {
        this.f56950id = in2.readInt();
        this.name = in2.readString();
    }
}
