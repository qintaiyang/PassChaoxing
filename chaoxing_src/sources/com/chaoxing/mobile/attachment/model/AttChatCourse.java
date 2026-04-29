package com.chaoxing.mobile.attachment.model;

import ae.C0133a;
import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import com.chaoxing.mobile.attachment.bean.GroupDiscussParm;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttChatCourse implements Parcelable {
    public static final Parcelable.Creator<AttChatCourse> CREATOR = new C8301a();
    private int activeType;
    private String aid;
    private int atype;
    private String atypeName;
    private String cardStatusTip;
    private AttCourseInfo courseInfo;
    private String createtime;
    private String curl;
    private HashMap description;
    private String extraInfo;
    private String general;
    private GroupDiscussParm group;

    /* renamed from: id */
    private String f27089id;
    private int ifReview;
    private int ishtml;
    private transient Object liveParams;
    private String logo;
    transient Object mLiveStatus;
    private int msgStatus;
    private long msgTime;
    private String pcUrl;
    private String planId;
    private String sendurl;
    private int sort;
    private String sourcename;
    private String startends;
    private int status;
    private String subTitle;
    private String timeLongch;
    private String title;
    private String tjTitle;
    private int toolbarType;
    private int type;
    private String typeTitle;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttChatCourse$a */
    public class C8301a implements Parcelable.Creator<AttChatCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttChatCourse createFromParcel(Parcel parcel) {
            return new AttChatCourse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttChatCourse[] newArray(int i11) {
            return new AttChatCourse[i11];
        }
    }

    public AttChatCourse() {
        this.toolbarType = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setDescription(HashMap map) {
        this.liveParams = null;
        this.description = map;
    }

    public int getActiveType() {
        return this.activeType;
    }

    public String getAid() {
        return this.aid;
    }

    public int getAtype() {
        return this.atype;
    }

    public String getAtypeName() {
        return this.atypeName;
    }

    public String getCardStatusTip() {
        return this.cardStatusTip;
    }

    public AttCourseInfo getCourseInfo() {
        return this.courseInfo;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getCurl() {
        return this.curl;
    }

    public HashMap getDescription() {
        return this.description;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getGeneral() {
        return this.general;
    }

    public GroupDiscussParm getGroup() {
        return this.group;
    }

    public String getId() {
        return this.f27089id;
    }

    public int getIfReview() {
        return this.ifReview;
    }

    public int getIshtml() {
        return this.ishtml;
    }

    public <T> T getLiveParams(Class<T> cls) {
        HashMap map = this.description;
        if (map != null && this.liveParams == null && this.type == 4) {
            try {
                this.description.put("liveId", String.valueOf((long) Double.parseDouble(map.get("liveId") + "")));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.liveParams = C0133a.m639d().m107935r(C0133a.m639d().m107913D(this.description), cls);
        }
        Object obj = this.liveParams;
        if (obj == null || !cls.isAssignableFrom(obj.getClass())) {
            return null;
        }
        return (T) this.liveParams;
    }

    public <T> T getLiveStatus(Class<T> cls) {
        Object obj = this.mLiveStatus;
        if (obj == null || !cls.isAssignableFrom(obj.getClass())) {
            return null;
        }
        return (T) this.mLiveStatus;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getMsgStatus() {
        return this.msgStatus;
    }

    public long getMsgTime() {
        return this.msgTime;
    }

    public String getPcUrl() {
        return this.pcUrl;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getSendurl() {
        return this.sendurl;
    }

    public int getSort() {
        return this.sort;
    }

    public String getSourcename() {
        return this.sourcename;
    }

    public String getStartends() {
        return this.startends;
    }

    public int getStatus() {
        return this.status;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTimeLongch() {
        return this.timeLongch;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTjTitle() {
        return this.tjTitle;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public String getUrl() {
        return this.url;
    }

    public void setActiveType(int i11) {
        this.activeType = i11;
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAtype(int i11) {
        this.atype = i11;
    }

    public void setAtypeName(String str) {
        this.atypeName = str;
    }

    public void setCardStatusTip(String str) {
        this.cardStatusTip = str;
    }

    public void setCourseInfo(AttCourseInfo attCourseInfo) {
        this.courseInfo = attCourseInfo;
    }

    public void setCreatetime(String str) {
        this.createtime = str;
    }

    public void setCurl(String str) {
        this.curl = str;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public void setGeneral(String str) {
        this.general = str;
    }

    public void setGroup(GroupDiscussParm groupDiscussParm) {
        this.group = groupDiscussParm;
    }

    public void setId(String str) {
        this.f27089id = str;
    }

    public void setIfReview(int i11) {
        this.ifReview = i11;
    }

    public void setIshtml(int i11) {
        this.ishtml = i11;
    }

    public void setLiveParams(Object obj) {
        this.liveParams = obj;
    }

    public void setLiveStatus(Object obj) {
        this.mLiveStatus = obj;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setMsgStatus(int i11) {
        this.msgStatus = i11;
    }

    public void setMsgTime(long j11) {
        this.msgTime = j11;
    }

    public void setPcUrl(String str) {
        this.pcUrl = str;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }

    public void setSendurl(String str) {
        this.sendurl = str;
    }

    public void setSort(int i11) {
        this.sort = i11;
    }

    public void setSourcename(String str) {
        this.sourcename = str;
    }

    public void setStartends(String str) {
        this.startends = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTimeLongch(String str) {
        this.timeLongch = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTjTitle(String str) {
        this.tjTitle = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setTypeTitle(String str) {
        this.typeTitle = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27089id);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.url);
        parcel.writeString(this.logo);
        parcel.writeInt(this.type);
        parcel.writeInt(this.status);
        parcel.writeInt(this.msgStatus);
        parcel.writeLong(this.msgTime);
        parcel.writeInt(this.toolbarType);
        parcel.writeSerializable(this.description);
        parcel.writeString(this.typeTitle);
        parcel.writeString(this.tjTitle);
        parcel.writeString(this.startends);
        parcel.writeInt(this.activeType);
        parcel.writeInt(this.ifReview);
        parcel.writeString(this.extraInfo);
        parcel.writeInt(this.ishtml);
        parcel.writeString(this.sendurl);
        parcel.writeString(this.timeLongch);
        parcel.writeString(this.cardStatusTip);
        parcel.writeParcelable(this.courseInfo, i11);
        parcel.writeParcelable(this.group, i11);
        parcel.writeString(this.aid);
        parcel.writeString(this.planId);
        parcel.writeInt(this.sort);
        parcel.writeString(this.curl);
        parcel.writeString(this.general);
        parcel.writeString(this.createtime);
        parcel.writeString(this.sourcename);
        parcel.writeInt(this.atype);
        parcel.writeString(this.atypeName);
        parcel.writeString(this.pcUrl);
    }

    public AttChatCourse(Parcel parcel) {
        this.toolbarType = 1;
        this.f27089id = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.url = parcel.readString();
        this.logo = parcel.readString();
        this.type = parcel.readInt();
        this.status = parcel.readInt();
        this.msgStatus = parcel.readInt();
        this.msgTime = parcel.readLong();
        this.toolbarType = parcel.readInt();
        this.description = (HashMap) parcel.readSerializable();
        this.typeTitle = parcel.readString();
        this.tjTitle = parcel.readString();
        this.startends = parcel.readString();
        this.activeType = parcel.readInt();
        this.ifReview = parcel.readInt();
        this.extraInfo = parcel.readString();
        this.ishtml = parcel.readInt();
        this.sendurl = parcel.readString();
        this.timeLongch = parcel.readString();
        this.cardStatusTip = parcel.readString();
        this.courseInfo = (AttCourseInfo) parcel.readParcelable(AttCourseInfo.class.getClassLoader());
        this.group = (GroupDiscussParm) parcel.readParcelable(GroupDiscussParm.class.getClassLoader());
        this.aid = parcel.readString();
        this.planId = parcel.readString();
        this.sort = parcel.readInt();
        this.curl = parcel.readString();
        this.general = parcel.readString();
        this.createtime = parcel.readString();
        this.sourcename = parcel.readString();
        this.atype = parcel.readInt();
        this.atypeName = parcel.readString();
        this.pcUrl = parcel.readString();
    }
}
