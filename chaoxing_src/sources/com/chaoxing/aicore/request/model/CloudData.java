package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CloudData implements Parcelable {
    public static final Parcelable.Creator<CloudData> CREATOR = new C5921a();
    private String abstracts;
    private String author;
    private String download;
    private String flags;
    private String http;

    /* renamed from: id */
    private int f17368id;
    private String isbn;
    private String logo;
    private String name;
    private String objectId;
    private String publicationTime;
    private String publisher;
    private int sourceType;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.CloudData$a */
    public class C5921a implements Parcelable.Creator<CloudData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudData createFromParcel(Parcel in2) {
            return new CloudData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudData[] newArray(int size) {
            return new CloudData[size];
        }
    }

    public CloudData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudData(Parcel in2) {
        this.download = in2.readString();
        this.flags = in2.readString();
        this.http = in2.readString();
        this.f17368id = in2.readInt();
        this.name = in2.readString();
        this.objectId = in2.readString();
        this.title = in2.readString();
        this.logo = in2.readString();
        this.author = in2.readString();
        this.publisher = in2.readString();
        this.abstracts = in2.readString();
        this.publicationTime = in2.readString();
        this.isbn = in2.readString();
        this.url = in2.readString();
        this.sourceType = in2.readInt();
    }

    public String getAbstracts() {
        return this.abstracts;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getDownload() {
        return this.download;
    }

    public String getFlags() {
        return this.flags;
    }

    public String getHttp() {
        return this.http;
    }

    public int getId() {
        return this.f17368id;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPublicationTime() {
        return this.publicationTime;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setDownload(String download) {
        this.download = download;
    }

    public void setFlags(String flags) {
        this.flags = flags;
    }

    public void setHttp(String http) {
        this.http = http;
    }

    public void setId(int id2) {
        this.f17368id = id2;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPublicationTime(String publicationTime) {
        this.publicationTime = publicationTime;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.download);
        dest.writeString(this.flags);
        dest.writeString(this.http);
        dest.writeInt(this.f17368id);
        dest.writeString(this.name);
        dest.writeString(this.objectId);
        dest.writeString(this.title);
        dest.writeString(this.logo);
        dest.writeString(this.author);
        dest.writeString(this.publisher);
        dest.writeString(this.abstracts);
        dest.writeString(this.publicationTime);
        dest.writeString(this.isbn);
        dest.writeString(this.url);
        dest.writeInt(this.sourceType);
    }
}
