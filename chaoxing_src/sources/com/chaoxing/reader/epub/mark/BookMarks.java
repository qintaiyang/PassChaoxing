package com.chaoxing.reader.epub.mark;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "bookMark")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMarks implements Parcelable {
    public static final Parcelable.Creator<BookMarks> CREATOR = new C23659a();
    private String bookId;
    private String content;
    private int contentId;
    private long createTime;
    private int fileId;
    private int offset;
    private int operation;
    private String userId;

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
    /* renamed from: com.chaoxing.reader.epub.mark.BookMarks$a */
    public class C23659a implements Parcelable.Creator<BookMarks> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookMarks createFromParcel(Parcel in2) {
            return new BookMarks(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookMarks[] newArray(int size) {
            return new BookMarks[size];
        }
    }

    public BookMarks() {
        this.operation = OPERATION.DEFAULT.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getContent() {
        return this.content;
    }

    public int getContentId() {
        return this.contentId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getFileId() {
        return this.fileId;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getOperation() {
        return this.operation;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUuid() {
        return this.uuid;
    }

    public long getVersion() {
        return this.version;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContentId(int contentId) {
        this.contentId = contentId;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public void setOperation(int operation) {
        this.operation = operation;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVersion(long version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeString(this.bookId);
        dest.writeString(this.userId);
        dest.writeString(this.content);
        dest.writeInt(this.fileId);
        dest.writeInt(this.contentId);
        dest.writeInt(this.offset);
        dest.writeLong(this.createTime);
        dest.writeLong(this.version);
        dest.writeInt(this.operation);
    }

    @Ignore
    public BookMarks(Parcel in2) {
        this.operation = OPERATION.DEFAULT.ordinal();
        this.uuid = in2.readString();
        this.bookId = in2.readString();
        this.userId = in2.readString();
        this.content = in2.readString();
        this.fileId = in2.readInt();
        this.contentId = in2.readInt();
        this.offset = in2.readInt();
        this.createTime = in2.readLong();
        this.version = in2.readLong();
        this.operation = in2.readInt();
    }
}
