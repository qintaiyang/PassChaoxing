package com.chaoxing.mobile.study.home.mainpage2.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.group.Group;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendTopic implements Parcelable {
    public static final Parcelable.Creator<RecommendTopic> CREATOR = new C22472a();
    private int atSourceType;
    private transient String attResCataId;
    private transient String attResKey;
    private List<Attachment> attachment;
    private String bbsid;
    private String circleId;
    private String circleName;
    private int clickPraise;
    private String content;
    private String coverImg;
    private String createrId;
    private String createrName;
    private String createrPic;
    private String createrPuid;
    private transient Group group;

    /* renamed from: id */
    private String f82860id;
    private transient List<ImageItem> imageItems;
    private List<String> imgs;
    private int isDataTrack;
    private int isPraise;
    private int joinState;
    private int mem_count;
    private int praiseCount;
    private int reply_count;
    private String s_praisecount;
    private String s_replycount;
    private String shareUrl;
    private int showPraise;
    private int showReplyPart;
    private transient long timeTag;
    private String title;
    private int topic_Count;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic$a */
    public class C22472a implements Parcelable.Creator<RecommendTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendTopic createFromParcel(Parcel in2) {
            return new RecommendTopic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendTopic[] newArray(int size) {
            return new RecommendTopic[size];
        }
    }

    public RecommendTopic() {
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addDataTrackToAttachemt() {
        AttWebPage att_web;
        List<Attachment> list = this.attachment;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < this.attachment.size(); i11++) {
            if (this.attachment.get(i11).getAttachmentType() == 25 && (att_web = this.attachment.get(i11).getAtt_web()) != null) {
                att_web.setIsDataTrack(this.isDataTrack);
                att_web.setUuid_isDataTrack(this.uuid);
            }
        }
    }

    public void addS_praisecount(int count) throws NumberFormatException {
        if (TextUtils.equals(this.s_praisecount, "-1")) {
            return;
        }
        try {
            if (TextUtils.isEmpty(this.s_praisecount)) {
                return;
            }
            this.s_praisecount = (Integer.parseInt(this.s_praisecount) + count) + "";
        } catch (Exception unused) {
        }
    }

    public void delS_praisecount(int count) {
        if (TextUtils.equals(this.s_praisecount, "-1") || TextUtils.isEmpty(this.s_praisecount)) {
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_praisecount) - count;
            if (i11 <= 0) {
                this.s_praisecount = "";
                return;
            }
            this.s_praisecount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public int getAtSourceType() {
        return this.atSourceType;
    }

    public String getAttResCataId() {
        return this.attResCataId;
    }

    public String getAttResKey() {
        return this.attResKey;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public int getClickPraise() {
        return this.clickPraise;
    }

    public String getContent() {
        return this.content;
    }

    public String getCoverImg() {
        return this.coverImg;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getCreaterPic() {
        return this.createrPic;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public Group getGroup() {
        return this.group;
    }

    public String getId() {
        return this.f82860id;
    }

    public List<ImageItem> getImageItems() {
        return this.imageItems;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public int getIsDataTrack() {
        return this.isDataTrack;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getJoinState() {
        return this.joinState;
    }

    public int getMem_count() {
        return this.mem_count;
    }

    public int getPraiseCount() {
        return this.praiseCount;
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

    public String getShareUrl() {
        return this.shareUrl;
    }

    public int getShowPraise() {
        return this.showPraise;
    }

    public int getShowReplyPart() {
        return this.showReplyPart;
    }

    public String getShowSpraisecount() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || "0".equals(this.s_praisecount)) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public long getTimeTag() {
        return this.timeTag;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTopic_Count() {
        return this.topic_Count;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isShowPraiseCount() {
        boolean zEquals;
        if (this.showPraise != 1) {
            String showSpraisecount = getShowSpraisecount();
            if (TextUtils.isEmpty(showSpraisecount)) {
                return false;
            }
            zEquals = TextUtils.equals(showSpraisecount, "0");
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

    public void setAtSourceType(int atSourceType) {
        this.atSourceType = atSourceType;
    }

    public void setAttResCataId(String attResCataId) {
        this.attResCataId = attResCataId;
    }

    public void setAttResKey(String attResKey) {
        this.attResKey = attResKey;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public void setClickPraise(int clickPraise) {
        this.clickPraise = clickPraise;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCoverImg(String coverImg) {
        this.coverImg = coverImg;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPic(String createrPic) {
        this.createrPic = createrPic;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(String id2) {
        this.f82860id = id2;
    }

    public void setImageItems(List<ImageItem> imageItems) {
        this.imageItems = imageItems;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setIsDataTrack(int isDataTrack) {
        this.isDataTrack = isDataTrack;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setJoinState(int joinState) {
        this.joinState = joinState;
    }

    public void setMem_count(int mem_count) {
        this.mem_count = mem_count;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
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

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setShowPraise(int showPraise) {
        this.showPraise = showPraise;
    }

    public void setShowReplyPart(int showReplyPart) {
        this.showReplyPart = showReplyPart;
    }

    public void setTimeTag(long timeTag) {
        this.timeTag = timeTag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopic_Count(int topic_Count) {
        this.topic_Count = topic_Count;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f82860id);
        dest.writeString(this.coverImg);
        dest.writeString(this.circleId);
        dest.writeString(this.circleName);
        dest.writeInt(this.mem_count);
        dest.writeInt(this.topic_Count);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.reply_count);
        dest.writeString(this.uuid);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.shareUrl);
        dest.writeString(this.createrId);
        dest.writeString(this.createrPuid);
        dest.writeString(this.createrName);
        dest.writeString(this.createrPic);
        dest.writeString(this.bbsid);
        dest.writeStringList(this.imgs);
        dest.writeTypedList(this.attachment);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.joinState);
        dest.writeInt(this.isPraise);
        dest.writeString(this.s_praisecount);
        dest.writeString(this.s_replycount);
        dest.writeInt(this.isDataTrack);
        dest.writeInt(this.showPraise);
        dest.writeInt(this.clickPraise);
        dest.writeInt(this.showReplyPart);
    }

    public RecommendTopic(Parcel in2) {
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showReplyPart = 1;
        this.f82860id = in2.readString();
        this.coverImg = in2.readString();
        this.circleId = in2.readString();
        this.circleName = in2.readString();
        this.mem_count = in2.readInt();
        this.topic_Count = in2.readInt();
        this.praiseCount = in2.readInt();
        this.reply_count = in2.readInt();
        this.uuid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.shareUrl = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createrName = in2.readString();
        this.createrPic = in2.readString();
        this.bbsid = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.updateTime = in2.readLong();
        this.joinState = in2.readInt();
        this.isPraise = in2.readInt();
        this.atSourceType = in2.readInt();
        this.s_praisecount = in2.readString();
        this.s_replycount = in2.readString();
        this.isDataTrack = in2.readInt();
        this.showPraise = in2.readInt();
        this.clickPraise = in2.readInt();
        this.showReplyPart = in2.readInt();
    }
}
