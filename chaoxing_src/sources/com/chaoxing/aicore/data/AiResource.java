package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiResource implements Parcelable {
    public static final Parcelable.Creator<AiResource> CREATOR = new C5737a();
    public static final String RESOURCE_CATA_ACTIVE = "100000035";
    public static final String RESOURCE_CATA_AUDIO = "100000012";
    public static final String RESOURCE_CATA_BAOZHI = "100000005";
    public static final String RESOURCE_CATA_BOOKSHELF = "100000004";
    public static final String RESOURCE_CATA_CLOUD_FOLDER = "100000036";
    public static final String RESOURCE_CATA_CLOUND_DISK = "100000019";
    public static final String RESOURCE_CATA_COURSE_CLAZZ = "100000032";
    public static final String RESOURCE_CATA_COURSE_TASK = "100000033";
    public static final String RESOURCE_CATA_COURSE_XY = "100000034";
    public static final String RESOURCE_CATA_EXCELLENT_COURSE = "100000027";
    public static final String RESOURCE_CATA_FOLDER = "100000017";
    public static final String RESOURCE_CATA_GONGKAIKE = "100000007";
    public static final String RESOURCE_CATA_GROUP = "100000013";
    public static final String RESOURCE_CATA_GROUP_FOLDER = "100000024";
    public static final String RESOURCE_CATA_LESSON = "100000002";
    public static final String RESOURCE_CATA_LIVE = "100000022";
    public static final String RESOURCE_CATA_MICRO = "100000026";
    public static final String RESOURCE_CATA_NETYUEDU = "100000008";
    public static final String RESOURCE_CATA_NOTE = "100000021";
    public static final String RESOURCE_CATA_NOTEBOOK = "100000023";
    public static final String RESOURCE_CATA_NOTICE = "100000028";
    public static final String RESOURCE_CATA_QIKAN = "100000006";
    public static final String RESOURCE_CATA_REGION = "100000018";
    public static final String RESOURCE_CATA_RESVIDEO = "100000016";
    public static final String RESOURCE_CATA_SHOUYE = "0";
    public static final String RESOURCE_CATA_TOPIC = "100000020";
    public static final String RESOURCE_CATA_TUSHUGUANG = "100000003";
    public static final String RESOURCE_CATA_VIDEO = "100000011";
    public static final String RESOURCE_CATA_WEBAPP = "100000009";
    public static final String RESOURCE_CATA_WEBVIEW = "100000015";
    public static final String RESOURCE_CATA_ZHUANTI = "100000001";
    public static final String RESOURCE_CATA_ZHUANTI_FOLDER = "100000014";
    public static final String RESOURCE_INVITE_CODE = "100000031";
    private String author;
    private String extJson;
    private String key;
    private String logo;
    private String resourceType;
    private String subtitle;
    private String summary;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiResource$a */
    public class C5737a implements Parcelable.Creator<AiResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiResource createFromParcel(Parcel in2) {
            return new AiResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiResource[] newArray(int size) {
            return new AiResource[size];
        }
    }

    public AiResource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiResource(Parcel in2) {
        this.key = in2.readString();
        this.title = in2.readString();
        this.subtitle = in2.readString();
        this.logo = in2.readString();
        this.resourceType = in2.readString();
        this.extJson = in2.readString();
        this.summary = in2.readString();
        this.author = in2.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getExtJson() {
        return this.extJson;
    }

    public String getKey() {
        return this.key;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setExtJson(String extJson) {
        this.extJson = extJson;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.key);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.logo);
        dest.writeString(this.resourceType);
        dest.writeString(this.extJson);
        dest.writeString(this.summary);
        dest.writeString(this.author);
    }
}
