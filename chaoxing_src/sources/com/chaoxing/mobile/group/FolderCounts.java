package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FolderCounts implements Parcelable {
    public static final Parcelable.Creator<FolderCounts> CREATOR = new C13509a();

    /* renamed from: id */
    private String f46443id;
    private int ord;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.FolderCounts$a */
    public class C13509a implements Parcelable.Creator<FolderCounts> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FolderCounts createFromParcel(Parcel in2) {
            return new FolderCounts(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FolderCounts[] newArray(int size) {
            return new FolderCounts[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f46443id;
    }

    public int getOrd() {
        return this.ord;
    }

    public void setId(String id2) {
        this.f46443id = id2;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f46443id);
        dest.writeInt(this.ord);
    }

    public FolderCounts(Parcel in2) {
        this.f46443id = in2.readString();
        this.ord = in2.readInt();
    }
}
