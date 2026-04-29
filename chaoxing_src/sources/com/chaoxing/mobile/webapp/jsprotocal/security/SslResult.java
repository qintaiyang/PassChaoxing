package com.chaoxing.mobile.webapp.jsprotocal.security;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.webapp.jsprotocal.security.DomainData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SslResult implements Parcelable {
    public static final Parcelable.Creator<SslResult> CREATOR = new C23203a();
    private int checkCount;
    private String extra;
    private int realStatus;
    private DomainData.SecurityData securityData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.SslResult$a */
    public class C23203a implements Parcelable.Creator<SslResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SslResult createFromParcel(Parcel in2) {
            return new SslResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SslResult[] newArray(int size) {
            return new SslResult[size];
        }
    }

    public SslResult() {
        this.realStatus = -1;
        this.checkCount = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCheckCount() {
        return this.checkCount;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getRealStatus() {
        return this.realStatus;
    }

    public DomainData.SecurityData getSecurityData() {
        return this.securityData;
    }

    public void setCheckCount(int checkCount) {
        this.checkCount = checkCount;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public void setRealStatus(int realStatus) {
        this.realStatus = realStatus;
    }

    public void setSecurityData(DomainData.SecurityData securityData) {
        this.securityData = securityData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.realStatus);
        dest.writeString(this.extra);
        dest.writeParcelable(this.securityData, flags);
        dest.writeInt(this.checkCount);
    }

    public SslResult(Parcel in2) {
        this.realStatus = -1;
        this.checkCount = 0;
        this.realStatus = in2.readInt();
        this.extra = in2.readString();
        this.securityData = (DomainData.SecurityData) in2.readParcelable(DomainData.SecurityData.class.getClassLoader());
        this.checkCount = in2.readInt();
    }
}
