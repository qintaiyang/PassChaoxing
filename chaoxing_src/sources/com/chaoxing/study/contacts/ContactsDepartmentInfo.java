package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactsDepartmentInfo implements Parcelable {
    public static final Parcelable.Creator<ContactsDepartmentInfo> CREATOR = new C24123a();
    private boolean canDel;
    private String category;
    private int chatUnreadCount;
    private int creatorid;
    private int custom;
    private Deptconfig deptConfig;
    private String deptConfigJson;
    private String fid;
    private String fullpinyin;
    private int groupUnreadCount;
    private int hideUser;

    /* renamed from: id */
    private String f90731id;
    private transient boolean isShowContact;
    private boolean isUnit;
    private int level;
    private String name;
    private int noticeReceiveType;
    private int open;
    private String pid;
    private String ppath;
    private String serviceId;
    private String simplepinyin;
    private double sort;
    private int type;
    private String unit;
    private int usercount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Config implements Parcelable {
        public static final Parcelable.Creator<Config> CREATOR = new C24121a();
        private String code2Url;
        private String shortLink;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ContactsDepartmentInfo$Config$a */
        public class C24121a implements Parcelable.Creator<Config> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Config createFromParcel(Parcel source) {
                return new Config(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Config[] newArray(int size) {
                return new Config[size];
            }
        }

        public Config() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Config(Parcel in2) {
            this.code2Url = in2.readString();
            this.shortLink = in2.readString();
        }

        public String getCode2url() {
            return this.code2Url;
        }

        public String getShortlink() {
            return this.shortLink;
        }

        public void setCode2url(String code2url) {
            this.code2Url = code2url;
        }

        public void setShortlink(String shortlink) {
            this.shortLink = shortlink;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.code2Url);
            dest.writeString(this.shortLink);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Deptconfig implements Parcelable {
        public static final Parcelable.Creator<Deptconfig> CREATOR = new C24122a();
        private String chatgroupid;
        private String circleid;
        private Config config;
        private int deptid;
        private long expiretime;
        private String incode;
        private int showQrcode;
        private int status;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ContactsDepartmentInfo$Deptconfig$a */
        public class C24122a implements Parcelable.Creator<Deptconfig> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Deptconfig createFromParcel(Parcel source) {
                return new Deptconfig(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Deptconfig[] newArray(int size) {
                return new Deptconfig[size];
            }
        }

        public Deptconfig() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Deptconfig(Parcel in2) {
            this.config = (Config) in2.readParcelable(Config.class.getClassLoader());
            this.deptid = in2.readInt();
            this.expiretime = in2.readLong();
            this.incode = in2.readString();
            this.showQrcode = in2.readInt();
            this.status = in2.readInt();
            this.chatgroupid = in2.readString();
            this.circleid = in2.readString();
        }

        public String getChatgroupid() {
            return this.chatgroupid;
        }

        public String getCircleid() {
            return this.circleid;
        }

        public Config getConfig() {
            return this.config;
        }

        public int getDeptid() {
            return this.deptid;
        }

        public long getExpiretime() {
            return this.expiretime;
        }

        public String getIncode() {
            return this.incode;
        }

        public int getShowqrcode() {
            return this.showQrcode;
        }

        public int getStatus() {
            return this.status;
        }

        public void setChatgroupid(String pChatgroupid) {
            this.chatgroupid = pChatgroupid;
        }

        public void setCircleid(String pCircleid) {
            this.circleid = pCircleid;
        }

        public void setConfig(Config config) {
            this.config = config;
        }

        public void setDeptid(int deptid) {
            this.deptid = deptid;
        }

        public void setExpiretime(long expiretime) {
            this.expiretime = expiretime;
        }

        public void setIncode(String incode) {
            this.incode = incode;
        }

        public void setShowqrcode(int showqrcode) {
            this.showQrcode = showqrcode;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.config, flags);
            dest.writeInt(this.deptid);
            dest.writeLong(this.expiretime);
            dest.writeString(this.incode);
            dest.writeInt(this.showQrcode);
            dest.writeInt(this.status);
            dest.writeString(this.chatgroupid);
            dest.writeString(this.circleid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ContactsDepartmentInfo$a */
    public class C24123a implements Parcelable.Creator<ContactsDepartmentInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactsDepartmentInfo createFromParcel(Parcel source) {
            return new ContactsDepartmentInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactsDepartmentInfo[] newArray(int size) {
            return new ContactsDepartmentInfo[size];
        }
    }

    public ContactsDepartmentInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setUnit(boolean unit) {
        this.isUnit = unit;
    }

    public ContactsDepartmentInfo(Parcel in2) {
        this.f90731id = in2.readString();
        this.isUnit = in2.readByte() != 0;
        this.name = in2.readString();
        this.level = in2.readInt();
        this.pid = in2.readString();
        this.type = in2.readInt();
        this.custom = in2.readInt();
        this.creatorid = in2.readInt();
        this.canDel = in2.readByte() != 0;
        this.usercount = in2.readInt();
        this.groupUnreadCount = in2.readInt();
        this.chatUnreadCount = in2.readInt();
        this.fid = in2.readString();
        this.open = in2.readInt();
        this.unit = in2.readString();
        this.fullpinyin = in2.readString();
        this.simplepinyin = in2.readString();
        this.ppath = in2.readString();
        this.deptConfigJson = in2.readString();
        this.deptConfig = (Deptconfig) in2.readParcelable(Deptconfig.class.getClassLoader());
        this.hideUser = in2.readInt();
        this.serviceId = in2.readString();
        this.noticeReceiveType = in2.readInt();
        this.category = in2.readString();
        this.sort = in2.readDouble();
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f90731id, ((ContactsDepartmentInfo) o11).f90731id);
    }

    public String getCategory() {
        return this.category;
    }

    public int getChatUnreadCount() {
        return this.chatUnreadCount;
    }

    public int getCreatorid() {
        return this.creatorid;
    }

    public int getCustom() {
        return this.custom;
    }

    public Deptconfig getDeptConfig() {
        if (this.deptConfig == null) {
            if (!TextUtils.isEmpty(this.deptConfigJson + "")) {
                this.deptConfig = (Deptconfig) C41243d.m166798a().m107935r(this.deptConfigJson, Deptconfig.class);
            }
        }
        return this.deptConfig;
    }

    public String getDeptConfigJson() {
        return this.deptConfigJson;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFullpinyin() {
        return this.fullpinyin;
    }

    public int getGroupUnreadCount() {
        return this.groupUnreadCount;
    }

    public int getHideUser() {
        return this.hideUser;
    }

    public String getId() {
        return this.f90731id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getNoticeReceiveType() {
        return this.noticeReceiveType;
    }

    public int getOpen() {
        return this.open;
    }

    public String getPid() {
        return this.pid;
    }

    public String getPpath() {
        return this.ppath;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public double getSort() {
        return this.sort;
    }

    public int getType() {
        return this.type;
    }

    public String getUnit() {
        return this.unit;
    }

    public int getUsercount() {
        return this.usercount;
    }

    public boolean isCanDel() {
        return this.canDel;
    }

    public boolean isShowContact() {
        return this.isShowContact;
    }

    public boolean isUnit() {
        return this.isUnit;
    }

    public void setCanDel(boolean canDel) {
        this.canDel = canDel;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setChatUnreadCount(int pChatUnreadCount) {
        this.chatUnreadCount = pChatUnreadCount;
    }

    public void setCreatorid(int creatorid) {
        this.creatorid = creatorid;
    }

    public void setCustom(int custom) {
        this.custom = custom;
    }

    public void setDeptConfig(Deptconfig pDeptConfig) {
        this.deptConfig = pDeptConfig;
    }

    public void setDeptConfigJson(String pDeptConfigJson) {
        this.deptConfigJson = pDeptConfigJson;
    }

    public void setFid(String pFid) {
        this.fid = pFid;
    }

    public void setFullpinyin(String pFullpinyin) {
        this.fullpinyin = pFullpinyin;
    }

    public void setGroupUnreadCount(int pGroupUnread) {
        this.groupUnreadCount = pGroupUnread;
    }

    public void setHideUser(int hideUser) {
        this.hideUser = hideUser;
    }

    public void setId(String id2) {
        this.f90731id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNoticeReceiveType(int noticeReceiveType) {
        this.noticeReceiveType = noticeReceiveType;
    }

    public void setOpen(int pOpen) {
        this.open = pOpen;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setPpath(String pPpath) {
        this.ppath = pPpath;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setShowContact(boolean showContact) {
        this.isShowContact = showContact;
    }

    public void setSimplepinyin(String pSimplepinyin) {
        this.simplepinyin = pSimplepinyin;
    }

    public void setSort(double sort) {
        this.sort = sort;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnit(String pUnit) {
        this.unit = pUnit;
    }

    public void setUsercount(int usercount) {
        this.usercount = usercount;
    }

    public String toString() {
        return "ContactsDepartmentInfo{id='" + this.f90731id + "', name='" + this.name + "', level='" + this.level + "', pid='" + this.pid + "', open='" + this.open + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f90731id);
        parcel.writeByte(this.isUnit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.name);
        parcel.writeInt(this.level);
        parcel.writeString(this.pid);
        parcel.writeInt(this.type);
        parcel.writeInt(this.custom);
        parcel.writeInt(this.creatorid);
        parcel.writeByte(this.canDel ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.usercount);
        parcel.writeInt(this.groupUnreadCount);
        parcel.writeInt(this.chatUnreadCount);
        parcel.writeString(this.fid);
        parcel.writeInt(this.open);
        parcel.writeString(this.unit);
        parcel.writeString(this.fullpinyin);
        parcel.writeString(this.simplepinyin);
        parcel.writeString(this.ppath);
        parcel.writeString(this.deptConfigJson);
        parcel.writeParcelable(this.deptConfig, i11);
        parcel.writeInt(this.hideUser);
        parcel.writeString(this.serviceId);
        parcel.writeInt(this.noticeReceiveType);
        parcel.writeString(this.category);
        parcel.writeDouble(this.sort);
    }
}
