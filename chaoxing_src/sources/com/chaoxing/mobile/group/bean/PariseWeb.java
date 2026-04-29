package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseWeb implements Parcelable {
    public static final Parcelable.Creator<PariseWeb> CREATOR = new C13714a();
    private String content;
    private String creatorName;
    private String creatorPuid;
    private String logo;
    private String stype;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseWeb$a */
    public class C13714a implements Parcelable.Creator<PariseWeb> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseWeb createFromParcel(Parcel in2) {
            return new PariseWeb(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseWeb[] newArray(int size) {
            return new PariseWeb[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getStype() {
        return this.stype;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setStype(String stype) {
        this.stype = stype;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.stype);
        dest.writeString(this.creatorName);
        dest.writeString(this.logo);
        dest.writeString(this.title);
        dest.writeString(this.creatorPuid);
        dest.writeString(this.content);
        dest.writeString(this.url);
    }

    public PariseWeb(Parcel in2) {
        this.stype = in2.readString();
        this.creatorName = in2.readString();
        this.logo = in2.readString();
        this.title = in2.readString();
        this.creatorPuid = in2.readString();
        this.content = in2.readString();
        this.url = in2.readString();
    }
}
