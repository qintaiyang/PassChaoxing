package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.ScoreItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderAndTopic implements Parcelable {
    public static final Parcelable.Creator<TopicFolderAndTopic> CREATOR = new C13625a();
    private int alreadlyRead;
    private List<Attachment> attachment;
    private String bbsid;
    private int choice;
    private Circle circle;
    private int circleId;
    private String content;
    private String content_imgs;
    private List<TopicImage> content_imgs_list;
    private int count;
    private long createTime;
    private String create_puid;
    private long create_time;
    private String createrFacility;
    private int createrId;
    private String createrName;
    private EditorData editorData;
    private InvitationBean firstInvitation;
    private int folderId;
    private String folder_uuid;
    private List<TopicFolderAndTopic> folders;
    private Group group;

    /* renamed from: id */
    private long f46756id;
    private InvitationBean invitation;
    private int isPraise;
    private int isRepost;
    private List<TopicTagsInfo> label;
    private LastReply lastReply;
    private TopicFolder.LastTopic lastTopic;
    private long lastUpdateTime;
    private String name;
    private TopicFolderAndTopic parentFolder;
    private String photo;
    private int pid;
    private int praise_count;
    private List<PrefixItem> prefix;
    private int readPersonCount;
    private int remind;
    private int reply_count;
    private String s_praisecount;
    private String s_replycount;
    private ScoreItem score;
    private String shareUrl;
    private String tags;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152678top;
    private TopicFolderAndTopic topic;
    private TopicBody topicBody;
    private int type;
    private int uid;
    private int unReadCount;
    private long update_time;
    private UserAuth userAuth;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicFolderAndTopic$a */
    public class C13625a implements Parcelable.Creator<TopicFolderAndTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicFolderAndTopic createFromParcel(Parcel source) {
            return new TopicFolderAndTopic(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicFolderAndTopic[] newArray(int size) {
            return new TopicFolderAndTopic[size];
        }
    }

    public TopicFolderAndTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicFolderAndTopic(Parcel in2) {
        this.firstInvitation = (InvitationBean) in2.readParcelable(InvitationBean.class.getClassLoader());
        this.invitation = (InvitationBean) in2.readParcelable(InvitationBean.class.getClassLoader());
        this.topic = (TopicFolderAndTopic) in2.readParcelable(TopicFolderAndTopic.class.getClassLoader());
        this.circleId = in2.readInt();
        this.count = in2.readInt();
        this.createTime = in2.readLong();
        this.name = in2.readString();
        this.uid = in2.readInt();
        this.lastUpdateTime = in2.readLong();
        this.unReadCount = in2.readInt();
        this.lastTopic = (TopicFolder.LastTopic) in2.readParcelable(TopicFolder.LastTopic.class.getClassLoader());
        this.pid = in2.readInt();
        this.folders = in2.createTypedArrayList(CREATOR);
        this.parentFolder = (TopicFolderAndTopic) in2.readParcelable(TopicFolderAndTopic.class.getClassLoader());
        this.folder_uuid = in2.readString();
        this.label = in2.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) in2.readParcelable(TopicBody.class.getClassLoader());
        this.choice = in2.readInt();
        this.content = in2.readString();
        this.content_imgs = in2.readString();
        this.content_imgs_list = in2.createTypedArrayList(TopicImage.CREATOR);
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.create_time = in2.readLong();
        this.f46756id = in2.readLong();
        this.isPraise = in2.readInt();
        this.lastReply = (LastReply) in2.readParcelable(LastReply.class.getClassLoader());
        this.photo = in2.readString();
        this.praise_count = in2.readInt();
        this.reply_count = in2.readInt();
        this.s_praisecount = in2.readString();
        this.s_replycount = in2.readString();
        this.title = in2.readString();
        this.update_time = in2.readLong();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = in2.readString();
        this.folderId = in2.readInt();
        this.circle = (Circle) in2.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) in2.readParcelable(ScoreItem.class.getClassLoader());
        this.f152678top = in2.readInt();
        this.isRepost = in2.readInt();
        this.type = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = in2.readInt();
        this.shareUrl = in2.readString();
        this.alreadlyRead = in2.readInt();
        this.uuid = in2.readString();
        this.bbsid = in2.readString();
        this.create_puid = in2.readString();
        this.remind = in2.readInt();
        this.prefix = in2.createTypedArrayList(PrefixItem.CREATOR);
        this.tags = in2.readString();
        this.editorData = (EditorData) in2.readParcelable(EditorData.class.getClassLoader());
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

    public int getCircleId() {
        return this.circleId;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public List<TopicImage> getContent_imgs_list() {
        return this.content_imgs_list;
    }

    public int getCount() {
        return this.count;
    }

    public long getCreateTime() {
        return this.createTime;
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

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public EditorData getEditorData() {
        return this.editorData;
    }

    public InvitationBean getFirstInvitation() {
        return this.firstInvitation;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public List<TopicFolderAndTopic> getFolders() {
        return this.folders;
    }

    public Group getGroup() {
        return this.group;
    }

    public long getId() {
        return this.f46756id;
    }

    public InvitationBean getInvitation() {
        return this.invitation;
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

    public TopicFolder.LastTopic getLastTopic() {
        return this.lastTopic;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public String getName() {
        return this.name;
    }

    public TopicFolderAndTopic getParentFolder() {
        return this.parentFolder;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getPid() {
        return this.pid;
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

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getS_replycount() {
        return this.s_replycount;
    }

    public ScoreItem getScore() {
        return this.score;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152678top;
    }

    public TopicFolderAndTopic getTopic() {
        return this.topic;
    }

    public TopicBody getTopicBody() {
        return this.topicBody;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnReadCount() {
        return this.unReadCount;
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
        this.firstInvitation = (InvitationBean) source.readParcelable(InvitationBean.class.getClassLoader());
        this.invitation = (InvitationBean) source.readParcelable(InvitationBean.class.getClassLoader());
        this.topic = (TopicFolderAndTopic) source.readParcelable(TopicFolderAndTopic.class.getClassLoader());
        this.circleId = source.readInt();
        this.count = source.readInt();
        this.createTime = source.readLong();
        this.name = source.readString();
        this.uid = source.readInt();
        this.lastUpdateTime = source.readLong();
        this.unReadCount = source.readInt();
        this.lastTopic = (TopicFolder.LastTopic) source.readParcelable(TopicFolder.LastTopic.class.getClassLoader());
        this.pid = source.readInt();
        this.folders = source.createTypedArrayList(CREATOR);
        this.parentFolder = (TopicFolderAndTopic) source.readParcelable(TopicFolderAndTopic.class.getClassLoader());
        this.folder_uuid = source.readString();
        this.label = source.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.group = (Group) source.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) source.readParcelable(TopicBody.class.getClassLoader());
        this.choice = source.readInt();
        this.content = source.readString();
        this.content_imgs = source.readString();
        this.content_imgs_list = source.createTypedArrayList(TopicImage.CREATOR);
        this.createrId = source.readInt();
        this.createrName = source.readString();
        this.create_time = source.readLong();
        this.f46756id = source.readLong();
        this.isPraise = source.readInt();
        this.lastReply = (LastReply) source.readParcelable(LastReply.class.getClassLoader());
        this.photo = source.readString();
        this.praise_count = source.readInt();
        this.reply_count = source.readInt();
        this.s_praisecount = source.readString();
        this.s_replycount = source.readString();
        this.title = source.readString();
        this.update_time = source.readLong();
        this.userAuth = (UserAuth) source.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = source.readString();
        this.folderId = source.readInt();
        this.circle = (Circle) source.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) source.readParcelable(ScoreItem.class.getClassLoader());
        this.f152678top = source.readInt();
        this.isRepost = source.readInt();
        this.type = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = source.readInt();
        this.shareUrl = source.readString();
        this.alreadlyRead = source.readInt();
        this.uuid = source.readString();
        this.bbsid = source.readString();
        this.create_puid = source.readString();
        this.remind = source.readInt();
        this.prefix = source.createTypedArrayList(PrefixItem.CREATOR);
        this.tags = source.readString();
        this.editorData = (EditorData) source.readParcelable(EditorData.class.getClassLoader());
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

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String pContent_imgs) {
        this.content_imgs = pContent_imgs;
    }

    public void setContent_imgs_list(List<TopicImage> pContent_imgs_list) {
        this.content_imgs_list = pContent_imgs_list;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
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

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setEditorData(EditorData editorData) {
        this.editorData = editorData;
    }

    public void setFirstInvitation(InvitationBean firstInvitation) {
        this.firstInvitation = firstInvitation;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setFolder_uuid(String folder_uuid) {
        this.folder_uuid = folder_uuid;
    }

    public void setFolders(List<TopicFolderAndTopic> folders) {
        this.folders = folders;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(long id2) {
        this.f46756id = id2;
    }

    public void setInvitation(InvitationBean invitation) {
        this.invitation = invitation;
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

    public void setLastTopic(TopicFolder.LastTopic lastTopic) {
        this.lastTopic = lastTopic;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentFolder(TopicFolderAndTopic parentFolder) {
        this.parentFolder = parentFolder;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPid(int pid) {
        this.pid = pid;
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

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setS_replycount(String s_replycount) {
        this.s_replycount = s_replycount;
    }

    public void setScore(ScoreItem score) {
        this.score = score;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152678top = top2;
    }

    public void setTopic(TopicFolderAndTopic topic) {
        this.topic = topic;
    }

    public void setTopicBody(TopicBody topicBody) {
        this.topicBody = topicBody;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnReadCount(int unReadCount) {
        this.unReadCount = unReadCount;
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
        dest.writeParcelable(this.firstInvitation, flags);
        dest.writeParcelable(this.invitation, flags);
        dest.writeParcelable(this.topic, flags);
        dest.writeInt(this.circleId);
        dest.writeInt(this.count);
        dest.writeLong(this.createTime);
        dest.writeString(this.name);
        dest.writeInt(this.uid);
        dest.writeLong(this.lastUpdateTime);
        dest.writeInt(this.unReadCount);
        dest.writeParcelable(this.lastTopic, flags);
        dest.writeInt(this.pid);
        dest.writeTypedList(this.folders);
        dest.writeParcelable(this.parentFolder, flags);
        dest.writeString(this.folder_uuid);
        dest.writeTypedList(this.label);
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.topicBody, flags);
        dest.writeInt(this.choice);
        dest.writeString(this.content);
        dest.writeString(this.content_imgs);
        dest.writeTypedList(this.content_imgs_list);
        dest.writeInt(this.createrId);
        dest.writeString(this.createrName);
        dest.writeLong(this.create_time);
        dest.writeLong(this.f46756id);
        dest.writeInt(this.isPraise);
        dest.writeParcelable(this.lastReply, flags);
        dest.writeString(this.photo);
        dest.writeInt(this.praise_count);
        dest.writeInt(this.reply_count);
        dest.writeString(this.s_praisecount);
        dest.writeString(this.s_replycount);
        dest.writeString(this.title);
        dest.writeLong(this.update_time);
        dest.writeParcelable(this.userAuth, flags);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.folderId);
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.score, flags);
        dest.writeInt(this.f152678top);
        dest.writeInt(this.isRepost);
        dest.writeInt(this.type);
        dest.writeTypedList(this.attachment);
        dest.writeInt(this.readPersonCount);
        dest.writeString(this.shareUrl);
        dest.writeInt(this.alreadlyRead);
        dest.writeString(this.uuid);
        dest.writeString(this.bbsid);
        dest.writeString(this.create_puid);
        dest.writeInt(this.remind);
        dest.writeTypedList(this.prefix);
        dest.writeString(this.tags);
        dest.writeParcelable(this.editorData, flags);
    }
}
