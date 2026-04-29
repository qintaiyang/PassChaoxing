package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Embedded;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FolderShare implements Parcelable {
    public static final Parcelable.Creator<FolderShare> CREATOR = new C10331a();
    private long begin;
    private String end;
    private String fType;
    private String name;
    private String owner;
    private String restype;

    /* renamed from: rw */
    @Embedded(prefix = "folder_share_rw_")
    private C10330Rw f34962rw;
    private String shareid;
    private String type;
    private String weburl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.FolderShare$Rw */
    public static class C10330Rw implements Parcelable {
        public static final Parcelable.Creator<C10330Rw> CREATOR = new a();
        private String encryptedId;
        private long endTime;
        private String inviteCode;
        private String joinpage;
        private String resid;
        private String shareid;
        private long startTime;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.bean.FolderShare$Rw$a */
        public class a implements Parcelable.Creator<C10330Rw> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C10330Rw createFromParcel(Parcel source) {
                return new C10330Rw(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C10330Rw[] newArray(int size) {
                return new C10330Rw[size];
            }
        }

        public C10330Rw() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C10330Rw(Parcel in2) {
            this.joinpage = in2.readString();
            this.inviteCode = in2.readString();
            this.shareid = in2.readString();
            this.startTime = in2.readLong();
            this.endTime = in2.readLong();
            this.resid = in2.readString();
            this.encryptedId = in2.readString();
        }

        public String getEncryptedId() {
            return this.encryptedId;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getInviteCode() {
            return this.inviteCode;
        }

        public String getJoinpage() {
            return this.joinpage;
        }

        public String getResid() {
            return this.resid;
        }

        public String getShareid() {
            return this.shareid;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public void setEncryptedId(String encryptedId) {
            this.encryptedId = encryptedId;
        }

        public void setEndTime(long endTime) {
            this.endTime = endTime;
        }

        public void setInviteCode(String inviteCode) {
            this.inviteCode = inviteCode;
        }

        public void setJoinpage(String joinpage) {
            this.joinpage = joinpage;
        }

        public void setResid(String resid) {
            this.resid = resid;
        }

        public void setShareid(String shareid) {
            this.shareid = shareid;
        }

        public void setStartTime(long startTime) {
            this.startTime = startTime;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.joinpage);
            dest.writeString(this.inviteCode);
            dest.writeString(this.shareid);
            dest.writeLong(this.startTime);
            dest.writeLong(this.endTime);
            dest.writeString(this.resid);
            dest.writeString(this.encryptedId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.FolderShare$a */
    public class C10331a implements Parcelable.Creator<FolderShare> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FolderShare createFromParcel(Parcel source) {
            return new FolderShare(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FolderShare[] newArray(int size) {
            return new FolderShare[size];
        }
    }

    public FolderShare() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FolderShare(Parcel in2) {
        this.owner = in2.readString();
        this.restype = in2.readString();
        this.fType = in2.readString();
        this.weburl = in2.readString();
        this.f34962rw = (C10330Rw) in2.readParcelable(C10330Rw.class.getClassLoader());
        this.name = in2.readString();
        this.shareid = in2.readString();
        this.end = in2.readString();
        this.type = in2.readString();
        this.begin = in2.readLong();
    }

    public long getBegin() {
        return this.begin;
    }

    public String getEnd() {
        return this.end;
    }

    public String getFType() {
        return this.fType;
    }

    public String getName() {
        return this.name;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getRestype() {
        return this.restype;
    }

    public C10330Rw getRw() {
        return this.f34962rw;
    }

    public String getShareid() {
        return this.shareid;
    }

    public String getType() {
        return this.type;
    }

    public String getWeburl() {
        return this.weburl;
    }

    public void setBegin(long begin) {
        this.begin = begin;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public void setFType(String fType) {
        this.fType = fType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setRestype(String restype) {
        this.restype = restype;
    }

    public void setRw(C10330Rw rw2) {
        this.f34962rw = rw2;
    }

    public void setShareid(String shareid) {
        this.shareid = shareid;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setWeburl(String weburl) {
        this.weburl = weburl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.owner);
        dest.writeString(this.restype);
        dest.writeString(this.fType);
        dest.writeString(this.weburl);
        dest.writeParcelable(this.f34962rw, flags);
        dest.writeString(this.name);
        dest.writeString(this.shareid);
        dest.writeString(this.end);
        dest.writeString(this.type);
        dest.writeLong(this.begin);
    }
}
