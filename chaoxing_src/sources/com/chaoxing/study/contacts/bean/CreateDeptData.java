package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CreateDeptData implements Parcelable {
    public static final Parcelable.Creator<CreateDeptData> CREATOR = new C24145a();
    private List<String> children;
    private long createtime;
    private int creatorid;
    private int custom;
    private Deptconfig deptConfig;
    private int fid;

    /* renamed from: id */
    private int f90743id;
    private int level;
    private String name;
    private int open;
    private int pid;
    private String ppath;
    private int privilege;
    private int rootdept;
    private int usercount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Config implements Parcelable {
        public final Parcelable.Creator<Config> CREATOR = new C24143a();
        private String code2Url;
        private String shortLink;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.bean.CreateDeptData$Config$a */
        public class C24143a implements Parcelable.Creator<Config> {
            public C24143a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Config createFromParcel(Parcel in2) {
                return CreateDeptData.this.new Config(in2);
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

        public Config(Parcel in2) {
            this.code2Url = in2.readString();
            this.shortLink = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Deptconfig implements Parcelable {
        public final Parcelable.Creator<Deptconfig> CREATOR = new C24144a();
        private String chatgroupid;
        private String circleid;
        private Config config;
        private int deptid;
        private long expiretime;
        private String incode;
        private int showQrcode;
        private int status;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.bean.CreateDeptData$Deptconfig$a */
        public class C24144a implements Parcelable.Creator<Deptconfig> {
            public C24144a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Deptconfig createFromParcel(Parcel in2) {
                return CreateDeptData.this.new Deptconfig(in2);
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

        public void setExpiretime(int expiretime) {
            this.expiretime = expiretime;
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
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.CreateDeptData$a */
    public class C24145a implements Parcelable.Creator<CreateDeptData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CreateDeptData createFromParcel(Parcel source) {
            return new CreateDeptData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CreateDeptData[] newArray(int size) {
            return new CreateDeptData[size];
        }
    }

    public CreateDeptData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setCreatetime(int createtime) {
        this.createtime = createtime;
    }

    public CreateDeptData(Parcel in2) {
        this.children = in2.createStringArrayList();
        this.createtime = in2.readInt();
        this.creatorid = in2.readInt();
        this.custom = in2.readInt();
        this.deptConfig = (Deptconfig) in2.readParcelable(Deptconfig.class.getClassLoader());
        this.fid = in2.readInt();
        this.f90743id = in2.readInt();
        this.level = in2.readInt();
        this.name = in2.readString();
        this.open = in2.readInt();
        this.pid = in2.readInt();
        this.ppath = in2.readString();
        this.privilege = in2.readInt();
        this.rootdept = in2.readInt();
        this.usercount = in2.readInt();
    }

    public List<String> getChildren() {
        return this.children;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public int getCreatorid() {
        return this.creatorid;
    }

    public int getCustom() {
        return this.custom;
    }

    public Deptconfig getDeptconfig() {
        return this.deptConfig;
    }

    public int getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f90743id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getOpen() {
        return this.open;
    }

    public int getPid() {
        return this.pid;
    }

    public String getPpath() {
        return this.ppath;
    }

    public int getPrivilege() {
        return this.privilege;
    }

    public int getRootdept() {
        return this.rootdept;
    }

    public int getUsercount() {
        return this.usercount;
    }

    public void setChildren(List<String> children) {
        this.children = children;
    }

    public void setCreatorid(int creatorid) {
        this.creatorid = creatorid;
    }

    public void setCustom(int custom) {
        this.custom = custom;
    }

    public void setDeptconfig(Deptconfig deptconfig) {
        this.deptConfig = deptconfig;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setId(int id2) {
        this.f90743id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setPpath(String ppath) {
        this.ppath = ppath;
    }

    public void setPrivilege(int privilege) {
        this.privilege = privilege;
    }

    public void setRootdept(int rootdept) {
        this.rootdept = rootdept;
    }

    public void setUsercount(int usercount) {
        this.usercount = usercount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStringList(this.children);
        dest.writeLong(this.createtime);
        dest.writeInt(this.creatorid);
        dest.writeInt(this.custom);
        dest.writeParcelable(this.deptConfig, flags);
        dest.writeInt(this.fid);
        dest.writeInt(this.f90743id);
        dest.writeInt(this.level);
        dest.writeString(this.name);
        dest.writeInt(this.open);
        dest.writeInt(this.pid);
        dest.writeString(this.ppath);
        dest.writeInt(this.privilege);
        dest.writeInt(this.rootdept);
        dest.writeInt(this.usercount);
    }
}
