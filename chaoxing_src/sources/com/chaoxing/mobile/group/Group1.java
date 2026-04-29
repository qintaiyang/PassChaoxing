package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Group1 implements Parcelable {
    public static final Parcelable.Creator<Group1> CREATOR = new C13513a();
    private String bbsid;
    private int check;
    private String createRealName;
    private long createTime;
    private String createrId;
    private int fid;
    private long folderId;
    private GroupAuth groupAuth;
    private int groupUnReadMsgCount;

    /* renamed from: id */
    private String f46446id;
    private int isCheck;
    private int isFolder;
    private int ispublic;
    private String ispublicName;
    private int joinState;
    private LastTopic lastTopic;
    private long lastUpdateTime;
    private String logo;
    private GroupImage logo_img;
    private int mem_count;
    private String name;
    private long nowTime;
    private List<String> photoList;
    private String sinfo;
    private int sort;
    private int source;
    private int status_join;
    private int stype;

    /* renamed from: top, reason: collision with root package name */
    private int f152672top;
    private int topic_Count;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Group1$a */
    public class C13513a implements Parcelable.Creator<Group1> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Group1 createFromParcel(Parcel source) {
            return new Group1(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Group1[] newArray(int size) {
            return new Group1[size];
        }
    }

    public /* synthetic */ Group1(Parcel parcel, C13513a c13513a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Group1() {
        this.f46446id = "";
        this.bbsid = "";
        this.status_join = 1;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getCheck() {
        return this.check;
    }

    public String getCreateRealName() {
        return this.createRealName;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public int getFid() {
        return this.fid;
    }

    public long getFolderId() {
        return this.folderId;
    }

    public GroupAuth getGroupAuth() {
        return this.groupAuth;
    }

    public int getGroupUnReadMsgCount() {
        return this.groupUnReadMsgCount;
    }

    public String getId() {
        return this.f46446id;
    }

    public int getIsCheck() {
        return this.isCheck;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public int getIspublic() {
        return this.ispublic;
    }

    public String getIspublicName() {
        return this.ispublicName;
    }

    public int getJoinState() {
        return this.joinState;
    }

    public LastTopic getLastTopic() {
        return this.lastTopic;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public String getLogo() {
        return this.logo;
    }

    public GroupImage getLogo_img() {
        return this.logo_img;
    }

    public int getMem_count() {
        return this.mem_count;
    }

    public String getName() {
        return this.name;
    }

    public long getNowTime() {
        return this.nowTime;
    }

    public List<String> getPhotoList() {
        return this.photoList;
    }

    public String getSinfo() {
        return this.sinfo;
    }

    public int getSort() {
        return this.sort;
    }

    public int getSource() {
        return this.source;
    }

    public int getStatus_join() {
        return this.status_join;
    }

    public int getStype() {
        return this.stype;
    }

    public int getTop() {
        return this.f152672top;
    }

    public int getTopic_Count() {
        return this.topic_Count;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCheck(int check) {
        this.check = check;
    }

    public void setCreateRealName(String createRealName) {
        this.createRealName = createRealName;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFolderId(long folderId) {
        this.folderId = folderId;
    }

    public void setGroupAuth(GroupAuth groupAuth) {
        this.groupAuth = groupAuth;
    }

    public void setGroupUnReadMsgCount(int groupUnReadMsgCount) {
        this.groupUnReadMsgCount = groupUnReadMsgCount;
    }

    public void setId(String id2) {
        this.f46446id = id2;
    }

    public void setIsCheck(int isCheck) {
        this.isCheck = isCheck;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    public void setIspublic(int ispublic) {
        this.ispublic = ispublic;
    }

    public void setIspublicName(String ispublicName) {
        this.ispublicName = ispublicName;
    }

    public void setJoinState(int joinState) {
        this.joinState = joinState;
    }

    public void setLastTopic(LastTopic lastTopic) {
        this.lastTopic = lastTopic;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setLogo_img(GroupImage logo_img) {
        this.logo_img = logo_img;
    }

    public void setMem_count(int mem_count) {
        this.mem_count = mem_count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNowTime(long nowTime) {
        this.nowTime = nowTime;
    }

    public void setPhotoList(List<String> photoList) {
        this.photoList = photoList;
    }

    public void setSinfo(String sinfo) {
        this.sinfo = sinfo;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setStatus_join(int status_join) {
        this.status_join = status_join;
    }

    public void setStype(int stype) {
        this.stype = stype;
    }

    public void setTop(int top2) {
        this.f152672top = top2;
    }

    public void setTopic_Count(int topic_Count) {
        this.topic_Count = topic_Count;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeLong(this.createTime);
        dest.writeString(this.logo);
        dest.writeInt(this.ispublic);
        dest.writeString(this.ispublicName);
        dest.writeString(this.createRealName);
        dest.writeLong(this.lastUpdateTime);
        dest.writeInt(this.topic_Count);
        dest.writeParcelable(this.groupAuth, 0);
        dest.writeString(this.f46446id);
        dest.writeInt(this.mem_count);
        dest.writeString(this.name);
        dest.writeString(this.createrId);
        dest.writeParcelable(this.lastTopic, 0);
        dest.writeString(this.bbsid);
        dest.writeInt(this.status_join);
        dest.writeInt(this.groupUnReadMsgCount);
        dest.writeLong(this.nowTime);
        dest.writeList(this.photoList);
        dest.writeInt(this.f152672top);
        dest.writeParcelable(this.logo_img, flags);
        dest.writeInt(this.source);
        dest.writeInt(this.joinState);
        dest.writeInt(this.stype);
        dest.writeString(this.sinfo);
        dest.writeInt(this.check);
        dest.writeInt(this.isCheck);
        dest.writeLong(this.folderId);
        dest.writeInt(this.sort);
        dest.writeInt(this.isFolder);
    }

    private Group1(Parcel in2) {
        this.f46446id = "";
        this.bbsid = "";
        this.status_join = 1;
        this.fid = in2.readInt();
        this.createTime = in2.readLong();
        this.logo = in2.readString();
        this.ispublic = in2.readInt();
        this.ispublicName = in2.readString();
        this.createRealName = in2.readString();
        this.lastUpdateTime = in2.readLong();
        this.topic_Count = in2.readInt();
        this.groupAuth = (GroupAuth) in2.readParcelable(GroupAuth.class.getClassLoader());
        this.f46446id = in2.readString();
        this.mem_count = in2.readInt();
        this.name = in2.readString();
        this.createrId = in2.readString();
        this.lastTopic = (LastTopic) in2.readParcelable(LastTopic.class.getClassLoader());
        this.bbsid = in2.readString();
        this.status_join = in2.readInt();
        this.groupUnReadMsgCount = in2.readInt();
        this.nowTime = in2.readLong();
        ArrayList arrayList = new ArrayList();
        this.photoList = arrayList;
        in2.readList(arrayList, Group.class.getClassLoader());
        this.f152672top = in2.readInt();
        this.logo_img = (GroupImage) in2.readParcelable(GroupImage.class.getClassLoader());
        this.source = in2.readInt();
        this.joinState = in2.readInt();
        this.stype = in2.readInt();
        this.sinfo = in2.readString();
        this.check = in2.readInt();
        this.isCheck = in2.readInt();
        this.folderId = in2.readLong();
        this.sort = in2.readInt();
        this.isFolder = in2.readInt();
    }
}
