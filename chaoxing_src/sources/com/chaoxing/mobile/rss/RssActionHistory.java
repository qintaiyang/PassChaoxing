package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.document.C25821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssActionHistory implements Parcelable {
    public static final int ACTION_ADD = 1;
    public static final int ACTION_DEL = 2;
    public static final int ACTION_REMOVE = 3;
    public static final int ACTION_TYPE_FAVORITE = 1;
    public static final int ACTION_TYPE_SUBSCRIPION = 0;
    public static final Parcelable.Creator<RssActionHistory> CREATOR = new C21829a();
    private int action;
    private int actionType;
    private String author;
    private String bookname;
    private String cataId;
    private String cover;
    private String dxid;

    /* renamed from: id */
    private long f80469id;
    private String owner;
    private String schoolId;
    private String ssnum;
    private int type;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssActionHistory$a */
    public class C21829a implements Parcelable.Creator<RssActionHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssActionHistory createFromParcel(Parcel source) {
            return new RssActionHistory(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssActionHistory[] newArray(int size) {
            return new RssActionHistory[size];
        }
    }

    public RssActionHistory(Parcel source) {
        this.f80469id = source.readLong();
        this.type = source.readInt();
        this.action = source.readInt();
        this.actionType = source.readInt();
        this.cataId = source.readString();
        this.uuid = source.readString();
        this.dxid = source.readString();
        this.cover = source.readString();
        this.ssnum = source.readString();
        this.bookname = source.readString();
        this.author = source.readString();
        this.owner = source.readString();
        this.schoolId = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAction() {
        return this.action;
    }

    public int getActionType() {
        return this.actionType;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookname() {
        return this.bookname;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDxid() {
        return this.dxid;
    }

    public long getId() {
        return this.f80469id;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getResourceType() {
        return C25821c.m105405b(this.type);
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public int getType() {
        return this.type;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public void setActionType(int actionType) {
        this.actionType = actionType;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setId(long id2) {
        this.f80469id = id2;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f80469id);
        dest.writeInt(this.type);
        dest.writeInt(this.action);
        dest.writeInt(this.actionType);
        dest.writeString(this.cataId);
        dest.writeString(this.uuid);
        dest.writeString(this.dxid);
        dest.writeString(this.cover);
        dest.writeString(this.ssnum);
        dest.writeString(this.bookname);
        dest.writeString(this.author);
        dest.writeString(this.owner);
        dest.writeString(this.schoolId);
    }

    public RssActionHistory() {
    }
}
