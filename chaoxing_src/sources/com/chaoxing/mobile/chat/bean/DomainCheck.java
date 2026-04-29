package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DomainCheck implements Parcelable {
    public static final Parcelable.Creator<DomainCheck> CREATOR = new C8579a();
    private int checkResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.DomainCheck$a */
    public class C8579a implements Parcelable.Creator<DomainCheck> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DomainCheck createFromParcel(Parcel source) {
            return new DomainCheck(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DomainCheck[] newArray(int size) {
            return new DomainCheck[size];
        }
    }

    public DomainCheck() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DomainCheck(Parcel in2) {
        this.checkResult = in2.readInt();
    }

    public int getCheckResult() {
        return this.checkResult;
    }

    public void setCheckResult(int pCheckResult) {
        this.checkResult = pCheckResult;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.checkResult);
    }

    public void readFromParcel(Parcel source) {
        this.checkResult = source.readInt();
    }
}
