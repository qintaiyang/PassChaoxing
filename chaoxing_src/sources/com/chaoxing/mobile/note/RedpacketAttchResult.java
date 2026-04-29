package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RedpacketAttchResult implements Parcelable {
    public static final Parcelable.Creator<RedpacketAttchResult> CREATOR = new C17297a();
    private int paramSize;
    private int updateCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.RedpacketAttchResult$a */
    public class C17297a implements Parcelable.Creator<RedpacketAttchResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedpacketAttchResult createFromParcel(Parcel source) {
            return new RedpacketAttchResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedpacketAttchResult[] newArray(int size) {
            return new RedpacketAttchResult[size];
        }
    }

    public RedpacketAttchResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedpacketAttchResult(Parcel in2) {
        this.paramSize = in2.readInt();
        this.updateCount = in2.readInt();
    }

    public int getParamSize() {
        return this.paramSize;
    }

    public int getUpdateCount() {
        return this.updateCount;
    }

    public void setParamSize(int paramSize) {
        this.paramSize = paramSize;
    }

    public void setUpdateCount(int updateCount) {
        this.updateCount = updateCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.paramSize);
        dest.writeInt(this.updateCount);
    }
}
