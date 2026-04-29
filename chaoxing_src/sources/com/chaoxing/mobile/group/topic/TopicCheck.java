package com.chaoxing.mobile.group.topic;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.Circle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TopicRepleCheckBean;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicCheck implements Parcelable {
    public static final Parcelable.Creator<TopicCheck> CREATOR = new C14336a();
    private int alreadlyRead;
    private List<Attachment> attachment;
    private String bbsid;
    private int choice;
    private Circle circle;
    private String content;
    private List<TopicImage> content_imgs;
    private long create_time;
    private String createrFacility;
    private int createrId;
    private String createrName;
    private String createrPuid;
    private int folderId;
    private Group group;

    /* renamed from: id */
    private long f49522id;
    private int isAttachmentFold;
    private int isPraise;
    private int isRepost;
    private List<TopicTagsInfo> label;
    private LastReply lastReply;
    private String photo;
    private int praise_count;
    private List<PrefixItem> prefix;
    private int readPersonCount;
    private int remind;
    private int reply_count;
    private long root_id;
    private ScoreItem score;
    private String shareUrl;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152683top;
    private TopicRepleCheckBean topic;
    private TopicBody topicBody;
    private long topic_id;
    private int type;
    private long update_time;
    private UserAuth userAuth;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheck$a */
    public class C14336a implements Parcelable.Creator<TopicCheck> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicCheck createFromParcel(Parcel source) {
            return new TopicCheck(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicCheck[] newArray(int size) {
            return new TopicCheck[size];
        }
    }

    public TopicCheck() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicCheck(Parcel in2) {
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) in2.readParcelable(TopicBody.class.getClassLoader());
        this.choice = in2.readInt();
        this.content = in2.readString();
        this.content_imgs = in2.createTypedArrayList(TopicImage.CREATOR);
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.create_time = in2.readLong();
        this.f49522id = in2.readLong();
        this.isPraise = in2.readInt();
        this.lastReply = (LastReply) in2.readParcelable(LastReply.class.getClassLoader());
        this.photo = in2.readString();
        this.praise_count = in2.readInt();
        this.reply_count = in2.readInt();
        this.title = in2.readString();
        this.update_time = in2.readLong();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = in2.readString();
        this.folderId = in2.readInt();
        this.circle = (Circle) in2.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) in2.readParcelable(ScoreItem.class.getClassLoader());
        this.f152683top = in2.readInt();
        this.isRepost = in2.readInt();
        this.type = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = in2.readInt();
        this.shareUrl = in2.readString();
        this.alreadlyRead = in2.readInt();
        this.uuid = in2.readString();
        this.bbsid = in2.readString();
        this.createrPuid = in2.readString();
        this.remind = in2.readInt();
        this.prefix = in2.createTypedArrayList(PrefixItem.CREATOR);
        this.label = in2.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.topic = (TopicRepleCheckBean) in2.readParcelable(TopicRepleCheckBean.class.getClassLoader());
        this.root_id = in2.readLong();
        this.topic_id = in2.readLong();
        this.isAttachmentFold = in2.readInt();
    }

    public int getAlreadlyRead() {
        return this.alreadlyRead;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getChoice() {
        return this.choice;
    }

    public Circle getCircle() {
        return this.circle;
    }

    public String getContent() {
        return this.content;
    }

    public List<TopicImage> getContent_imgs() {
        return this.content_imgs;
    }

    public String getCreate_puid() {
        return this.createrPuid;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public Group getGroup() {
        return this.group;
    }

    public long getId() {
        return this.f49522id;
    }

    public int getIsAttachmentFold() {
        return this.isAttachmentFold;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsRepost() {
        return this.isRepost;
    }

    public List<TopicTagsInfo> getLabel() {
        return this.label;
    }

    public LastReply getLastReply() {
        return this.lastReply;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public List<PrefixItem> getPrefix() {
        return this.prefix;
    }

    public int getReadPersonCount() {
        return this.readPersonCount;
    }

    public int getRemind() {
        return this.remind;
    }

    public int getReply_count() {
        return this.reply_count;
    }

    public long getRoot_id() {
        return this.root_id;
    }

    public ScoreItem getScore() {
        return this.score;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152683top;
    }

    public TopicRepleCheckBean getTopic() {
        return this.topic;
    }

    public TopicBody getTopicBody() {
        return this.topicBody;
    }

    public long getTopic_id() {
        return this.topic_id;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void readFromParcel(Parcel source) {
        this.group = (Group) source.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) source.readParcelable(TopicBody.class.getClassLoader());
        this.choice = source.readInt();
        this.content = source.readString();
        this.content_imgs = source.createTypedArrayList(TopicImage.CREATOR);
        this.createrId = source.readInt();
        this.createrName = source.readString();
        this.create_time = source.readLong();
        this.f49522id = source.readLong();
        this.isPraise = source.readInt();
        this.lastReply = (LastReply) source.readParcelable(LastReply.class.getClassLoader());
        this.photo = source.readString();
        this.praise_count = source.readInt();
        this.reply_count = source.readInt();
        this.title = source.readString();
        this.update_time = source.readLong();
        this.userAuth = (UserAuth) source.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = source.readString();
        this.folderId = source.readInt();
        this.circle = (Circle) source.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) source.readParcelable(ScoreItem.class.getClassLoader());
        this.f152683top = source.readInt();
        this.isRepost = source.readInt();
        this.type = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = source.readInt();
        this.shareUrl = source.readString();
        this.alreadlyRead = source.readInt();
        this.uuid = source.readString();
        this.bbsid = source.readString();
        this.createrPuid = source.readString();
        this.remind = source.readInt();
        this.prefix = source.createTypedArrayList(PrefixItem.CREATOR);
        this.label = source.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.topic = (TopicRepleCheckBean) source.readParcelable(TopicRepleCheckBean.class.getClassLoader());
        this.root_id = source.readLong();
        this.topic_id = source.readLong();
        this.isAttachmentFold = source.readInt();
    }

    public void setAlreadlyRead(int alreadlyRead) {
        this.alreadlyRead = alreadlyRead;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setChoice(int choice) {
        this.choice = choice;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(List<TopicImage> content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setCreate_puid(String create_puid) {
        this.createrPuid = create_puid;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(long id2) {
        this.f49522id = id2;
    }

    public void setIsAttachmentFold(int isAttachmentFold) {
        this.isAttachmentFold = isAttachmentFold;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsRepost(int isRepost) {
        this.isRepost = isRepost;
    }

    public void setLabel(List<TopicTagsInfo> pLabel) {
        this.label = pLabel;
    }

    public void setLastReply(LastReply lastReply) {
        this.lastReply = lastReply;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setPrefix(List<PrefixItem> prefix) {
        this.prefix = prefix;
    }

    public void setReadPersonCount(int readPersonCount) {
        this.readPersonCount = readPersonCount;
    }

    public void setRemind(int remind) {
        this.remind = remind;
    }

    public void setReply_count(int reply_count) {
        this.reply_count = reply_count;
    }

    public void setScore(ScoreItem score) {
        this.score = score;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152683top = top2;
    }

    public void setTopicBody(TopicBody topicBody) {
        this.topicBody = topicBody;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.topicBody, flags);
        dest.writeInt(this.choice);
        dest.writeString(this.content);
        dest.writeTypedList(this.content_imgs);
        dest.writeInt(this.createrId);
        dest.writeString(this.createrName);
        dest.writeLong(this.create_time);
        dest.writeLong(this.f49522id);
        dest.writeInt(this.isPraise);
        dest.writeParcelable(this.lastReply, flags);
        dest.writeString(this.photo);
        dest.writeInt(this.praise_count);
        dest.writeInt(this.reply_count);
        dest.writeString(this.title);
        dest.writeLong(this.update_time);
        dest.writeParcelable(this.userAuth, flags);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.folderId);
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.score, flags);
        dest.writeInt(this.f152683top);
        dest.writeInt(this.isRepost);
        dest.writeInt(this.type);
        dest.writeTypedList(this.attachment);
        dest.writeInt(this.readPersonCount);
        dest.writeString(this.shareUrl);
        dest.writeInt(this.alreadlyRead);
        dest.writeString(this.uuid);
        dest.writeString(this.bbsid);
        dest.writeString(this.createrPuid);
        dest.writeInt(this.remind);
        dest.writeTypedList(this.prefix);
        dest.writeTypedList(this.label);
        dest.writeParcelable(this.topic, flags);
        dest.writeLong(this.root_id);
        dest.writeLong(this.topic_id);
        dest.writeInt(this.isAttachmentFold);
    }
}
