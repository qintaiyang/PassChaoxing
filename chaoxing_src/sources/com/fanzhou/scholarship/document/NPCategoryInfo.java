package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NPCategoryInfo extends CateInfo implements Parcelable {
    public static final Parcelable.Creator<NPCategoryInfo> CREATOR = new C25890a();
    private String imgLink;
    private String issn;
    private String period;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.NPCategoryInfo$a */
    public class C25890a implements Parcelable.Creator<NPCategoryInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NPCategoryInfo createFromParcel(Parcel source) {
            return new NPCategoryInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NPCategoryInfo[] newArray(int size) {
            return new NPCategoryInfo[size];
        }
    }

    public NPCategoryInfo(Parcel source) {
        super(source);
        this.period = "";
        this.issn = "";
        this.imgLink = "";
        this.period = source.readString();
        this.issn = source.readString();
        this.imgLink = source.readString();
    }

    @Override // com.fanzhou.scholarship.document.CateInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImgLink() {
        return this.imgLink;
    }

    public String getIssn() {
        return this.issn;
    }

    public String getPeriod() {
        return this.period;
    }

    public void setImgLink(String imgLink) {
        this.imgLink = imgLink;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    @Override // com.fanzhou.scholarship.document.CateInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.period);
        dest.writeString(this.issn);
        dest.writeString(this.imgLink);
    }

    public NPCategoryInfo() {
        this.period = "";
        this.issn = "";
        this.imgLink = "";
    }
}
