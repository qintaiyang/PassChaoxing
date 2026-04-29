package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.fanzhou.util.C26119y;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteInfo extends Note {
    public static final Parcelable.Creator<NoteInfo> CREATOR = new C17290a();
    private int canClickReadCount;
    private int clickPraise;
    private boolean cooperate;
    private String createrId;
    private String createrName;
    private String createrPic;
    private String createrPic120;
    private String createrPuid;
    private UserFlower flowerData;
    private long hashId;
    private int hideNotebook;
    private int imgs_size;
    private int isPraise;
    private String jumpType;
    private LastReply lastReply;
    private String noteDraftCid;
    private String notebookName;
    private int openedState;
    private NoteBook parent;
    private String photo;
    private int praise_count;
    private List<PraiseUser> praise_users;
    private boolean praiseing;
    private int readCount;
    private int readPersonCount;
    private int reply_count;
    private String s_praisecount;
    private String s_readcount;
    private String s_replycount;
    private String schoolname;
    private int shareCount;
    private int showFloor;
    private int showPraise;
    private int showRead;
    private int showReplyPart;
    private String updateText;
    private String updateTimeStr;
    private String url;
    private UserAuth userAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteInfo$a */
    public class C17290a implements Parcelable.Creator<NoteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteInfo createFromParcel(Parcel source) {
            return new NoteInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteInfo[] newArray(int size) {
            return new NoteInfo[size];
        }
    }

    public NoteInfo() {
        this.praiseing = false;
        this.s_readcount = "0";
        this.s_praisecount = "0";
        this.s_replycount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showRead = 1;
        this.canClickReadCount = 1;
        this.showFloor = 1;
        this.showReplyPart = 1;
    }

    @Override // com.chaoxing.mobile.note.Note, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static NoteInfo convertFromNote(Note note) {
        NoteInfo noteInfo = new NoteInfo();
        noteInfo.setCid(note.getCid());
        noteInfo.setNotebookCid(note.getNotebookCid());
        noteInfo.setHejiCid(note.getHejiCid());
        noteInfo.setTitle(note.getTitle());
        noteInfo.setContent(note.getContent());
        noteInfo.setCreateTime(note.getCreateTime());
        noteInfo.setUpdateTime(note.getUpdateTime());
        noteInfo.setImgsStr(note.getImgsStr());
        noteInfo.setVersion(note.getVersion());
        noteInfo.setEditStatus(note.getEditStatus());
        noteInfo.setTop(note.getTop());
        noteInfo.setType(note.getType());
        noteInfo.setImgs(note.getImgs());
        noteInfo.setAttachment(note.getAttachment());
        noteInfo.setSort(note.getSort());
        noteInfo.setAttachments(note.getAttachments());
        noteInfo.setTag(note.getTag());
        noteInfo.setResourcesId(note.getResourcesId());
        noteInfo.setResourcesType(note.getResourcesType());
        noteInfo.setEditorId(note.getEditorId());
        noteInfo.setEditorData(note.getEditorData());
        noteInfo.setIsRtf(note.getIsRtf());
        noteInfo.setExtension(note.getExtension());
        noteInfo.setTransInfo(note.getTransInfo());
        noteInfo.setCategory(note.getCategory());
        noteInfo.setShareUrl(note.getShareUrl());
        return noteInfo;
    }

    public static NoteInfo convertFromNote2(Note note) {
        NoteInfo noteInfo = new NoteInfo();
        noteInfo.setCid(note.getCid());
        noteInfo.setNotebookCid(note.getNotebookCid());
        noteInfo.setHejiCid(note.getHejiCid());
        noteInfo.setTitle(note.getTitle());
        noteInfo.setContent(note.getContent());
        noteInfo.setCreateTime(note.getCreateTime());
        noteInfo.setUpdateTime(note.getUpdateTime());
        noteInfo.setImgsStr(note.getImgsStr());
        noteInfo.setVersion(note.getVersion());
        noteInfo.setEditStatus(note.getEditStatus());
        noteInfo.setTop(note.getTop());
        noteInfo.setType(note.getType());
        noteInfo.setImgs(note.getImgs());
        noteInfo.setAttachment2(note.getAttachment2());
        noteInfo.setSort(note.getSort());
        noteInfo.setAttachments(note.getAttachments());
        noteInfo.setTag(note.getTag());
        noteInfo.setResourcesType(note.getResourcesType());
        noteInfo.setResourcesId(note.getResourcesId());
        noteInfo.setEditorId(note.getEditorId());
        noteInfo.setIsRtf(note.getIsRtf());
        noteInfo.setExtension(note.getExtension());
        noteInfo.setTransInfo(note.getTransInfo());
        noteInfo.setCategory(note.getCategory());
        noteInfo.setShareUrl(note.getShareUrl());
        return noteInfo;
    }

    public void addS_praisecount(int count) {
        try {
            this.s_praisecount = ((TextUtils.isEmpty(this.s_praisecount) ? 0 : Integer.parseInt(this.s_praisecount)) + count) + "";
        } catch (Exception unused) {
        }
    }

    public void addS_replycount(int count) {
        try {
            this.s_replycount = ((TextUtils.isEmpty(this.s_replycount) ? 0 : Integer.parseInt(this.s_replycount)) + count) + "";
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

    public void delS_replycount(int count) {
        if (TextUtils.isEmpty(this.s_replycount)) {
            this.s_replycount = "0";
            return;
        }
        try {
            int i11 = Integer.parseInt(this.s_replycount) - count;
            if (i11 <= 0) {
                this.s_replycount = "0";
                return;
            }
            this.s_replycount = i11 + "";
        } catch (Exception unused) {
        }
    }

    public int getCanClickReadCount() {
        return this.canClickReadCount;
    }

    public int getClickPraise() {
        return this.clickPraise;
    }

    public boolean getCooperate() {
        return this.cooperate;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getCreaterPic120() {
        if (TextUtils.isEmpty(this.createrPic120)) {
            this.createrPic120 = C26119y.m106926i(this.createrPic);
        }
        return this.createrPic120;
    }

    public String getCreaterPicRaw() {
        return this.createrPic;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public UserFlower getFlowerData() {
        return this.flowerData;
    }

    public long getHashId() {
        if (this.hashId == 0) {
            this.hashId = getCid().hashCode();
        }
        return this.hashId;
    }

    public int getHideNotebook() {
        return this.hideNotebook;
    }

    public int getImgs_size() {
        return this.imgs_size;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public String getJumpType() {
        return this.jumpType;
    }

    public LastReply getLastReply() {
        return this.lastReply;
    }

    public String getNoteDraftCid() {
        return this.noteDraftCid;
    }

    public String getNotebookName() {
        return this.notebookName;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public NoteBook getParent() {
        return this.parent;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public List<PraiseUser> getPraise_users() {
        return this.praise_users;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getReadPersonCount() {
        return this.readPersonCount;
    }

    public int getReply_count() {
        return this.reply_count;
    }

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getS_readcount() {
        return this.s_readcount;
    }

    public String getS_replycount() {
        return this.s_replycount;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getShareCount() {
        return this.shareCount;
    }

    public int getShowFloor() {
        return this.showFloor;
    }

    public int getShowPraise() {
        return this.showPraise;
    }

    public int getShowRead() {
        return this.showRead;
    }

    public int getShowReplyPart() {
        return this.showReplyPart;
    }

    public String getShowSpraisecount() {
        return (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount) || TextUtils.equals(this.s_praisecount, "0")) ? this.isPraise == 0 ? "" : "1" : this.s_praisecount;
    }

    public String getUpdateText() {
        return this.updateText;
    }

    public String getUpdateTimeStr() {
        return this.updateTimeStr;
    }

    public String getUrl() {
        return this.url;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    @Override // com.chaoxing.mobile.note.Note
    public boolean isCooperate() {
        return this.cooperate || super.isCooperate();
    }

    public boolean isPraiseing() {
        return this.praiseing;
    }

    public boolean isShowPraiseCount() {
        if (this.showPraise != 1 || TextUtils.isEmpty(this.s_praisecount)) {
            return false;
        }
        return !TextUtils.equals(this.s_praisecount, "0");
    }

    public boolean isShowPraiseCount2() {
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

    public boolean isShowReadCount() {
        if (this.showRead != 1 || TextUtils.isEmpty(this.s_readcount)) {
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

    public void setCanClickReadCount(int canClickReadCount) {
        this.canClickReadCount = canClickReadCount;
    }

    public void setClickPraise(int clickPraise) {
        this.clickPraise = clickPraise;
    }

    public void setCooperate(boolean cooperate) {
        this.cooperate = cooperate;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPic(String createrPic) {
        this.createrPic = createrPic;
        this.createrPic120 = null;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setFlowerData(UserFlower flowerData) {
        this.flowerData = flowerData;
    }

    public void setHashId(long hashId) {
        this.hashId = hashId;
    }

    public void setHideNotebook(int hideNotebook) {
        this.hideNotebook = hideNotebook;
    }

    public void setImgs_size(int imgs_size) {
        this.imgs_size = imgs_size;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setJumpType(String jumpType) {
        this.jumpType = jumpType;
    }

    public void setLastReply(LastReply lastReply) {
        this.lastReply = lastReply;
    }

    public void setNoteDraftCid(String noteDraftCid) {
        this.noteDraftCid = noteDraftCid;
    }

    public void setNotebookName(String notebookName) {
        this.notebookName = notebookName;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    public void setParent(NoteBook parent) {
        this.parent = parent;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setPraise_users(List<PraiseUser> praise_users) {
        this.praise_users = praise_users;
    }

    public void setPraiseing(boolean praiseing) {
        this.praiseing = praiseing;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public void setReadPersonCount(int readPersonCount) {
        this.readPersonCount = readPersonCount;
    }

    public void setReply_count(int reply_count) {
        this.reply_count = reply_count;
    }

    public void setS_praisecount(String s_spraisecount) {
        this.s_praisecount = s_spraisecount;
    }

    public void setS_readcount(String s_readcount) {
        this.s_readcount = s_readcount;
    }

    public void setS_replycount(String s_replycount) {
        this.s_replycount = s_replycount;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setShareCount(int shareCount) {
        this.shareCount = shareCount;
    }

    public void setShowFloor(int showFloor) {
        this.showFloor = showFloor;
    }

    public void setShowPraise(int showPraise) {
        this.showPraise = showPraise;
    }

    public void setShowRead(int showRead) {
        this.showRead = showRead;
    }

    public void setShowReplyPart(int showReplyPart) {
        this.showReplyPart = showReplyPart;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
    }

    public void setUpdateTimeStr(String updateTimeStr) {
        this.updateTimeStr = updateTimeStr;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    public String getCreaterPic() {
        return getCreaterPic120();
    }

    @Override // com.chaoxing.mobile.note.Note, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.praise_count);
        parcel.writeInt(this.reply_count);
        parcel.writeString(this.createrId);
        parcel.writeString(this.createrPuid);
        parcel.writeString(this.createrName);
        parcel.writeString(this.createrPic);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.photo);
        parcel.writeString(this.notebookName);
        parcel.writeString(this.updateText);
        parcel.writeString(this.updateTimeStr);
        parcel.writeTypedList(this.praise_users);
        parcel.writeByte(this.praiseing ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.flowerData, i11);
        parcel.writeInt(this.readCount);
        parcel.writeInt(this.readPersonCount);
        parcel.writeParcelable(this.lastReply, i11);
        parcel.writeInt(this.shareCount);
        parcel.writeString(this.url);
        parcel.writeParcelable(this.userAuth, i11);
        parcel.writeInt(this.openedState);
        parcel.writeInt(this.imgs_size);
        parcel.writeByte(this.cooperate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.noteDraftCid);
        parcel.writeInt(this.hideNotebook);
        parcel.writeParcelable(this.parent, i11);
        parcel.writeLong(this.hashId);
        parcel.writeString(this.jumpType);
        parcel.writeString(this.s_readcount);
        parcel.writeString(this.s_praisecount);
        parcel.writeString(this.s_replycount);
        parcel.writeInt(this.showPraise);
        parcel.writeInt(this.clickPraise);
        parcel.writeInt(this.showRead);
        parcel.writeInt(this.canClickReadCount);
        parcel.writeInt(this.showFloor);
        parcel.writeInt(this.showReplyPart);
    }

    public NoteInfo(Parcel in2) {
        super(in2);
        this.praiseing = false;
        this.s_readcount = "0";
        this.s_praisecount = "0";
        this.s_replycount = "0";
        this.showPraise = 1;
        this.clickPraise = 1;
        this.showRead = 1;
        this.canClickReadCount = 1;
        this.showFloor = 1;
        this.showReplyPart = 1;
        this.isPraise = in2.readInt();
        this.praise_count = in2.readInt();
        this.reply_count = in2.readInt();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createrName = in2.readString();
        this.createrPic = in2.readString();
        this.schoolname = in2.readString();
        this.photo = in2.readString();
        this.notebookName = in2.readString();
        this.updateText = in2.readString();
        this.updateTimeStr = in2.readString();
        this.praise_users = in2.createTypedArrayList(PraiseUser.CREATOR);
        this.praiseing = in2.readByte() != 0;
        this.flowerData = (UserFlower) in2.readParcelable(UserFlowerData.class.getClassLoader());
        this.readCount = in2.readInt();
        this.readPersonCount = in2.readInt();
        this.lastReply = (LastReply) in2.readParcelable(LastReply.class.getClassLoader());
        this.shareCount = in2.readInt();
        this.url = in2.readString();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.openedState = in2.readInt();
        this.imgs_size = in2.readInt();
        this.cooperate = in2.readByte() != 0;
        this.noteDraftCid = in2.readString();
        this.hideNotebook = in2.readInt();
        this.parent = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
        this.hashId = in2.readLong();
        this.jumpType = in2.readString();
        this.s_readcount = in2.readString();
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
