package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentEntity implements Parcelable {
    public static final Parcelable.Creator<ContentEntity> CREATOR = new C21790a();
    private String contentImgUrl;
    private List<RowEntity> contentSubList;
    private String contentTitle;
    private String contentType;
    private String contentUrl;
    private String linkHint;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.ContentEntity$a */
    public class C21790a implements Parcelable.Creator<ContentEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContentEntity createFromParcel(Parcel source) {
            return new ContentEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContentEntity[] newArray(int size) {
            return new ContentEntity[size];
        }
    }

    public ContentEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ContentEntity(Parcel in2) {
        this.contentType = in2.readString();
        this.contentUrl = in2.readString();
        this.contentImgUrl = in2.readString();
        this.contentTitle = in2.readString();
        this.linkHint = in2.readString();
        in2.readList(this.contentSubList, Thread.currentThread().getContextClassLoader());
    }

    public String getContentImgUrl() {
        return this.contentImgUrl;
    }

    public List<RowEntity> getContentSubList() {
        return this.contentSubList;
    }

    public String getContentTitle() {
        return this.contentTitle;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getLinkHint() {
        return this.linkHint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.contentType);
        dest.writeString(this.contentUrl);
        dest.writeString(this.contentImgUrl);
        dest.writeString(this.contentTitle);
        dest.writeString(this.linkHint);
        dest.writeList(this.contentSubList);
    }
}
