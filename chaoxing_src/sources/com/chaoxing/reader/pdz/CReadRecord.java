package com.chaoxing.reader.pdz;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CReadRecord implements Parcelable {
    public static final Parcelable.Creator<CReadRecord> CREATOR = new C23776a();
    private long lastReadTime;
    private int pageNo;
    private int pageType;
    private String ssid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.CReadRecord$a */
    public class C23776a implements Parcelable.Creator<CReadRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CReadRecord createFromParcel(Parcel in2) {
            return new CReadRecord(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CReadRecord[] newArray(int size) {
            return new CReadRecord[size];
        }
    }

    public CReadRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CReadRecord(Parcel in2) {
        this.ssid = in2.readString();
        this.pageNo = in2.readInt();
        this.pageType = in2.readInt();
        this.lastReadTime = in2.readLong();
    }

    public long getLastReadTime() {
        return this.lastReadTime;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setLastReadTime(long lastReadTime) {
        this.lastReadTime = lastReadTime;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public void setPageType(int pageType) {
        this.pageType = pageType;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.ssid);
        dest.writeInt(this.pageNo);
        dest.writeInt(this.pageType);
        dest.writeLong(this.lastReadTime);
    }
}
