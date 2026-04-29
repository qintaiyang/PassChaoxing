package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PraiseUser implements Parcelable {
    public static final Parcelable.Creator<PraiseUser> CREATOR = new C13589a();
    private int fid;
    private long insertTime;
    private int puid;
    private String schoolName;
    private int uid;
    private String uname;
    private String uphoto;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.PraiseUser$a */
    public class C13589a implements Parcelable.Creator<PraiseUser> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PraiseUser createFromParcel(Parcel source) {
            return new PraiseUser(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PraiseUser[] newArray(int size) {
            return new PraiseUser[size];
        }
    }

    public PraiseUser() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PraiseUser(Parcel in2) {
        this.fid = in2.readInt();
        this.uid = in2.readInt();
        this.puid = in2.readInt();
        this.uname = in2.readString();
        this.uphoto = in2.readString();
        this.insertTime = in2.readLong();
        this.schoolName = in2.readString();
    }

    public int getFid() {
        return this.fid;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getPuid() {
        return this.puid;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public String getUphoto() {
        return this.uphoto;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setUphoto(String uphoto) {
        this.uphoto = uphoto;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeInt(this.uid);
        dest.writeInt(this.puid);
        dest.writeString(this.uname);
        dest.writeString(this.uphoto);
        dest.writeLong(this.insertTime);
        dest.writeString(this.schoolName);
    }
}
