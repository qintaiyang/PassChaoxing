package com.chaoxing.mobile.bookmark;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LocalBookmarkJson implements Parcelable {
    public static final Parcelable.Creator<LocalBookmarkJson> CREATOR = new C8526a();
    public String author;
    public String cover;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.LocalBookmarkJson$a */
    public class C8526a implements Parcelable.Creator<LocalBookmarkJson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalBookmarkJson createFromParcel(Parcel in2) {
            return new LocalBookmarkJson(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalBookmarkJson[] newArray(int size) {
            return new LocalBookmarkJson[size];
        }
    }

    public LocalBookmarkJson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocalBookmarkJson(Parcel in2) {
        this.author = in2.readString();
        this.cover = in2.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCover() {
        return this.cover;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.cover);
    }
}
