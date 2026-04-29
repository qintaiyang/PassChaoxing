package com.chaoxing.study.account.old;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CookieResetInfo implements Parcelable {
    public static final Parcelable.Creator<CookieResetInfo> CREATOR = new C24099a();
    private boolean cookiesCanRead;
    private boolean cookiesCanWrite;
    private boolean cookiesDeleted;
    private boolean cookiesExist;
    private boolean cookiesJournalDeleted;
    private boolean cookiesJournalExist;
    private String date;
    private long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.old.CookieResetInfo$a */
    public class C24099a implements Parcelable.Creator<CookieResetInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CookieResetInfo createFromParcel(Parcel parcel) {
            return new CookieResetInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CookieResetInfo[] newArray(int i11) {
            return new CookieResetInfo[i11];
        }
    }

    public CookieResetInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CookieResetInfo(Parcel parcel) {
        this.cookiesExist = parcel.readByte() != 0;
        this.cookiesJournalExist = parcel.readByte() != 0;
        this.cookiesDeleted = parcel.readByte() != 0;
        this.cookiesJournalDeleted = parcel.readByte() != 0;
        this.time = parcel.readLong();
        this.date = parcel.readString();
        this.cookiesCanWrite = parcel.readByte() != 0;
        this.cookiesCanRead = parcel.readByte() != 0;
    }

    public String getDate() {
        return this.date;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isCookiesCanRead() {
        return this.cookiesCanRead;
    }

    public boolean isCookiesCanWrite() {
        return this.cookiesCanWrite;
    }

    public boolean isCookiesDeleted() {
        return this.cookiesDeleted;
    }

    public boolean isCookiesExist() {
        return this.cookiesExist;
    }

    public boolean isCookiesJournalDeleted() {
        return this.cookiesJournalDeleted;
    }

    public boolean isCookiesJournalExist() {
        return this.cookiesJournalExist;
    }

    public void setCookiesCanRead(boolean z11) {
        this.cookiesCanRead = z11;
    }

    public void setCookiesCanWrite(boolean z11) {
        this.cookiesCanWrite = z11;
    }

    public void setCookiesDeleted(boolean z11) {
        this.cookiesDeleted = z11;
    }

    public void setCookiesExist(boolean z11) {
        this.cookiesExist = z11;
    }

    public void setCookiesJournalDeleted(boolean z11) {
        this.cookiesJournalDeleted = z11;
    }

    public void setCookiesJournalExist(boolean z11) {
        this.cookiesJournalExist = z11;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setTime(long j11) {
        this.time = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.cookiesExist ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cookiesJournalExist ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cookiesDeleted ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cookiesJournalDeleted ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.time);
        parcel.writeString(this.date);
        parcel.writeByte(this.cookiesCanWrite ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cookiesCanRead ? (byte) 1 : (byte) 0);
    }
}
