package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBody implements Parcelable {
    public static final Parcelable.Creator<TopicBody> CREATOR = new C13622a();
    private List<AtToInfo> atTo;
    private List<Attachment> attachment;
    private int canSeeReadCount;
    private int choice;
    private int clickPraise;
    private long create_puid;
    private long create_time;
    private String createrFacility;
    private int createrId;
    private String createrName;
    private long createrPuid;

    /* renamed from: id */
    private long f46754id;
    private List<TopicImage> img_data;
    private int isAnonymous;
    private int isDataTrack;
    private int isPraise;
    private int isRepost;
    private int isRtf;
    private List<TopicTagsBodyInfo> label;
    private int lock_reply;
    private String myReplysCount;
    private String photo;
    private String photo120;
    private int praise_count;
    private List<PraiseUser> praise_users;
    private List<PrefixItem> prefix;
    private TopicQuoteInfo quoteInfo;
    private int readPersonCount;
    private int reply_count;
    private int role;
    private String rtf_content;
    private String s_praisecount;
    private String s_readcount;
    private String s_replycount;
    private ScoreItem score;
    private String shareUrl;
    private int showPraise;
    private int showReplyPart;
    private String source_circleName;
    private String source_createrId;
    private String source_createrName;
    private String text_content;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152676top;
    private List<TopicLabelArray> topicLabelArray;
    private String transInfo;
    private int type;
    private String updateText;
    private UserAuth userAuth;
    private UserTitle userTitle;
    private List<UserTitle> userTitles;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicBody$a */
    public class C13622a implements Parcelable.Creator<TopicBody> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicBody createFromParcel(Parcel source) {
            return new TopicBody(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicBody[] newArray(int size) {
            return new TopicBody[size];
        }
    }

    public TopicBody() {
        this.s_praisecount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
        this.canSeeReadCount = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public int getCanSeeReadCount() {
        return this.canSeeReadCount;
    }

    public int getChoice() {
        return this.choice;
    }

    public int getClickPraise() {
        return this.clickPraise;
    }

    public long getCreate_puid() {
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

    public long getCreaterPuid() {
        return this.createrPuid;
    }

    public long getId() {
        return this.f46754id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public int getIsAnonymous() {
        return this.isAnonymous;
    }

    public int getIsDataTrack() {
        return this.isDataTrack;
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

    public List<TopicTagsBodyInfo> getLabel() {
        return this.label;
    }

    public String getMyReplysCount() {
        return this.myReplysCount;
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

    public int getPraise_count() {
        return this.praise_count;
    }

    public List<PraiseUser> getPraise_users() {
        return this.praise_users;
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

    public int getReply_count() {
        return this.reply_count;
    }

    public int getRole() {
        return this.role;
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

    public String getSource_circleName() {
        return this.source_circleName;
    }

    public String getSource_createrId() {
        return this.source_createrId;
    }

    public String getSource_createrName() {
        return this.source_createrName;
    }

    public String getText_content() {
        return this.text_content;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152676top;
    }

    public List<TopicLabelArray> getTopicLabelArray() {
        return this.topicLabelArray;
    }

    public String getTransInfo() {
        return this.transInfo;
    }

    public int getType() {
        return this.type;
    }

    public String getUpdateText() {
        return this.updateText;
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

    public int getlockReply() {
        return this.lock_reply;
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

    public boolean isShowReplyCount() {
        if (this.showReplyPart != 1 || TextUtils.isEmpty(this.s_replycount)) {
            return false;
        }
        return !TextUtils.equals(this.s_replycount, "0");
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setCanSeeReadCount(int canSeeReadCount) {
        this.canSeeReadCount = canSeeReadCount;
    }

    public void setChoice(int choice) {
        this.choice = choice;
    }

    public void setClickPraise(int clickPraise) {
        this.clickPraise = clickPraise;
    }

    public void setCreate_puid(long create_puid) {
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

    public void setCreaterPuid(long createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setId(long id2) {
        this.f46754id = id2;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setIsAnonymous(int isAnonymous) {
        this.isAnonymous = isAnonymous;
    }

    public void setIsDataTrack(int isDataTrack) {
        this.isDataTrack = isDataTrack;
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

    public void setLabel(List<TopicTagsBodyInfo> pLabel) {
        this.label = pLabel;
    }

    public void setMyReplysCount(String myReplysCount) {
        this.myReplysCount = myReplysCount;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
        this.photo120 = null;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setPraise_users(List<PraiseUser> praise_users) {
        this.praise_users = praise_users;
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

    public void setReply_count(int reply_count) {
        this.reply_count = reply_count;
    }

    public void setRole(int role) {
        this.role = role;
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

    public void setSource_circleName(String source_circleName) {
        this.source_circleName = source_circleName;
    }

    public void setSource_createrId(String source_createrId) {
        this.source_createrId = source_createrId;
    }

    public void setSource_createrName(String source_createrName) {
        this.source_createrName = source_createrName;
    }

    public void setText_content(String text_content) {
        this.text_content = text_content;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152676top = top2;
    }

    public void setTopicLabelArray(List<TopicLabelArray> topicLabelArray) {
        this.topicLabelArray = topicLabelArray;
    }

    public void setTransInfo(String transInfo) {
        this.transInfo = transInfo;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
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

    public void setlockReply(int lock_reply) {
        this.lock_reply = lock_reply;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.text_content);
        dest.writeTypedList(this.img_data);
        dest.writeTypedList(this.praise_users);
        dest.writeString(this.updateText);
        dest.writeInt(this.choice);
        dest.writeLong(this.create_time);
        dest.writeInt(this.createrId);
        dest.writeString(this.createrName);
        dest.writeLong(this.f46754id);
        dest.writeInt(this.isPraise);
        dest.writeString(this.photo);
        dest.writeInt(this.praise_count);
        dest.writeString(this.s_praisecount);
        dest.writeString(this.s_readcount);
        dest.writeString(this.s_replycount);
        dest.writeInt(this.reply_count);
        dest.writeInt(this.role);
        dest.writeInt(this.f152676top);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.isRepost);
        dest.writeString(this.source_circleName);
        dest.writeString(this.source_createrName);
        dest.writeString(this.source_createrId);
        dest.writeInt(this.type);
        dest.writeTypedList(this.attachment);
        dest.writeInt(this.readPersonCount);
        dest.writeString(this.shareUrl);
        dest.writeParcelable(this.userAuth, flags);
        dest.writeParcelable(this.score, flags);
        dest.writeList(this.atTo);
        dest.writeString(this.uuid);
        dest.writeInt(this.isRtf);
        dest.writeString(this.rtf_content);
        dest.writeString(this.transInfo);
        dest.writeLong(this.createrPuid);
        dest.writeLong(this.create_puid);
        dest.writeTypedList(this.label);
        dest.writeInt(this.isAnonymous);
        dest.writeParcelable(this.quoteInfo, flags);
        dest.writeString(this.myReplysCount);
        dest.writeInt(this.lock_reply);
        dest.writeTypedList(this.prefix);
        dest.writeTypedList(this.topicLabelArray);
        dest.writeParcelable(this.userTitle, flags);
        dest.writeTypedList(this.userTitles);
        dest.writeInt(this.isDataTrack);
        dest.writeInt(this.showPraise);
        dest.writeInt(this.clickPraise);
        dest.writeInt(this.showReplyPart);
        dest.writeInt(this.canSeeReadCount);
    }

    public String getPhoto() {
        return getPic120();
    }

    public void readFromParcel(Parcel source) {
        this.title = source.readString();
        this.text_content = source.readString();
        this.img_data = source.createTypedArrayList(TopicImage.CREATOR);
        this.praise_users = source.createTypedArrayList(PraiseUser.CREATOR);
        this.updateText = source.readString();
        this.choice = source.readInt();
        this.create_time = source.readLong();
        this.createrId = source.readInt();
        this.createrName = source.readString();
        this.f46754id = source.readLong();
        this.isPraise = source.readInt();
        this.photo = source.readString();
        this.praise_count = source.readInt();
        this.s_praisecount = source.readString();
        this.s_readcount = source.readString();
        this.s_replycount = source.readString();
        this.reply_count = source.readInt();
        this.role = source.readInt();
        this.f152676top = source.readInt();
        this.createrFacility = source.readString();
        this.isRepost = source.readInt();
        this.source_circleName = source.readString();
        this.source_createrName = source.readString();
        this.source_createrId = source.readString();
        this.type = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = source.readInt();
        this.shareUrl = source.readString();
        this.userAuth = (UserAuth) source.readParcelable(UserAuth.class.getClassLoader());
        this.score = (ScoreItem) source.readParcelable(ScoreItem.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.atTo = arrayList;
        source.readList(arrayList, AtToInfo.class.getClassLoader());
        this.uuid = source.readString();
        this.isRtf = source.readInt();
        this.rtf_content = source.readString();
        this.transInfo = source.readString();
        this.createrPuid = source.readLong();
        this.create_puid = source.readLong();
        this.label = source.createTypedArrayList(TopicTagsBodyInfo.CREATOR);
        this.isAnonymous = source.readInt();
        this.quoteInfo = (TopicQuoteInfo) source.readParcelable(TopicQuoteInfo.class.getClassLoader());
        this.myReplysCount = source.readString();
        this.lock_reply = source.readInt();
        this.prefix = source.createTypedArrayList(PrefixItem.CREATOR);
        this.topicLabelArray = source.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = (UserTitle) source.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = source.createTypedArrayList(UserTitle.CREATOR);
        this.isDataTrack = source.readInt();
        this.showPraise = source.readInt();
        this.clickPraise = source.readInt();
        this.showReplyPart = source.readInt();
        this.canSeeReadCount = source.readInt();
    }

    public TopicBody(Parcel in2) {
        this.s_praisecount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
        this.canSeeReadCount = 1;
        this.title = in2.readString();
        this.text_content = in2.readString();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.praise_users = in2.createTypedArrayList(PraiseUser.CREATOR);
        this.updateText = in2.readString();
        this.choice = in2.readInt();
        this.create_time = in2.readLong();
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.f46754id = in2.readLong();
        this.isPraise = in2.readInt();
        this.photo = in2.readString();
        this.praise_count = in2.readInt();
        this.s_praisecount = in2.readString();
        this.s_readcount = in2.readString();
        this.s_replycount = in2.readString();
        this.reply_count = in2.readInt();
        this.role = in2.readInt();
        this.f152676top = in2.readInt();
        this.createrFacility = in2.readString();
        this.isRepost = in2.readInt();
        this.source_circleName = in2.readString();
        this.source_createrName = in2.readString();
        this.source_createrId = in2.readString();
        this.type = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.readPersonCount = in2.readInt();
        this.shareUrl = in2.readString();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.score = (ScoreItem) in2.readParcelable(ScoreItem.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.atTo = arrayList;
        in2.readList(arrayList, AtToInfo.class.getClassLoader());
        this.uuid = in2.readString();
        this.isRtf = in2.readInt();
        this.rtf_content = in2.readString();
        this.transInfo = in2.readString();
        this.createrPuid = in2.readLong();
        this.create_puid = in2.readLong();
        this.label = in2.createTypedArrayList(TopicTagsBodyInfo.CREATOR);
        this.isAnonymous = in2.readInt();
        this.quoteInfo = (TopicQuoteInfo) in2.readParcelable(TopicQuoteInfo.class.getClassLoader());
        this.myReplysCount = in2.readString();
        this.lock_reply = in2.readInt();
        this.prefix = in2.createTypedArrayList(PrefixItem.CREATOR);
        this.topicLabelArray = in2.createTypedArrayList(TopicLabelArray.CREATOR);
        this.userTitle = (UserTitle) in2.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = in2.createTypedArrayList(UserTitle.CREATOR);
        this.isDataTrack = in2.readInt();
        this.showPraise = in2.readInt();
        this.clickPraise = in2.readInt();
        this.showReplyPart = in2.readInt();
        this.canSeeReadCount = in2.readInt();
    }
}
