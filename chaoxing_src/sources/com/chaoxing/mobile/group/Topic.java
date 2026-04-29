package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.ScoreItem;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic implements Parcelable {
    public static final Parcelable.Creator<Topic> CREATOR = new C13617a();
    private int alreadlyRead;
    private List<Attachment> attachment;
    private String bbsid;
    private int canClickReadCount;
    private int canSeeReadCount;
    private int choice;
    private Circle circle;
    private int clickPraise;
    private String content;
    private List<TopicImage> content_imgs;
    private String create_puid;
    private long create_time;
    private String createrFacility;
    private int createrId;
    private String createrName;
    private long dId;
    private EditorData editorData;
    private Attachment firstAttachment;
    private int folderId;
    private String folderName;
    private String folderUUID;
    private Group group;

    /* renamed from: id */
    private long f46752id;
    private int isAnonymous;
    private int isAttachmentFold;
    private boolean isClickable;
    private int isDataTrack;
    private int isEdit;
    private int isPraise;
    private int isRepost;
    private int isRtf;
    private List<TopicTagsInfo> label;
    private LastReply lastReply;
    private int lock_reply;
    private String myReplysCount;
    private String photo;
    private int praise_count;
    private List<PrefixItem> prefix;
    private TopicQuoteInfo quoteInfo;
    private int readPersonCount;
    private String reason;
    private int remind;
    private int replySign;
    private int reply_count;
    private String rtf_content;
    private String s_praisecount;
    private String s_readcount;
    private String s_replycount;
    private ScoreItem score;
    private String shareUrl;
    private int showPraise;
    private int showReplyPart;
    private String tags;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152674top;
    private TopicBody topicBody;
    private List<TopicLabelArray> topicLabelArray;
    private long topicReadTime;
    private long topicReplyTime;
    private int topicSync;
    private List<Attachment> transitionAttachment;
    private int type;
    private long update_time;
    private UserAuth userAuth;
    private UserTitle userTitle;
    private List<UserTitle> userTitles;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Topic$a */
    public class C13617a implements Parcelable.Creator<Topic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic createFromParcel(Parcel source) {
            return new Topic(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic[] newArray(int size) {
            return new Topic[size];
        }
    }

    public Topic() {
        this.s_praisecount = "0";
        this.s_readcount = "0";
        this.canClickReadCount = 1;
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
        this.canSeeReadCount = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object pO) {
        if (this == pO) {
            return true;
        }
        return pO != null && getClass() == pO.getClass() && this.f46752id == ((Topic) pO).f46752id;
    }

    public void addDataTrackToAttachemt() {
        AttWebPage att_web;
        List<Attachment> list = this.attachment;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < this.attachment.size(); i11++) {
            if (this.attachment.get(i11).getAttachmentType() == 25 && (att_web = this.attachment.get(i11).getAtt_web()) != null) {
                Group group = this.group;
                if (group != null) {
                    att_web.setIsDataTrack(group.getIsDataTrack());
                } else {
                    att_web.setIsDataTrack(this.isDataTrack);
                }
                att_web.setUuid_isDataTrack(this.uuid);
            }
        }
    }

    public void addS_praisecount(int count) {
        try {
            if (TextUtils.isEmpty(this.s_praisecount)) {
                this.s_praisecount = "0";
                return;
            }
            int i11 = Integer.parseInt(this.s_praisecount) + count;
            if (i11 <= 0) {
                this.s_praisecount = "0";
                return;
            }
            this.s_praisecount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public void addS_replycount(int count) {
        try {
            if (TextUtils.isEmpty(this.s_replycount)) {
                this.s_replycount = "0";
                return;
            }
            int i11 = Integer.parseInt(this.s_replycount) + count;
            if (i11 <= 0) {
                this.s_replycount = "0";
                return;
            }
            this.s_replycount = i11 + "";
        } catch (Exception unused) {
        }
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

    public int getCanClickReadCount() {
        return this.canClickReadCount;
    }

    public int getCanSeeReadCount() {
        return this.canSeeReadCount;
    }

    public int getChoice() {
        return this.choice;
    }

    public Circle getCircle() {
        return this.circle;
    }

    public int getClickPraise() {
        return this.clickPraise;
    }

    public String getContent() {
        return this.content;
    }

    public List<TopicImage> getContent_imgs() {
        return this.content_imgs;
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

    public Attachment getFirstAttachment() {
        return this.firstAttachment;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public String getFolderUUID() {
        return this.folderUUID;
    }

    public Group getGroup() {
        return this.group;
    }

    public long getId() {
        return this.f46752id;
    }

    public int getIsAnonymous() {
        return this.isAnonymous;
    }

    public int getIsAttachmentFold() {
        return this.isAttachmentFold;
    }

    public int getIsDataTrack() {
        return this.isDataTrack;
    }

    public int getIsEdit() {
        return this.isEdit;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsRepost() {
        return this.isRepost;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public List<TopicTagsInfo> getLabel() {
        return this.label;
    }

    public LastReply getLastReply() {
        return this.lastReply;
    }

    public String getMyReplysCount() {
        return this.myReplysCount;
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

    public TopicQuoteInfo getQuoteInfo() {
        return this.quoteInfo;
    }

    public int getReadPersonCount() {
        return this.readPersonCount;
    }

    public String getReason() {
        return this.reason;
    }

    public int getRemind() {
        return this.remind;
    }

    public int getReplySign() {
        return this.replySign;
    }

    public int getReply_count() {
        return this.reply_count;
    }

    public String getRtf_content() {
        return this.rtf_content;
    }

    public String getS_praiseCount2() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || TextUtils.equals(this.s_praisecount, "0")) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getS_readCount2() {
        return !TextUtils.isEmpty(this.s_readcount) ? this.s_readcount : "0";
    }

    public String getS_readcount() {
        return this.s_readcount;
    }

    public String getS_replyCount2() {
        return !TextUtils.isEmpty(this.s_replycount) ? this.s_replycount : "0";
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

    public int getShowPraise() {
        return this.showPraise;
    }

    public int getShowReplyPart() {
        return this.showReplyPart;
    }

    public String getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152674top;
    }

    public TopicBody getTopicBody() {
        return this.topicBody;
    }

    public List<TopicLabelArray> getTopicLabelArray() {
        return this.topicLabelArray;
    }

    public long getTopicReadTime() {
        return this.topicReadTime;
    }

    public long getTopicReplyTime() {
        return this.topicReplyTime;
    }

    public int getTopicSync() {
        return this.topicSync;
    }

    public List<Attachment> getTransitionAttachment() {
        return this.transitionAttachment;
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

    public UserTitle getUserTitle() {
        return this.userTitle;
    }

    public List<UserTitle> getUserTitles() {
        return this.userTitles;
    }

    public String getUuid() {
        return this.uuid;
    }

    public long getdId() {
        return this.dId;
    }

    public int getlockReply() {
        return this.lock_reply;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f46752id));
    }

    public boolean isActiveTopic() {
        Attachment attachment;
        List<Attachment> list = this.attachment;
        return (list == null || list.isEmpty() || (attachment = this.attachment.get(0)) == null || attachment.getAttachmentType() != 30) ? false : true;
    }

    public boolean isClickable() {
        return this.isClickable;
    }

    public boolean isShowPraiseCount() {
        boolean zEquals;
        if (this.showPraise != 1) {
            String s_praiseCount2 = getS_praiseCount2();
            if (TextUtils.isEmpty(s_praiseCount2)) {
                return false;
            }
            zEquals = TextUtils.equals(s_praiseCount2, "0");
        } else {
            if (TextUtils.isEmpty(this.s_praisecount)) {
                return false;
            }
            zEquals = TextUtils.equals(this.s_praisecount, "0");
        }
        return !zEquals;
    }

    public boolean isShowReadCount() {
        if (this.canSeeReadCount != 1 || TextUtils.isEmpty(this.s_readcount)) {
            return false;
        }
        return !TextUtils.equals(this.s_readcount, "0");
    }

    public boolean isShowReplyCount() {
        if (this.showReplyPart != 1 || TextUtils.isEmpty(this.s_replycount)) {
            return false;
        }
        return !TextUtils.equals(this.s_replycount, "0");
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
        this.f46752id = source.readLong();
        this.isPraise = source.readInt();
        this.lastReply = (LastReply) source.readParcelable(LastReply.class.getClassLoader());
        this.photo = source.readString();
        this.praise_count = source.readInt();
        this.s_praisecount = source.readString();
        this.s_readcount = source.readString();
        this.s_replycount = source.readString();
        this.reply_count = source.readInt();
        this.title = source.readString();
        this.update_time = source.readLong();
        this.userAuth = (UserAuth) source.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = source.readString();
        this.folderId = source.readInt();
        this.circle = (Circle) source.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) source.readParcelable(ScoreItem.class.getClassLoader());
        this.f152674top = source.readInt();
        this.isRepost = source.readInt();
        this.type = source.readInt();
        Parcelable.Creator<Attachment> creator = Attachment.CREATOR;
        this.attachment = source.createTypedArrayList(creator);
        this.firstAttachment = (Attachment) source.readParcelable(Attachment.class.getClassLoader());
        this.readPersonCount = source.readInt();
        this.shareUrl = source.readString();
        this.alreadlyRead = source.readInt();
        this.uuid = source.readString();
        this.bbsid = source.readString();
        this.create_puid = source.readString();
        this.remind = source.readInt();
        this.prefix = source.createTypedArrayList(PrefixItem.CREATOR);
        this.tags = source.readString();
        this.dId = source.readLong();
        this.editorData = (EditorData) source.readParcelable(EditorData.class.getClassLoader());
        this.label = source.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.isAnonymous = source.readInt();
        this.reason = source.readString();
        this.isClickable = source.readByte() != 0;
        this.folderName = source.readString();
        this.folderUUID = source.readString();
        this.topicSync = source.readInt();
        this.isEdit = source.readInt();
        this.isRtf = source.readInt();
        this.rtf_content = source.readString();
        this.quoteInfo = (TopicQuoteInfo) source.readParcelable(TopicQuoteInfo.class.getClassLoader());
        this.topicReadTime = source.readLong();
        this.topicReplyTime = source.readLong();
        this.replySign = source.readInt();
        this.isAttachmentFold = source.readInt();
        this.transitionAttachment = source.createTypedArrayList(creator);
        this.myReplysCount = source.readString();
        this.lock_reply = source.readInt();
        this.topicLabelArray = source.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = (UserTitle) source.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = source.createTypedArrayList(UserTitle.CREATOR);
        this.canClickReadCount = source.readInt();
        this.isDataTrack = source.readInt();
        this.showPraise = source.readInt();
        this.clickPraise = source.readInt();
        this.showReplyPart = source.readInt();
        this.canSeeReadCount = source.readInt();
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

    public void setCanClickReadCount(int canClickReadCount) {
        this.canClickReadCount = canClickReadCount;
    }

    public void setCanSeeReadCount(int canSeeReadCount) {
        this.canSeeReadCount = canSeeReadCount;
    }

    public void setChoice(int choice) {
        this.choice = choice;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public void setClickPraise(int clickPraise) {
        this.clickPraise = clickPraise;
    }

    public void setClickable(boolean clickable) {
        this.isClickable = clickable;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(List<TopicImage> content_imgs) {
        this.content_imgs = content_imgs;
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

    public void setFirstAttachment(Attachment firstAttachment) {
        this.firstAttachment = firstAttachment;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setFolderUUID(String folderUUID) {
        this.folderUUID = folderUUID;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(long id2) {
        this.f46752id = id2;
    }

    public void setIsAnonymous(int isAnonymous) {
        this.isAnonymous = isAnonymous;
    }

    public void setIsAttachmentFold(int isAttachmentFold) {
        this.isAttachmentFold = isAttachmentFold;
    }

    public void setIsDataTrack(int isDataTrack) {
        this.isDataTrack = isDataTrack;
    }

    public void setIsEdit(int isEdit) {
        this.isEdit = isEdit;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsRepost(int isRepost) {
        this.isRepost = isRepost;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setLabel(List<TopicTagsInfo> pLabel) {
        this.label = pLabel;
    }

    public void setLastReply(LastReply lastReply) {
        this.lastReply = lastReply;
    }

    public void setMyReplysCount(String myReplysCount) {
        this.myReplysCount = myReplysCount;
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

    public void setQuoteInfo(TopicQuoteInfo quoteInfo) {
        this.quoteInfo = quoteInfo;
    }

    public void setReadPersonCount(int readPersonCount) {
        this.readPersonCount = readPersonCount;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setRemind(int remind) {
        this.remind = remind;
    }

    public void setReplySign(int replySign) {
        this.replySign = replySign;
    }

    public void setReply_count(int reply_count) {
        this.reply_count = reply_count;
    }

    public void setRtf_content(String rtf_content) {
        this.rtf_content = rtf_content;
    }

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setS_readcount(String s_readcount) {
        this.s_readcount = s_readcount;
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

    public void setShowPraise(int showPraise) {
        this.showPraise = showPraise;
    }

    public void setShowReplyPart(int showReplyPart) {
        this.showReplyPart = showReplyPart;
    }

    public void setTags(String pTags) {
        this.tags = pTags;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152674top = top2;
    }

    public void setTopicBody(TopicBody topicBody) {
        this.topicBody = topicBody;
    }

    public void setTopicLabelArray(List<TopicLabelArray> topicLabelArray) {
        this.topicLabelArray = topicLabelArray;
    }

    public void setTopicReadTime(long topicReadTime) {
        this.topicReadTime = topicReadTime;
    }

    public void setTopicReplyTime(long topicReplyTime) {
        this.topicReplyTime = topicReplyTime;
    }

    public void setTopicSync(int topicSync) {
        this.topicSync = topicSync;
    }

    public void setTransitionAttachment(List<Attachment> transitionAttachment) {
        this.transitionAttachment = transitionAttachment;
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

    public void setUserTitle(UserTitle userTitle) {
        this.userTitle = userTitle;
    }

    public void setUserTitles(List<UserTitle> userTitles) {
        this.userTitles = userTitles;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setdId(long dId) {
        this.dId = dId;
    }

    public void setlockReply(int lock_reply) {
        this.lock_reply = lock_reply;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.group, i11);
        parcel.writeParcelable(this.topicBody, i11);
        parcel.writeInt(this.choice);
        parcel.writeString(this.content);
        parcel.writeTypedList(this.content_imgs);
        parcel.writeInt(this.createrId);
        parcel.writeString(this.createrName);
        parcel.writeLong(this.create_time);
        parcel.writeLong(this.f46752id);
        parcel.writeInt(this.isPraise);
        parcel.writeParcelable(this.lastReply, i11);
        parcel.writeString(this.photo);
        parcel.writeInt(this.praise_count);
        parcel.writeString(this.s_praisecount);
        parcel.writeString(this.s_readcount);
        parcel.writeString(this.s_replycount);
        parcel.writeInt(this.reply_count);
        parcel.writeString(this.title);
        parcel.writeLong(this.update_time);
        parcel.writeParcelable(this.userAuth, i11);
        parcel.writeString(this.createrFacility);
        parcel.writeInt(this.folderId);
        parcel.writeParcelable(this.circle, i11);
        parcel.writeParcelable(this.score, i11);
        parcel.writeInt(this.f152674top);
        parcel.writeInt(this.isRepost);
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.attachment);
        parcel.writeParcelable(this.firstAttachment, i11);
        parcel.writeInt(this.readPersonCount);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.alreadlyRead);
        parcel.writeString(this.uuid);
        parcel.writeString(this.bbsid);
        parcel.writeString(this.create_puid);
        parcel.writeInt(this.remind);
        parcel.writeTypedList(this.prefix);
        parcel.writeString(this.tags);
        parcel.writeLong(this.dId);
        parcel.writeParcelable(this.editorData, i11);
        parcel.writeTypedList(this.label);
        parcel.writeInt(this.isAnonymous);
        parcel.writeString(this.reason);
        parcel.writeByte(this.isClickable ? (byte) 1 : (byte) 0);
        parcel.writeString(this.folderName);
        parcel.writeString(this.folderUUID);
        parcel.writeInt(this.topicSync);
        parcel.writeInt(this.isEdit);
        parcel.writeInt(this.isRtf);
        parcel.writeString(this.rtf_content);
        parcel.writeParcelable(this.quoteInfo, i11);
        parcel.writeLong(this.topicReadTime);
        parcel.writeLong(this.topicReplyTime);
        parcel.writeInt(this.replySign);
        parcel.writeInt(this.isAttachmentFold);
        parcel.writeTypedList(this.transitionAttachment);
        parcel.writeString(this.myReplysCount);
        parcel.writeInt(this.lock_reply);
        parcel.writeTypedList(this.topicLabelArray);
        parcel.writeParcelable(this.userTitle, i11);
        parcel.writeTypedList(this.userTitles);
        parcel.writeInt(this.canClickReadCount);
        parcel.writeInt(this.isDataTrack);
        parcel.writeInt(this.showPraise);
        parcel.writeInt(this.clickPraise);
        parcel.writeInt(this.showReplyPart);
        parcel.writeInt(this.canSeeReadCount);
    }

    public String getShowCount(int count, String s_count) {
        if (!TextUtils.isEmpty(s_count)) {
            return s_count;
        }
        if (count > 500) {
            return "500+";
        }
        return count + "";
    }

    public Topic(Parcel in2) {
        this.s_praisecount = "0";
        this.s_readcount = "0";
        this.canClickReadCount = 1;
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
        this.canSeeReadCount = 1;
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.topicBody = (TopicBody) in2.readParcelable(TopicBody.class.getClassLoader());
        this.choice = in2.readInt();
        this.content = in2.readString();
        this.content_imgs = in2.createTypedArrayList(TopicImage.CREATOR);
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.create_time = in2.readLong();
        this.f46752id = in2.readLong();
        this.isPraise = in2.readInt();
        this.lastReply = (LastReply) in2.readParcelable(LastReply.class.getClassLoader());
        this.photo = in2.readString();
        this.praise_count = in2.readInt();
        this.s_praisecount = in2.readString();
        this.s_readcount = in2.readString();
        this.s_replycount = in2.readString();
        this.reply_count = in2.readInt();
        this.title = in2.readString();
        this.update_time = in2.readLong();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.createrFacility = in2.readString();
        this.folderId = in2.readInt();
        this.circle = (Circle) in2.readParcelable(Circle.class.getClassLoader());
        this.score = (ScoreItem) in2.readParcelable(ScoreItem.class.getClassLoader());
        this.f152674top = in2.readInt();
        this.isRepost = in2.readInt();
        this.type = in2.readInt();
        Parcelable.Creator<Attachment> creator = Attachment.CREATOR;
        this.attachment = in2.createTypedArrayList(creator);
        this.firstAttachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.readPersonCount = in2.readInt();
        this.shareUrl = in2.readString();
        this.alreadlyRead = in2.readInt();
        this.uuid = in2.readString();
        this.bbsid = in2.readString();
        this.create_puid = in2.readString();
        this.remind = in2.readInt();
        this.prefix = in2.createTypedArrayList(PrefixItem.CREATOR);
        this.tags = in2.readString();
        this.dId = in2.readLong();
        this.editorData = (EditorData) in2.readParcelable(EditorData.class.getClassLoader());
        this.label = in2.createTypedArrayList(TopicTagsInfo.CREATOR);
        this.isAnonymous = in2.readInt();
        this.reason = in2.readString();
        this.isClickable = in2.readByte() != 0;
        this.folderName = in2.readString();
        this.folderUUID = in2.readString();
        this.topicSync = in2.readInt();
        this.isEdit = in2.readInt();
        this.isRtf = in2.readInt();
        this.rtf_content = in2.readString();
        this.quoteInfo = (TopicQuoteInfo) in2.readParcelable(TopicQuoteInfo.class.getClassLoader());
        this.topicReadTime = in2.readLong();
        this.topicReplyTime = in2.readLong();
        this.replySign = in2.readInt();
        this.isAttachmentFold = in2.readInt();
        this.transitionAttachment = in2.createTypedArrayList(creator);
        this.myReplysCount = in2.readString();
        this.lock_reply = in2.readInt();
        this.topicLabelArray = in2.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = (UserTitle) in2.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = in2.createTypedArrayList(UserTitle.CREATOR);
        this.canClickReadCount = in2.readInt();
        this.isDataTrack = in2.readInt();
        this.showPraise = in2.readInt();
        this.clickPraise = in2.readInt();
        this.showReplyPart = in2.readInt();
        this.canSeeReadCount = in2.readInt();
    }
}
