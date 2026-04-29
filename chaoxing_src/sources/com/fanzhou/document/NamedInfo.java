package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.core.util.C6782k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NamedInfo implements Parcelable {
    public static final Parcelable.Creator<NamedInfo> CREATOR = new C25814a();

    /* renamed from: id */
    protected int f98810id;
    protected String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.NamedInfo$a */
    public class C25814a implements Parcelable.Creator<NamedInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NamedInfo createFromParcel(Parcel source) {
            return new NamedInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NamedInfo[] newArray(int size) {
            return new NamedInfo[size];
        }
    }

    public NamedInfo(Parcel source) {
        this.f98810id = source.readInt();
        this.name = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean ensure() {
        return (C6782k.m24737l(this.name) || this.f98810id == -1) ? false : true;
    }

    public int getId() {
        return this.f98810id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int id2) {
        this.f98810id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f98810id);
        dest.writeString(this.name);
    }

    public NamedInfo() {
    }
}
