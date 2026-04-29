package com.chaoxing.bookshelf.dao;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookSync implements Parcelable {
    public static final Parcelable.Creator<BookSync> CREATOR = new C6610a();
    private String content;
    private String key;
    private int operate;
    private int source;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.dao.BookSync$a */
    public class C6610a implements Parcelable.Creator<BookSync> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookSync createFromParcel(Parcel in2) {
            return new BookSync(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookSync[] newArray(int size) {
            return new BookSync[size];
        }
    }

    public BookSync() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BookSync(Parcel in2) {
        this.uid = in2.readString();
        this.source = in2.readInt();
        this.operate = in2.readInt();
        this.key = in2.readString();
        this.content = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getKey() {
        return this.key;
    }

    public int getOperate() {
        return this.operate;
    }

    public int getSource() {
        return this.source;
    }

    public String getUid() {
        return this.uid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setOperate(int operate) {
        this.operate = operate;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeInt(this.source);
        parcel.writeInt(this.operate);
        parcel.writeString(this.key);
        parcel.writeString(this.content);
    }
}
