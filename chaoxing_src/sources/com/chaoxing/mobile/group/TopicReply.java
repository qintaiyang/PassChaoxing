package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReply implements Parcelable {
    public static final Parcelable.Creator<TopicReply> CREATOR = new C13640a();
    private List<AtToInfo> atTo;
    private List<Attachment> attachment;
    private transient int attentionStatus;
    private int choice;
    private String content;
    private String contentTag;
    private long create_time;
    private String createrFacility;
    private int createrPuid;
    private int creater_id;
    private String creater_name;
    private String floor;

    /* renamed from: id */
    private long f46778id;
    private List<TopicImage> img_data;
    private int isAnonymous;
    private boolean isAttachmentFold;
    private boolean isExpend;
    private int isPraise;
    private boolean isShowAll;
    private int isdelete;
    private int lastPage;
    private long parent_id;
    private String photo;
    private String photo120;
    private int praiseCount;
    private TopicReply replyTo;
    private String replyToName;
    private int replyToPuid;
    private int replyToUid;
    private String s_praisecount;
    private ScoreItem score;
    private String screenUrl;
    private List<TopicReply> second_data;
    private int showPraise;

    /* renamed from: top, reason: collision with root package name */
    private int f152679top;
    private int topic_id;
    private String updateText;
    private UserTitle userTitle;
    private List<UserTitle> userTitles;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicReply$a */
    public class C13640a implements Parcelable.Creator<TopicReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicReply createFromParcel(Parcel source) {
            return new TopicReply(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicReply[] newArray(int size) {
            return new TopicReply[size];
        }
    }

    public TopicReply() {
        this.content = "";
        this.s_praisecount = "0";
        this.showPraise = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addS_praisecount(int count) {
        try {
            this.s_praisecount = ((!TextUtils.isEmpty(this.s_praisecount) ? Integer.parseInt(this.s_praisecount) : 0) + count) + "";
        } catch (Exception unused) {
        }
    }

    public CooperateNoteReply converReply() {
        CooperateNoteReply cooperateNoteReply = new CooperateNoteReply();
        cooperateNoteReply.setContent(this.content);
        cooperateNoteReply.setCreaterPuid(this.createrPuid);
        cooperateNoteReply.setCreater_name(this.creater_name);
        cooperateNoteReply.setFloor(this.floor);
        cooperateNoteReply.setId(this.f46778id);
        cooperateNoteReply.setImg_data(this.img_data);
        cooperateNoteReply.setUuid(this.uuid);
        cooperateNoteReply.setCreate_time(this.create_time);
        cooperateNoteReply.setIsdelete(this.isdelete);
        cooperateNoteReply.setParent_id(this.parent_id);
        cooperateNoteReply.setIsPraise(this.isPraise);
        cooperateNoteReply.setPraiseCount(this.praiseCount);
        cooperateNoteReply.setPhoto(this.photo);
        cooperateNoteReply.setAttachment(this.attachment);
        cooperateNoteReply.setReplyToName(this.replyToName);
        cooperateNoteReply.setReplyToPuid(this.replyToPuid);
        cooperateNoteReply.setReplyToUid(this.replyToUid);
        TopicReply topicReply = this.replyTo;
        cooperateNoteReply.setReplyTo(topicReply == null ? null : topicReply.converReply());
        ArrayList arrayList = new ArrayList();
        List<TopicReply> list = this.second_data;
        if (list != null && list != null) {
            Iterator<TopicReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().converReply());
            }
        }
        cooperateNoteReply.setSecond_data(arrayList);
        cooperateNoteReply.setS_praisecount(this.s_praisecount);
        cooperateNoteReply.setShowPraise(this.showPraise);
        return cooperateNoteReply;
    }

    public void delS_praisecount(int count) {
        if (TextUtils.isEmpty(this.s_praisecount)) {
            this.s_praisecount = "0";
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_praisecount) - count;
            if (i11 <= 0) {
                this.s_praisecount = "0";
                return;
            }
            this.s_praisecount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public int getAttentionStatus() {
        return this.attentionStatus;
    }

    public int getChoice() {
        return this.choice;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentTag() {
        return this.contentTag;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public String getCreater_name() {
        return this.creater_name;
    }

    public String getFloor() {
        return this.floor;
    }

    public long getId() {
        return this.f46778id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public int getIsAnonymous() {
        return this.isAnonymous;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsdelete() {
        return this.isdelete;
    }

    public long getParent_id() {
        return this.parent_id;
    }

    public String getPhotoRaw() {
        return this.photo;
    }

    public String getPic120() {
        if (TextUtils.isEmpty(this.photo120)) {
            this.photo120 = C26119y.m106926i(this.photo);
        }
        return this.photo120;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public TopicReply getReplyTo() {
        return this.replyTo;
    }

    public String getReplyToName() {
        return this.replyToName;
    }

    public int getReplyToPuid() {
        return this.replyToPuid;
    }

    public int getReplyToUid() {
        return this.replyToUid;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public ScoreItem getScore() {
        return this.score;
    }

    public String getScreenUrl() {
        return this.screenUrl;
    }

    public List<TopicReply> getSecond_data() {
        return this.second_data;
    }

    public int getShowPraise() {
        return this.showPraise;
    }

    public String getShowSpraisecount() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || "0".equals(this.s_praisecount)) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public int getTop() {
        return this.f152679top;
    }

    public int getTopic_id() {
        return this.topic_id;
    }

    public String getUpdateText() {
        return this.updateText;
    }

    public UserTitle getUserTitle() {
        return this.userTitle;
    }

    public List<UserTitle> getUserTitles() {
        return this.userTitles;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isAttachmentFold() {
        return this.isAttachmentFold;
    }

    public boolean isExpend() {
        return this.isExpend;
    }

    public boolean isShowAll() {
        return this.isShowAll;
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setAttachmentFold(boolean attachmentFold) {
        this.isAttachmentFold = attachmentFold;
    }

    public void setAttentionStatus(int attentionStatus) {
        this.attentionStatus = attentionStatus;
    }

    public void setChoice(int choice) {
        this.choice = choice;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContentTag(String contentTag) {
        this.contentTag = contentTag;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setCreater_name(String creater_name) {
        this.creater_name = creater_name;
    }

    public void setExpend(boolean expend) {
        this.isExpend = expend;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setId(long id2) {
        this.f46778id = id2;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setIsAnonymous(int isAnonymous) {
        this.isAnonymous = isAnonymous;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsdelete(int isdelete) {
        this.isdelete = isdelete;
    }

    public void setParent_id(long parent_id) {
        this.parent_id = parent_id;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
        this.photo120 = null;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReplyTo(TopicReply replyTo) {
        this.replyTo = replyTo;
    }

    public void setReplyToName(String replyToName) {
        this.replyToName = replyToName;
    }

    public void setReplyToPuid(int replyToPuid) {
        this.replyToPuid = replyToPuid;
    }

    public void setReplyToUid(int replyToUid) {
        this.replyToUid = replyToUid;
    }

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setScore(ScoreItem score) {
        this.score = score;
    }

    public void setScreenUrl(String screenUrl) {
        this.screenUrl = screenUrl;
    }

    public void setSecond_data(List<TopicReply> second_data) {
        this.second_data = second_data;
    }

    public void setShowAll(boolean showAll) {
        this.isShowAll = showAll;
    }

    public void setShowPraise(int showPraise) {
        this.showPraise = showPraise;
    }

    public void setTop(int top2) {
        this.f152679top = top2;
    }

    public void setTopic_id(int topic_id) {
        this.topic_id = topic_id;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
    }

    public void setUserTitle(UserTitle userTitle) {
        this.userTitle = userTitle;
    }

    public void setUserTitles(List<UserTitle> userTitles) {
        this.userTitles = userTitles;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeInt(this.creater_id);
        dest.writeInt(this.createrPuid);
        dest.writeString(this.creater_name);
        dest.writeString(this.floor);
        dest.writeLong(this.f46778id);
        dest.writeLong(this.parent_id);
        dest.writeInt(this.topic_id);
        dest.writeString(this.photo);
        dest.writeInt(this.replyToUid);
        dest.writeInt(this.replyToPuid);
        dest.writeString(this.replyToName);
        dest.writeParcelable(this.replyTo, 0);
        dest.writeList(this.second_data);
        dest.writeList(this.img_data);
        dest.writeString(this.updateText);
        dest.writeInt(this.isdelete);
        dest.writeString(this.createrFacility);
        dest.writeList(this.atTo);
        dest.writeInt(this.isPraise);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.f152679top);
        dest.writeTypedList(this.attachment);
        dest.writeParcelable(this.score, flags);
        dest.writeString(this.contentTag);
        dest.writeString(this.uuid);
        dest.writeInt(this.isAnonymous);
        dest.writeInt(this.choice);
        dest.writeBoolean(this.isAttachmentFold);
        dest.writeString(this.screenUrl);
        dest.writeParcelable(this.userTitle, flags);
        dest.writeTypedList(this.userTitles);
        dest.writeString(this.s_praisecount);
        dest.writeInt(this.showPraise);
    }

    public String getPhoto() {
        return getPic120();
    }

    public TopicReply(Parcel source) {
        this.content = "";
        this.s_praisecount = "0";
        this.showPraise = 1;
        this.content = source.readString();
        this.create_time = source.readLong();
        this.creater_id = source.readInt();
        this.createrPuid = source.readInt();
        this.creater_name = source.readString();
        this.floor = source.readString();
        this.f46778id = source.readLong();
        this.parent_id = source.readLong();
        this.topic_id = source.readInt();
        this.photo = source.readString();
        this.replyToUid = source.readInt();
        this.replyToPuid = source.readInt();
        this.replyToName = source.readString();
        this.replyTo = (TopicReply) source.readParcelable(TopicReply.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.second_data = arrayList;
        source.readList(arrayList, TopicReply.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.img_data = arrayList2;
        source.readList(arrayList2, TopicReply.class.getClassLoader());
        this.updateText = source.readString();
        this.isdelete = source.readInt();
        this.createrFacility = source.readString();
        ArrayList arrayList3 = new ArrayList();
        this.atTo = arrayList3;
        source.readList(arrayList3, AtToInfo.class.getClassLoader());
        this.isPraise = source.readInt();
        this.praiseCount = source.readInt();
        this.f152679top = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
        this.score = (ScoreItem) source.readParcelable(ScoreItem.class.getClassLoader());
        this.contentTag = source.readString();
        this.uuid = source.readString();
        this.isAnonymous = source.readInt();
        this.choice = source.readInt();
        this.isAttachmentFold = source.readBoolean();
        this.screenUrl = source.readString();
        this.userTitle = (UserTitle) source.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = source.createTypedArrayList(UserTitle.CREATOR);
        this.s_praisecount = source.readString();
        this.showPraise = source.readInt();
    }
}
