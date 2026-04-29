package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Notebook4ReplyMe implements Parcelable {
    public static final Parcelable.Creator<Notebook4ReplyMe> CREATOR = new C13584a();
    private String cid;

    /* renamed from: id */
    private int f46674id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Notebook4ReplyMe$a */
    public class C13584a implements Parcelable.Creator<Notebook4ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Notebook4ReplyMe createFromParcel(Parcel in2) {
            return new Notebook4ReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Notebook4ReplyMe[] newArray(int size) {
            return new Notebook4ReplyMe[size];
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
        return this.f46674id;
    }

    public String getName() {
        return this.name;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setId(int id2) {
        this.f46674id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeInt(this.f46674id);
        dest.writeString(this.name);
    }

    public Notebook4ReplyMe(Parcel in2) {
        this.cid = in2.readString();
        this.f46674id = in2.readInt();
        this.name = in2.readString();
    }
}
