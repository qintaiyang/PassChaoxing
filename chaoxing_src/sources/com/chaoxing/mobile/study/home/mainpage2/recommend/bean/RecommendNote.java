package com.chaoxing.mobile.study.home.mainpage2.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendNote implements Parcelable {
    public static final Parcelable.Creator<RecommendNote> CREATOR = new C22471a();
    private String MicroapplicationUrl;
    private int atSourceType;
    private transient String attResCataId;
    private transient String attResKey;
    private List<Attachment> attachment;
    private int canClickReadCount;
    private String cid;
    private int clickPraise;
    private String content;
    private String coverImg;
    private String createrId;
    private String createrName;
    private String createrPuid;
    private transient List<ImageItem> imageItems;
    private List<String> imgs;
    private boolean isFollow;
    private int isPraise;
    private int isRtf;
    private String logo;
    private String microName;
    private int praiseCount;
    private int reply_count;
    private String s_praisecount;
    private String s_replycount;
    private String shareUrl;
    private int showFloor;
    private int showPraise;
    private int showRead;
    private int showReplyPart;
    private transient long timeTag;
    private String title;
    private long updateTime;
    private transient int wCardNumber;
    private transient int wContributorNumber;
    private transient int zCardNumber;
    private transient int zContributorNumber;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote$a */
    public class C22471a implements Parcelable.Creator<RecommendNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendNote createFromParcel(Parcel in2) {
            return new RecommendNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendNote[] newArray(int size) {
            return new RecommendNote[size];
        }
    }

    public RecommendNote() {
        this.s_praisecount = "0";
        this.s_replycount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showRead = 1;
        this.canClickReadCount = 1;
        this.showFloor = 1;
        this.showReplyPart = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addS_praisecount(int count) {
        try {
            this.s_praisecount = ((TextUtils.isEmpty(this.s_praisecount) ? 0 : Integer.parseInt(this.s_praisecount)) + count) + "";
        } catch (Exception unused) {
        }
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

    public String getCid() {
        return this.cid;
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

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public List<ImageItem> getImageItems() {
        return this.imageItems;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMicroName() {
        return this.microName;
    }

    public String getMicroapplicationUrl() {
        return this.MicroapplicationUrl;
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

    public String getShowSpraisecount() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || TextUtils.equals(this.s_praisecount, "0")) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public long getTimeTag() {
        return this.timeTag;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public int getwCardNumber() {
        return this.wCardNumber;
    }

    public int getwContributorNumber() {
        return this.wContributorNumber;
    }

    public int getzCardNumber() {
        return this.zCardNumber;
    }

    public int getzContributorNumber() {
        return this.zContributorNumber;
    }

    public boolean isFollow() {
        return this.isFollow;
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

    public void setCid(String cid) {
        this.cid = cid;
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

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setFollow(boolean follow) {
        this.isFollow = follow;
    }

    public void setImageItems(List<ImageItem> imageItems) {
        this.imageItems = imageItems;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setMicroName(String microName) {
        this.microName = microName;
    }

    public void setMicroapplicationUrl(String microapplicationUrl) {
        this.MicroapplicationUrl = microapplicationUrl;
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

    public void setTimeTag(long timeTag) {
        this.timeTag = timeTag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setwCardNumber(int wCardNumber) {
        this.wCardNumber = wCardNumber;
    }

    public void setwContributorNumber(int wContributorNumber) {
        this.wContributorNumber = wContributorNumber;
    }

    public void setzCardNumber(int zCardNumber) {
        this.zCardNumber = zCardNumber;
    }

    public void setzContributorNumber(int zContributorNumber) {
        this.zContributorNumber = zContributorNumber;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cid);
        parcel.writeString(this.createrId);
        parcel.writeString(this.createrPuid);
        parcel.writeString(this.createrName);
        parcel.writeString(this.coverImg);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.imgs);
        parcel.writeInt(this.isRtf);
        parcel.writeInt(this.praiseCount);
        parcel.writeInt(this.reply_count);
        parcel.writeTypedList(this.attachment);
        parcel.writeString(this.shareUrl);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.isPraise);
        parcel.writeByte(this.isFollow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.logo);
        parcel.writeString(this.MicroapplicationUrl);
        parcel.writeString(this.microName);
        parcel.writeString(this.s_praisecount);
        parcel.writeString(this.s_replycount);
        parcel.writeInt(this.showPraise);
        parcel.writeInt(this.clickPraise);
        parcel.writeInt(this.showRead);
        parcel.writeInt(this.canClickReadCount);
        parcel.writeInt(this.showFloor);
        parcel.writeInt(this.showReplyPart);
    }

    public RecommendNote(Parcel in2) {
        this.s_praisecount = "0";
        this.s_replycount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showRead = 1;
        this.canClickReadCount = 1;
        this.showFloor = 1;
        this.showReplyPart = 1;
        this.cid = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createrName = in2.readString();
        this.coverImg = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.isRtf = in2.readInt();
        this.praiseCount = in2.readInt();
        this.reply_count = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.shareUrl = in2.readString();
        this.updateTime = in2.readLong();
        this.isPraise = in2.readInt();
        this.isFollow = in2.readByte() != 0;
        this.logo = in2.readString();
        this.MicroapplicationUrl = in2.readString();
        this.microName = in2.readString();
        this.atSourceType = in2.readInt();
        this.s_praisecount = in2.readString();
        this.s_replycount = in2.readString();
        this.showPraise = in2.readInt();
        this.clickPraise = in2.readInt();
        this.showRead = in2.readInt();
        this.canClickReadCount = in2.readInt();
        this.showFloor = in2.readInt();
        this.showReplyPart = in2.readInt();
    }
}
