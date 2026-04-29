package com.chaoxing.reader.p262db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import com.chaoxing.bookshelf.RenameBookActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"userId", RenameBookActivity.f20441j}, tableName = "ReadingRecord")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadingRecord implements Parcelable {
    public static final Parcelable.Creator<ReadingRecord> CREATOR = new C23528a();

    @NonNull
    private String bookId;
    private String mark;
    private int pageCount;
    private int pageNumber;

    @NonNull
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.ReadingRecord$a */
    public class C23528a implements Parcelable.Creator<ReadingRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReadingRecord createFromParcel(Parcel in2) {
            return new ReadingRecord(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReadingRecord[] newArray(int size) {
            return new ReadingRecord[size];
        }
    }

    public ReadingRecord(@NonNull String userId, @NonNull String bookId, int pageNumber, int pageCount, String mark) {
        this.userId = userId;
        this.bookId = bookId;
        this.pageNumber = pageNumber;
        this.pageCount = pageCount;
        this.mark = mark;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String getBookId() {
        return this.bookId;
    }

    public String getMark() {
        return this.mark;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageNumber() {
        return this.pageNumber;
    }

    @NonNull
    public String getUserId() {
        return this.userId;
    }

    public void setBookId(@NonNull String bookId) {
        this.bookId = bookId;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public void setUserId(@NonNull String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeString(this.bookId);
        dest.writeInt(this.pageNumber);
        dest.writeInt(this.pageCount);
        dest.writeString(this.mark);
    }

    @Ignore
    public ReadingRecord(Parcel in2) {
        this.userId = in2.readString();
        this.bookId = in2.readString();
        this.pageNumber = in2.readInt();
        this.pageCount = in2.readInt();
        this.mark = in2.readString();
    }
}
