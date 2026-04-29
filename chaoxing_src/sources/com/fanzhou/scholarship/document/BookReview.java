package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BookReview implements Parcelable {
    public static final Parcelable.Creator<BookReview> CREATOR = new C25881a();
    private String detail;
    private String dxid;

    /* renamed from: id */
    private int f99003id;
    private String inserttime;
    private String title;
    private int userId;
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.BookReview$a */
    public class C25881a implements Parcelable.Creator<BookReview> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookReview createFromParcel(Parcel source) {
            return new BookReview(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookReview[] newArray(int size) {
            return new BookReview[size];
        }
    }

    public BookReview(Parcel source) {
        this.dxid = source.readString();
        this.title = source.readString();
        this.detail = source.readString();
        this.inserttime = source.readString();
        this.userId = source.readInt();
        this.f99003id = source.readInt();
        this.username = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDetail() {
        return this.detail;
    }

    public String getDxid() {
        return this.dxid;
    }

    public int getId() {
        return this.f99003id;
    }

    public String getInserttime() {
        return this.inserttime;
    }

    public String getTitle() {
        return this.title;
    }

    public int getUserId() {
        return this.userId;
    }

    public String getUsername() {
        return this.username;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setId(int id2) {
        this.f99003id = id2;
    }

    public void setInserttime(String inserttime) {
        this.inserttime = inserttime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String toString() {
        return "[BookReview: dxid=" + this.dxid + " , title=" + this.title + ", id=" + this.f99003id + ", detail=" + this.detail + ", inserttime=" + this.inserttime + ", username=" + this.username + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.dxid);
        dest.writeString(this.title);
        dest.writeString(this.detail);
        dest.writeString(this.inserttime);
        dest.writeInt(this.userId);
        dest.writeInt(this.f99003id);
        dest.writeString(this.username);
    }

    public BookReview() {
    }
}
