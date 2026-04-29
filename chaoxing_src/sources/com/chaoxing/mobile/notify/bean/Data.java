package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Data implements Parcelable {
    public static final Parcelable.Creator<Data> CREATOR = new C19024a();

    /* renamed from: id */
    private int f69642id;
    private long insertTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.Data$a */
    public class C19024a implements Parcelable.Creator<Data> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Data createFromParcel(Parcel in2) {
            return new Data(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Data[] newArray(int size) {
            return new Data[size];
        }
    }

    public Data(int id2, long insertTime) {
        this.f69642id = id2;
        this.insertTime = insertTime;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f69642id);
        dest.writeLong(this.insertTime);
    }

    public Data() {
    }

    public Data(Parcel in2) {
        this.f69642id = in2.readInt();
        this.insertTime = in2.readLong();
    }
}
