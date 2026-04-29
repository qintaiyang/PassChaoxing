package com.chaoxing.android.cxfile.mediastore;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Video extends Media {
    public static final Parcelable.Creator<Video> CREATOR = new C6295a();
    private String category;
    private int colorRange;
    private int colorStandard;
    private int colorTransfer;
    private String description;
    private String language;
    private String tags;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.Video$a */
    public class C6295a implements Parcelable.Creator<Video> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Video createFromParcel(Parcel parcel) {
            return new Video(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Video[] newArray(int i11) {
            return new Video[i11];
        }
    }

    public Video() {
    }

    public Video(Parcel parcel) {
        super(parcel);
        this.description = parcel.readString();
        this.tags = parcel.readString();
        this.category = parcel.readString();
        this.language = parcel.readString();
        this.colorStandard = parcel.readInt();
        this.colorTransfer = parcel.readInt();
        this.colorRange = parcel.readInt();
    }

    public String getCategory() {
        return this.category;
    }

    public int getColorRange() {
        return this.colorRange;
    }

    public int getColorStandard() {
        return this.colorStandard;
    }

    public int getColorTransfer() {
        return this.colorTransfer;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getTags() {
        return this.tags;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setColorRange(int i11) {
        this.colorRange = i11;
    }

    public void setColorStandard(int i11) {
        this.colorStandard = i11;
    }

    public void setColorTransfer(int i11) {
        this.colorTransfer = i11;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setTags(String str) {
        this.tags = str;
    }

    @Override // com.chaoxing.android.cxfile.mediastore.Media, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.description);
        parcel.writeString(this.tags);
        parcel.writeString(this.category);
        parcel.writeString(this.language);
        parcel.writeInt(this.colorStandard);
        parcel.writeInt(this.colorTransfer);
        parcel.writeInt(this.colorRange);
    }
}
