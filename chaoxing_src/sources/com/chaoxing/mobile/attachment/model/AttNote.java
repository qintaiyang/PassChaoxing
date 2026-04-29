package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttNote implements Parcelable {
    public static final Parcelable.Creator<AttNote> CREATOR = new C8317a();
    private String cid;
    private String contentTxt;
    private long createTime;
    private String createrPuid;
    private String creatorAvatar;
    private String creatorId;
    private String creatorName;
    private String creatorOrganization;
    private String extension;
    private List<String> images;
    private int isRtf;
    private String noteBookCid;
    private String noteBookName;
    private String noteBookOpenState;
    private String noteTitle;
    private transient String noteUrl;
    private String shareUrl;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttNote$a */
    public class C8317a implements Parcelable.Creator<AttNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttNote createFromParcel(Parcel parcel) {
            return new AttNote(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttNote[] newArray(int i11) {
            return new AttNote[i11];
        }
    }

    public AttNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttNote(Parcel parcel) {
        this.creatorId = parcel.readString();
        this.createrPuid = parcel.readString();
        this.creatorName = parcel.readString();
        this.creatorAvatar = parcel.readString();
        this.creatorOrganization = parcel.readString();
        this.noteBookCid = parcel.readString();
        this.noteBookName = parcel.readString();
        this.noteBookOpenState = parcel.readString();
        this.createTime = parcel.readLong();
        this.cid = parcel.readString();
        this.title = parcel.readString();
        this.contentTxt = parcel.readString();
        this.images = parcel.createStringArrayList();
        this.shareUrl = parcel.readString();
        this.isRtf = parcel.readInt();
        this.extension = parcel.readString();
        this.noteTitle = parcel.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public String getContentTxt() {
        return this.contentTxt;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public String getCreatorAvatar() {
        return this.creatorAvatar;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorOrganization() {
        return this.creatorOrganization;
    }

    public String getExtension() {
        return this.extension;
    }

    public List<String> getImages() {
        return this.images;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public String getNoteBookCid() {
        return this.noteBookCid;
    }

    public String getNoteBookName() {
        return this.noteBookName;
    }

    public String getNoteBookOpenState() {
        return this.noteBookOpenState;
    }

    public String getNoteTitle() {
        return this.noteTitle;
    }

    public String getNoteUrl() {
        return this.noteUrl;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isCooperateNote() {
        if (TextUtils.isEmpty(this.extension)) {
            return false;
        }
        try {
            return new JSONObject(this.extension).optInt("cooperateVersion") > 0;
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setContentTxt(String str) {
        this.contentTxt = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setCreaterPuid(String str) {
        this.createrPuid = str;
    }

    public void setCreatorAvatar(String str) {
        this.creatorAvatar = str;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public void setCreatorOrganization(String str) {
        this.creatorOrganization = str;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }

    public void setIsRtf(int i11) {
        this.isRtf = i11;
    }

    public void setNoteBookCid(String str) {
        this.noteBookCid = str;
    }

    public void setNoteBookName(String str) {
        this.noteBookName = str;
    }

    public void setNoteBookOpenState(String str) {
        this.noteBookOpenState = str;
    }

    public void setNoteTitle(String str) {
        this.noteTitle = str;
    }

    public void setNoteUrl(String str) {
        this.noteUrl = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.creatorId);
        parcel.writeString(this.createrPuid);
        parcel.writeString(this.creatorName);
        parcel.writeString(this.creatorAvatar);
        parcel.writeString(this.creatorOrganization);
        parcel.writeString(this.noteBookCid);
        parcel.writeString(this.noteBookName);
        parcel.writeString(this.noteBookOpenState);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.cid);
        parcel.writeString(this.title);
        parcel.writeString(this.contentTxt);
        parcel.writeStringList(this.images);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.isRtf);
        parcel.writeString(this.extension);
        parcel.writeString(this.noteTitle);
    }
}
