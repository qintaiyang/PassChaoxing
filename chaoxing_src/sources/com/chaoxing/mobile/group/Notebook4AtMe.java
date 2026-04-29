package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Notebook4AtMe implements Parcelable {
    public static final Parcelable.Creator<Notebook4AtMe> CREATOR = new C13583a();
    private String cid;

    /* renamed from: id */
    private int f46673id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Notebook4AtMe$a */
    public class C13583a implements Parcelable.Creator<Notebook4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Notebook4AtMe createFromParcel(Parcel in2) {
            return new Notebook4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Notebook4AtMe[] newArray(int size) {
            return new Notebook4AtMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCid() {
        return this.cid;
    }

    public int getId() {
        return this.f46673id;
    }

    public String getName() {
        return this.name;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setId(int id2) {
        this.f46673id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeInt(this.f46673id);
        dest.writeString(this.name);
    }

    public Notebook4AtMe(Parcel in2) {
        this.cid = in2.readString();
        this.f46673id = in2.readInt();
        this.name = in2.readString();
    }
}
