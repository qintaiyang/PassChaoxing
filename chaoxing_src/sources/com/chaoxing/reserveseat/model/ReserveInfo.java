package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReserveInfo implements Parcelable {
    public static final Parcelable.Creator<ReserveInfo> CREATOR = new C23989a();
    private int aid;
    private String cname;
    private int endstate;
    private long etime;
    private int fid;
    private String lname;
    private String rname;
    private int sid;
    private long signtime;
    private int snumber;
    private long stime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.ReserveInfo$a */
    public class C23989a implements Parcelable.Creator<ReserveInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReserveInfo createFromParcel(Parcel parcel) {
            return new ReserveInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReserveInfo[] newArray(int i11) {
            return new ReserveInfo[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAid() {
        return this.aid;
    }

    public String getCname() {
        return this.cname;
    }

    public int getEndstate() {
        return this.endstate;
    }

    public long getEtime() {
        return this.etime;
    }

    public int getFid() {
        return this.fid;
    }

    public String getLname() {
        return this.lname;
    }

    public String getRname() {
        return this.rname;
    }

    public int getSid() {
        return this.sid;
    }

    public long getSigntime() {
        return this.signtime;
    }

    public int getSnumber() {
        return this.snumber;
    }

    public long getStime() {
        return this.stime;
    }

    public void setAid(int i11) {
        this.aid = i11;
    }

    public void setCname(String str) {
        this.cname = str;
    }

    public void setEndstate(int i11) {
        this.endstate = i11;
    }

    public void setEtime(long j11) {
        this.etime = j11;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setLname(String str) {
        this.lname = str;
    }

    public void setRname(String str) {
        this.rname = str;
    }

    public void setSid(int i11) {
        this.sid = i11;
    }

    public void setSigntime(long j11) {
        this.signtime = j11;
    }

    public void setSnumber(int i11) {
        this.snumber = i11;
    }

    public void setStime(long j11) {
        this.stime = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fid);
        parcel.writeString(this.lname);
        parcel.writeString(this.rname);
        parcel.writeInt(this.endstate);
        parcel.writeLong(this.etime);
        parcel.writeString(this.cname);
        parcel.writeInt(this.snumber);
        parcel.writeLong(this.stime);
        parcel.writeInt(this.aid);
        parcel.writeInt(this.sid);
        parcel.writeLong(this.signtime);
    }

    public ReserveInfo(Parcel parcel) {
        this.fid = parcel.readInt();
        this.lname = parcel.readString();
        this.rname = parcel.readString();
        this.endstate = parcel.readInt();
        this.etime = parcel.readLong();
        this.cname = parcel.readString();
        this.snumber = parcel.readInt();
        this.stime = parcel.readLong();
        this.aid = parcel.readInt();
        this.sid = parcel.readInt();
        this.signtime = parcel.readLong();
    }
}
