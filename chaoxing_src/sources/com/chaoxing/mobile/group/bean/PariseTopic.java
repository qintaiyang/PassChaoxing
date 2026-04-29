package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.Circle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.UserAuth;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseTopic implements Parcelable {
    public static final Parcelable.Creator<PariseTopic> CREATOR = new C13712a();
    private int alreadlyRead;
    private List<Attachment> attachment;
    private int choice;
    private Circle circle;
    private String content;
    private String create_puid;
    private long create_time;
    private String createrFacility;
    private int creatorId;
    private String creatorName;
    private int folderId;
    private Group group;

    /* renamed from: id */
    private int f46949id;
    private List<TopicImage> imgData;
    private int isPraise;
    private int isRepost;
    private LastReply lastReply;
    private String photo;
    private int praise_count;
    private int readPersonCount;
    private int remind;
    private int reply_count;
    private ScoreItem score;
    private String shareUrl;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152681top;
    private TopicBody topicBody;
    private int type;
    private long update_time;
    private UserAuth userAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseTopic$a */
    public class C13712a implements Parcelable.Creator<PariseTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseTopic createFromParcel(Parcel in2) {
            return new PariseTopic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseTopic[] newArray(int size) {
            return new PariseTopic[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAlreadlyRead() {
        return this.alreadlyRead;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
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
        return this.imgData;
    }

    public String getCreate_puid() {
        return this.create_puid;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public Group getGroup() {
        return this.group;
    }

    public int getId() {
        return this.f46949id;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsRepost() {
        return this.isRepost;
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

    public int getReadPersonCount() {
        return this.readPersonCount;
    }

    public int getRemind() {
        return this.remind;
    }

    public int getReply_count() {
        return this.reply_count;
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
        return this.f152681top;
    }

    public TopicBody getTopicBody() {
        return this.topicBody;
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

    public void setAlreadlyRead(int alreadlyRead) {
        this.alreadlyRead = alreadlyRead;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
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
        this.imgData = content_imgs;
    }

    public void setCreate_puid(String create_puid) {
        this.create_puid = create_puid;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(int id2) {
        this.f46949id = id2;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsRepost(int isRepost) {
        this.isRepost = isRepost;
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
        this.f152681top = top2;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.topicBody, flags);
        dest.writeInt(this.choice);
        dest.writeString(this.content);
        dest.writeTypedList(this.imgData);
        dest.writeInt(this.creatorId);
        dest.writeString(this.creatorName);
        dest.writeLong(this.create_time);
        dest.writeInt(this.f46949id);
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
        dest.writeInt(this.f152681top);
        dest.writeInt(this.isRepost);
        dest.writeInt(this.type);
        dest.writeTypedList(this.attachment);
        dest.writeInt(this.readPersonCount);
        dest.writeString(this.shareUrl);
        dest.writeInt(this.alreadlyRead);
        dest.writeString(this.create_puid);
        dest.writeInt(this.remind);
    }

    public PariseTopic(Parcel in2) {
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) in2.readParcelable(TopicBody.class.getClassLoader());
        this.choice = in2.readInt();
        this.content = in2.readString();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
        this.creatorId = in2.readInt();
        this.creatorName = in2.readString();
        this.create_time = in2.readLong();
        this.f46949id = in2.readInt();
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
        this.f152681top = in2.readInt();
        this.isRepost = in2.readInt();
        this.type = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = in2.readInt();
        this.shareUrl = in2.readString();
        this.alreadlyRead = in2.readInt();
        this.create_puid = in2.readString();
        this.remind = in2.readInt();
    }
}
