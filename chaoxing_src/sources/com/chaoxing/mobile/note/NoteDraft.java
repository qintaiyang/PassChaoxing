package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDraft implements Parcelable {
    public static final Parcelable.Creator<NoteDraft> CREATOR = new C17285a();
    private ArrayList<Attachment> attachment;
    private int category;
    private String cid;
    private String content;
    private String content_imgs;
    private String coopResource;
    private long createTime;
    private int deleted;
    private String extension;
    private ArrayList<NoteImage> imgs;
    private int isCover;
    private int isNewNote;
    private int isRtf;
    private String noteCid;
    private String notebookCid;
    private String notebookId;
    private String rtf_content;
    private String title;
    private long updateTime;
    private String wordSegmentation;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteDraft$a */
    public class C17285a implements Parcelable.Creator<NoteDraft> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteDraft createFromParcel(Parcel in2) {
            return new NoteDraft(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteDraft[] newArray(int size) {
            return new NoteDraft[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<Attachment> getAttachment() {
        return this.attachment;
    }

    public int getCategory() {
        return this.category;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public String getCoopResource() {
        return this.coopResource;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getExtension() {
        return this.extension;
    }

    public ArrayList<NoteImage> getImgs() {
        return this.imgs;
    }

    public int getIsCover() {
        return this.isCover;
    }

    public int getIsNewNote() {
        return this.isNewNote;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNotebookCid() {
        return this.notebookCid;
    }

    public String getNotebookId() {
        return this.notebookId;
    }

    public String getRtf_content() {
        return this.rtf_content;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getWordSegmentation() {
        return this.wordSegmentation;
    }

    public void setAttachment(ArrayList<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setCoopResource(String coopResource) {
        this.coopResource = coopResource;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public void setImgs(ArrayList<NoteImage> imgs) {
        this.imgs = imgs;
    }

    public void setIsCover(int isCover) {
        this.isCover = isCover;
    }

    public void setIsNewNote(int isNewNote) {
        this.isNewNote = isNewNote;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNotebookCid(String notebookCid) {
        this.notebookCid = notebookCid;
    }

    public void setNotebookId(String notebookId) {
        this.notebookId = notebookId;
    }

    public void setRtf_content(String rtf_content) {
        this.rtf_content = rtf_content;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setWordSegmentation(String wordSegmentation) {
        this.wordSegmentation = wordSegmentation;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeString(this.noteCid);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.content_imgs);
        dest.writeTypedList(this.imgs);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
        dest.writeString(this.notebookId);
        dest.writeString(this.notebookCid);
        dest.writeString(this.rtf_content);
        dest.writeInt(this.isRtf);
        dest.writeString(this.wordSegmentation);
        dest.writeInt(this.deleted);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.extension);
        dest.writeInt(this.category);
        dest.writeInt(this.isNewNote);
        dest.writeString(this.coopResource);
        dest.writeInt(this.isCover);
    }

    public NoteDraft(Parcel in2) {
        this.cid = in2.readString();
        this.noteCid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.content_imgs = in2.readString();
        this.imgs = in2.createTypedArrayList(NoteImage.CREATOR);
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.notebookId = in2.readString();
        this.notebookCid = in2.readString();
        this.rtf_content = in2.readString();
        this.isRtf = in2.readInt();
        this.wordSegmentation = in2.readString();
        this.deleted = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.extension = in2.readString();
        this.category = in2.readInt();
        this.isNewNote = in2.readInt();
        this.coopResource = in2.readString();
        this.isCover = in2.readInt();
    }
}
