package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Group4Newest implements Parcelable, Comparable<Group> {
    public static final Parcelable.Creator<Group> CREATOR = new C13514a();
    private int attention;
    private String bbsid;
    private int check;
    private String createRealName;
    private String createTime;
    private String createrId;
    private long expireTime;
    private int fid;
    private long folderId;
    private GroupAuth groupAuth;
    private String groupChatId;
    private int groupUnReadMsgCount;

    /* renamed from: id */
    private String f46447id;
    private String inviteCode;
    private int isCheck;
    private int isFolder;
    private int isShow;
    private String ispublicName;
    private int joinState;
    private LastTopic lastTopic;
    private long lastUpdateTime;
    private List<Group> list;
    private String logo;
    private GroupImage logo_img;
    private int mem_count;
    private int memberVisible;
    private String name;
    private long nowTime;
    private Group parent;
    private List<String> photoList;
    private String qrcode_img;
    private int showQrcode;
    private int showQrcode_img;
    private String sinfo;
    private int sort;
    private int source;
    private int status_join;
    private int stype;

    /* renamed from: top, reason: collision with root package name */
    private int f152673top;
    private int topic_Count;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Group4Newest$a */
    public class C13514a implements Parcelable.Creator<Group> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Group createFromParcel(Parcel in2) {
            return new Group(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Group[] newArray(int size) {
            return new Group[size];
        }
    }

    public Group4Newest() {
        this.f46447id = "";
        this.bbsid = "";
        this.status_join = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Group another) {
        return getSort().compareTo(another.getSort());
    }

    public int getAttention() {
        return this.attention;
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

    public String getCreateTime() {
        return this.createTime;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public long getExpireTime() {
        return this.expireTime;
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

    public String getGroupChatId() {
        return this.groupChatId;
    }

    public int getGroupUnReadMsgCount() {
        return this.groupUnReadMsgCount;
    }

    public String getId() {
        return this.f46447id;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public int getIsCheck() {
        return this.isCheck;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public int getIsShow() {
        return this.isShow;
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

    public List<Group> getList() {
        return this.list;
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

    public int getMemberVisible() {
        return this.memberVisible;
    }

    public String getName() {
        return this.name;
    }

    public long getNowTime() {
        return this.nowTime;
    }

    public Group getParent() {
        return this.parent;
    }

    public List<String> getPhotoList() {
        return this.photoList;
    }

    public String getQrcode_img() {
        return this.qrcode_img;
    }

    public int getShowQrcode() {
        return this.showQrcode;
    }

    public int getShowQrcode_img() {
        return this.showQrcode_img;
    }

    public String getSinfo() {
        return this.sinfo;
    }

    public Integer getSort() {
        return Integer.valueOf(this.sort);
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
        return this.f152673top;
    }

    public int getTopic_Count() {
        return this.topic_Count;
    }

    public void setAttention(int attention) {
        this.attention = attention;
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

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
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

    public void setGroupChatId(String groupChatId) {
        this.groupChatId = groupChatId;
    }

    public void setGroupUnReadMsgCount(int groupUnReadMsgCount) {
        this.groupUnReadMsgCount = groupUnReadMsgCount;
    }

    public void setId(String id2) {
        this.f46447id = id2;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public void setIsCheck(int isCheck) {
        this.isCheck = isCheck;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    public void setIsShow(int isShow) {
        this.isShow = isShow;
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

    public void setList(List<Group> list) {
        this.list = list;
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

    public void setMemberVisible(int memberVisible) {
        this.memberVisible = memberVisible;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNowTime(long nowTime) {
        this.nowTime = nowTime;
    }

    public void setParent(Group parent) {
        this.parent = parent;
    }

    public void setPhotoList(List<String> photoList) {
        this.photoList = photoList;
    }

    public void setQrcode_img(String qrcode_img) {
        this.qrcode_img = qrcode_img;
    }

    public void setShowQrcode(int showQrcode) {
        this.showQrcode = showQrcode;
    }

    public void setShowQrcode_img(int showQrcode_img) {
        this.showQrcode_img = showQrcode_img;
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
        this.f152673top = top2;
    }

    public void setTopic_Count(int topic_Count) {
        this.topic_Count = topic_Count;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.createTime);
        dest.writeString(this.logo);
        dest.writeParcelable(this.logo_img, flags);
        dest.writeInt(this.isShow);
        dest.writeString(this.ispublicName);
        dest.writeString(this.createRealName);
        dest.writeLong(this.lastUpdateTime);
        dest.writeInt(this.topic_Count);
        dest.writeParcelable(this.groupAuth, flags);
        dest.writeString(this.f46447id);
        dest.writeInt(this.mem_count);
        dest.writeString(this.name);
        dest.writeString(this.createrId);
        dest.writeParcelable(this.lastTopic, flags);
        dest.writeString(this.bbsid);
        dest.writeTypedList(this.list);
        dest.writeInt(this.status_join);
        dest.writeInt(this.groupUnReadMsgCount);
        dest.writeLong(this.nowTime);
        dest.writeStringList(this.photoList);
        dest.writeInt(this.f152673top);
        dest.writeInt(this.source);
        dest.writeInt(this.joinState);
        dest.writeInt(this.stype);
        dest.writeString(this.sinfo);
        dest.writeInt(this.check);
        dest.writeLong(this.folderId);
        dest.writeInt(this.sort);
        dest.writeInt(this.isFolder);
        dest.writeInt(this.showQrcode);
        dest.writeInt(this.memberVisible);
        dest.writeInt(this.isCheck);
        dest.writeInt(this.showQrcode_img);
        dest.writeString(this.qrcode_img);
        dest.writeString(this.inviteCode);
        dest.writeLong(this.expireTime);
        dest.writeString(this.groupChatId);
        dest.writeInt(this.attention);
    }

    public Group4Newest(Parcel in2) {
        this.f46447id = "";
        this.bbsid = "";
        this.status_join = 1;
        this.fid = in2.readInt();
        this.createTime = in2.readString();
        this.logo = in2.readString();
        this.logo_img = (GroupImage) in2.readParcelable(GroupImage.class.getClassLoader());
        this.isShow = in2.readInt();
        this.ispublicName = in2.readString();
        this.createRealName = in2.readString();
        this.lastUpdateTime = in2.readLong();
        this.topic_Count = in2.readInt();
        this.groupAuth = (GroupAuth) in2.readParcelable(GroupAuth.class.getClassLoader());
        this.f46447id = in2.readString();
        this.mem_count = in2.readInt();
        this.name = in2.readString();
        this.createrId = in2.readString();
        this.lastTopic = (LastTopic) in2.readParcelable(LastTopic.class.getClassLoader());
        this.bbsid = in2.readString();
        this.list = in2.createTypedArrayList(Group.CREATOR);
        this.status_join = in2.readInt();
        this.groupUnReadMsgCount = in2.readInt();
        this.nowTime = in2.readLong();
        this.photoList = in2.createStringArrayList();
        this.f152673top = in2.readInt();
        this.source = in2.readInt();
        this.joinState = in2.readInt();
        this.stype = in2.readInt();
        this.sinfo = in2.readString();
        this.check = in2.readInt();
        this.folderId = in2.readLong();
        this.sort = in2.readInt();
        this.isFolder = in2.readInt();
        this.showQrcode = in2.readInt();
        this.memberVisible = in2.readInt();
        this.isCheck = in2.readInt();
        this.showQrcode_img = in2.readInt();
        this.qrcode_img = in2.readString();
        this.inviteCode = in2.readString();
        this.expireTime = in2.readLong();
        this.groupChatId = in2.readString();
        this.attention = in2.readInt();
    }
}
