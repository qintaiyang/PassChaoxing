package com.chaoxing.mobile.messagecenter;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageProfile implements Serializable, Cloneable {
    public static final int STATE_READ = 0;
    public static final int STATE_UNREAD = 1;
    public static final int TYPE_AUDIO = 10;
    public static final int TYPE_BOOK = 3;
    public static final int TYPE_JOURNAL = 4;
    public static final int TYPE_NEWSPAPER = 5;
    public static final int TYPE_OPDS_BOOK = 6;
    public static final int TYPE_OUTSIDE_NEWS = 7;
    public static final int TYPE_RICH_TEXT = 8;
    public static final int TYPE_RSS = 1;
    public static final int TYPE_RSS_NEWSPAPER = 2;
    public static final int TYPE_VIDEO = 9;
    private static final long serialVersionUID = 1;
    private String abname;
    private int atype;
    private String body;
    private int cataid;
    private String cataname;
    private MessageCategory category;
    private String description;
    private long endtime;

    /* renamed from: id */
    private String f61314id;
    private String idCode;
    private int invaild;
    private String logoimg;
    private String messageID;
    private String noticeUUID;
    private String pid;
    private String sender;
    private String sendername;
    private long sendtime;
    private String sid;
    private String sound;
    private String title;
    private int totalCount;
    private int typeid;
    private String typename;
    private String uid;
    private int unread;
    private long updatetime;
    private String wlogo;
    private String wst;

    /* renamed from: wt */
    private String f61315wt;

    public String getAbname() {
        return this.abname;
    }

    public int getAtype() {
        return this.atype;
    }

    public String getBody() {
        return this.body;
    }

    public int getCataid() {
        return this.cataid;
    }

    public String getCataname() {
        return this.cataname;
    }

    public MessageCategory getCategory() {
        return this.category;
    }

    public String getDescription() {
        return this.description;
    }

    public long getEndtime() {
        return this.endtime;
    }

    public String getId() {
        return this.f61314id;
    }

    public String getIdCode() {
        return this.idCode;
    }

    public int getInvaild() {
        return this.invaild;
    }

    public String getLogoimg() {
        return this.logoimg;
    }

    public String getMessageID() {
        return this.messageID;
    }

    public String getNoticeUUID() {
        return this.noticeUUID;
    }

    public String getPid() {
        return this.pid;
    }

    public String getSender() {
        return this.sender;
    }

    public String getSendername() {
        return this.sendername;
    }

    public long getSendtime() {
        return this.sendtime;
    }

    public String getSid() {
        return this.sid;
    }

    public String getSound() {
        return this.sound;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public int getTypeid() {
        return this.typeid;
    }

    public String getTypename() {
        return this.typename;
    }

    public String getUid() {
        return this.uid;
    }

    public int getUnread() {
        return this.unread;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public String getWlogo() {
        return this.wlogo;
    }

    public String getWst() {
        return this.wst;
    }

    public String getWt() {
        return this.f61315wt;
    }

    public void setAbname(String abname) {
        this.abname = abname;
    }

    public void setAtype(int atype) {
        this.atype = atype;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setCataid(int cataid) {
        this.cataid = cataid;
    }

    public void setCataname(String cataname) {
        this.cataname = cataname;
    }

    public void setCategory(MessageCategory category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setEndtime(long endtime) {
        this.endtime = endtime;
    }

    public void setId(String id2) {
        this.f61314id = id2;
    }

    public void setIdCode(String idCode) {
        this.idCode = idCode;
    }

    public void setInvaild(int invaild) {
        this.invaild = invaild;
    }

    public void setLogoimg(String logoimg) {
        this.logoimg = logoimg;
    }

    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }

    public void setNoticeUUID(String noticeUUID) {
        this.noticeUUID = noticeUUID;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setSendername(String sendername) {
        this.sendername = sendername;
    }

    public void setSendtime(long sendtime) {
        this.sendtime = sendtime;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void setTypeid(int typeid) {
        this.typeid = typeid;
    }

    public void setTypename(String typename) {
        this.typename = typename;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    public void setWlogo(String wlogo) {
        this.wlogo = wlogo;
    }

    public void setWst(String wst) {
        this.wst = wst;
    }

    public void setWt(String wt2) {
        this.f61315wt = wt2;
    }

    public String toString() {
        return "MessageProfile [category=" + this.category + ", id=" + this.f61314id + ", uid=" + this.uid + ", cataid=" + this.cataid + ", typeid=" + this.typeid + ", title=" + this.title + ", sender=" + this.sender + ", sendername=" + this.sendername + ", sendtime=" + this.sendtime + ", endtime=" + this.endtime + ", updatetime=" + this.updatetime + ", description=" + this.description + ", body=" + this.body + ", invaild=" + this.invaild + ", unread=" + this.unread + ", totalCount=" + this.totalCount + "]";
    }

    public Object clone() throws CloneNotSupportedException {
        MessageProfile messageProfile = (MessageProfile) super.clone();
        messageProfile.category = (MessageCategory) this.category.clone();
        return messageProfile;
    }
}
