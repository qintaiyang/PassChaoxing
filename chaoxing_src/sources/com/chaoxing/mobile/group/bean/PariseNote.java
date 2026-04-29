package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseNote extends Note implements Parcelable {
    public static final Parcelable.Creator<PariseNote> CREATOR = new C13706a();
    private String creatorId;
    private String creatorName;
    private String creatorPic;
    private String creatorPuid;
    private FriendFlowerData flowerData;
    private List<TopicImage> imgData;
    private int imgs_size;
    private int isPraise;
    private LastReply lastReply;
    private String notebookName;
    private int openedState;
    private String photo;
    private int praise_count;
    private List<PraiseUser> praise_users;
    private boolean praiseing;
    private int readCount;
    private int readPersonCount;
    private int reply_count;
    private String schoolname;
    private int shareCount;
    private String updateText;
    private String updateTimeStr;
    private String url;
    private UserAuth userAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseNote$a */
    public class C13706a implements Parcelable.Creator<PariseNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseNote createFromParcel(Parcel in2) {
            return new PariseNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseNote[] newArray(int size) {
            return new PariseNote[size];
        }
    }

    @Override // com.chaoxing.mobile.note.Note, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPic() {
        return this.creatorPic;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public FriendFlowerData getFlowerData() {
        return this.flowerData;
    }

    public List<TopicImage> getImgData() {
        return this.imgData;
    }

    public int getImgs_size() {
        return this.imgs_size;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public LastReply getLastReply() {
        return this.lastReply;
    }

    public String getNotebookName() {
        return this.notebookName;
    }

    public int getOpenedState() {
        return this.openedState;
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

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getShareCount() {
        return this.shareCount;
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

    public boolean isPraiseing() {
        return this.praiseing;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPic(String creatorPic) {
        this.creatorPic = creatorPic;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setFlowerData(FriendFlowerData flowerData) {
        this.flowerData = flowerData;
    }

    public void setImgData(List<TopicImage> imgData) {
        this.imgData = imgData;
    }

    public void setImgs_size(int imgs_size) {
        this.imgs_size = imgs_size;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setLastReply(LastReply lastReply) {
        this.lastReply = lastReply;
    }

    public void setNotebookName(String notebookName) {
        this.notebookName = notebookName;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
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

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setShareCount(int shareCount) {
        this.shareCount = shareCount;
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

    @Override // com.chaoxing.mobile.note.Note, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.isPraise);
        parcel.writeInt(this.praise_count);
        parcel.writeInt(this.reply_count);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorPuid);
        parcel.writeString(this.creatorName);
        parcel.writeString(this.creatorPic);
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
        parcel.writeTypedList(this.imgData);
    }

    public PariseNote(Parcel in2) {
        this.praiseing = false;
        this.isPraise = in2.readInt();
        this.praise_count = in2.readInt();
        this.reply_count = in2.readInt();
        this.creatorId = in2.readString();
        this.creatorPuid = in2.readString();
        this.creatorName = in2.readString();
        this.creatorPic = in2.readString();
        this.schoolname = in2.readString();
        this.photo = in2.readString();
        this.notebookName = in2.readString();
        this.updateText = in2.readString();
        this.updateTimeStr = in2.readString();
        this.praise_users = in2.createTypedArrayList(PraiseUser.CREATOR);
        this.praiseing = in2.readByte() != 0;
        this.flowerData = (FriendFlowerData) in2.readParcelable(FriendFlowerData.class.getClassLoader());
        this.readCount = in2.readInt();
        this.readPersonCount = in2.readInt();
        this.lastReply = (LastReply) in2.readParcelable(LastReply.class.getClassLoader());
        this.shareCount = in2.readInt();
        this.url = in2.readString();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.openedState = in2.readInt();
        this.imgs_size = in2.readInt();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
    }
}
