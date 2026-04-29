package com.chaoxing.reader.epub.mark;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "note")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageMark implements Parcelable {
    public static final Parcelable.Creator<PageMark> CREATOR = new C23661a();
    private String bookId;

    @Ignore
    private String chapterTitle;

    @Ignore
    private int containSelf;
    private String content;
    private int contentId;
    private int contentId2;

    @Ignore
    private int count;
    private long createTime;

    @Ignore
    private int deleted;
    private int fileId;
    private int fileId2;

    @Ignore
    private int hasNote;
    private String mark;

    @Ignore
    private boolean marking;
    private long modifyTime;

    @ColumnInfo(name = "noteId")
    private String noteCid;

    @Ignore
    private String noteCids;
    private int offset;
    private int offset2;
    private int operation;

    @ColumnInfo(name = "userId")
    private String puid;
    private int type;

    @NonNull
    @PrimaryKey
    private String uuid;
    private long version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OPERATION {
        DEFAULT,
        MODIFY,
        DELETE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TYPE {
        UNDERLINE,
        CURVE,
        HIGHLIGHT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.mark.PageMark$a */
    public class C23661a implements Parcelable.Creator<PageMark> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PageMark createFromParcel(Parcel in2) {
            return new PageMark(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PageMark[] newArray(int size) {
            return new PageMark[size];
        }
    }

    public PageMark() {
        this.operation = OPERATION.DEFAULT.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getChapterTitle() {
        return this.chapterTitle;
    }

    public String getContent() {
        return TextUtils.isEmpty(this.content) ? "" : this.content;
    }

    public int getContentId() {
        return this.contentId;
    }

    public int getContentId2() {
        return this.contentId2;
    }

    public int getCount() {
        return this.count;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public int getFileId() {
        return this.fileId;
    }

    public int getFileId2() {
        return this.fileId2;
    }

    public int getHasNote() {
        return this.hasNote;
    }

    public String getMark() {
        return this.mark;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNoteCids() {
        return this.noteCids;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getOffset2() {
        return this.offset2;
    }

    public int getOperation() {
        return this.operation;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getType() {
        return this.type;
    }

    public String getUuid() {
        return this.uuid;
    }

    public long getVersion() {
        return this.version;
    }

    public int isContainSelf() {
        return this.containSelf;
    }

    public boolean isMarking() {
        return this.marking;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setChapterTitle(String chapterTitle) {
        this.chapterTitle = chapterTitle;
    }

    public void setContainSelf(int containSelf) {
        this.containSelf = containSelf;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContentId(int contentId) {
        this.contentId = contentId;
    }

    public void setContentId2(int contentId2) {
        this.contentId2 = contentId2;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public void setFileId2(int fileId2) {
        this.fileId2 = fileId2;
    }

    public void setHasNote(int hasNote) {
        this.hasNote = hasNote;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public void setMarking(boolean marking) {
        this.marking = marking;
    }

    public void setModifyTime(long modifyTime) {
        this.modifyTime = modifyTime;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNoteCids(String noteCids) {
        this.noteCids = noteCids;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public void setOffset2(int offset2) {
        this.offset2 = offset2;
    }

    public void setOperation(int operation) {
        this.operation = operation;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVersion(long version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uuid);
        parcel.writeString(this.bookId);
        parcel.writeString(this.content);
        parcel.writeString(this.mark);
        parcel.writeString(this.noteCid);
        parcel.writeString(this.puid);
        parcel.writeInt(this.contentId);
        parcel.writeInt(this.contentId2);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.offset2);
        parcel.writeInt(this.fileId);
        parcel.writeInt(this.fileId2);
        parcel.writeLong(this.version);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.modifyTime);
        parcel.writeInt(this.type);
        parcel.writeInt(this.operation);
        parcel.writeInt(this.marking ? 1 : 0);
        parcel.writeInt(this.deleted);
        parcel.writeInt(this.hasNote);
        parcel.writeInt(this.count);
        parcel.writeInt(this.containSelf);
        parcel.writeString(this.noteCids);
        parcel.writeString(this.chapterTitle);
    }

    public PageMark(Parcel in2) {
        this.operation = OPERATION.DEFAULT.ordinal();
        this.uuid = in2.readString();
        this.bookId = in2.readString();
        this.content = in2.readString();
        this.mark = in2.readString();
        this.noteCid = in2.readString();
        this.puid = in2.readString();
        this.contentId = in2.readInt();
        this.contentId2 = in2.readInt();
        this.offset = in2.readInt();
        this.offset2 = in2.readInt();
        this.fileId = in2.readInt();
        this.fileId2 = in2.readInt();
        this.version = in2.readLong();
        this.createTime = in2.readLong();
        this.modifyTime = in2.readLong();
        this.type = in2.readInt();
        this.operation = in2.readInt();
        this.marking = in2.readInt() == 1;
        this.deleted = in2.readInt();
        this.hasNote = in2.readInt();
        this.count = in2.readInt();
        this.containSelf = in2.readInt();
        this.noteCids = in2.readString();
        this.chapterTitle = in2.readString();
    }
}
