package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplyLocation implements Parcelable {
    public static final Parcelable.Creator<ReplyLocation> CREATOR = new C19054a();
    int index;
    int page;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ReplyLocation$a */
    public class C19054a implements Parcelable.Creator<ReplyLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyLocation createFromParcel(Parcel in2) {
            return new ReplyLocation(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyLocation[] newArray(int size) {
            return new ReplyLocation[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIndex() {
        return this.index;
    }

    public int getPage() {
        return this.page;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setPage(int page) {
        this.page = page;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.index);
        parcel.writeInt(this.page);
    }

    public ReplyLocation(Parcel in2) {
        this.index = in2.readInt();
        this.page = in2.readInt();
    }
}
