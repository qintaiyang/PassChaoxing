package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MsAccount implements Parcelable {
    public static final Parcelable.Creator<MsAccount> CREATOR = new C24089a();
    private String fid;
    private String nick;
    private String puid;
    private long wfwfid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.MsAccount$a */
    public class C24089a implements Parcelable.Creator<MsAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsAccount createFromParcel(Parcel parcel) {
            return new MsAccount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsAccount[] newArray(int i11) {
            return new MsAccount[i11];
        }
    }

    public MsAccount() {
        this.wfwfid = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFid() {
        return this.fid;
    }

    public String getNick() {
        return this.nick;
    }

    public String getPuid() {
        return this.puid;
    }

    public long getWfwfid() {
        return this.wfwfid;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setNick(String str) {
        this.nick = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setWfwfid(long j11) {
        this.wfwfid = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.wfwfid);
        parcel.writeString(this.fid);
        parcel.writeString(this.puid);
        parcel.writeString(this.nick);
    }

    public MsAccount(Parcel parcel) {
        this.wfwfid = -1L;
        this.wfwfid = parcel.readLong();
        this.fid = parcel.readString();
        this.puid = parcel.readString();
        this.nick = parcel.readString();
    }
}
