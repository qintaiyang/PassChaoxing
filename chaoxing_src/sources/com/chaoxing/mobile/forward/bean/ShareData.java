package com.chaoxing.mobile.forward.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ShareData implements Parcelable {
    public static final Parcelable.Creator<ShareData> CREATOR = new C13438a();
    public static int TYPE_GROUP = 6;
    public static int TYPE_NOTE = 3;
    public static int TYPE_NOTICE = 4;
    public static int TYPE_SUBJECT = 7;
    public static int TYPE_TOPIC = 2;
    public String dataId;
    public String dataId2;
    public String noteUrl;
    public String shareUrl;
    public String sourcePuid;
    public String sourceUid;
    public int type;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.bean.ShareData$a */
    public class C13438a implements Parcelable.Creator<ShareData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareData createFromParcel(Parcel in2) {
            return new ShareData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareData[] newArray(int size) {
            return new ShareData[size];
        }
    }

    public ShareData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareData(Parcel in2) {
        this.type = in2.readInt();
        this.dataId = in2.readString();
        this.dataId2 = in2.readString();
        this.url = in2.readString();
        this.shareUrl = in2.readString();
        this.sourcePuid = in2.readString();
        this.sourceUid = in2.readString();
        this.noteUrl = in2.readString();
    }

    public String getDataId() {
        return this.dataId;
    }

    public String getDataId2() {
        return this.dataId2;
    }

    public String getNoteUrl() {
        return this.noteUrl;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getSourcePuid() {
        return this.sourcePuid;
    }

    public String getSourceUid() {
        return this.sourceUid;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDataId(String dataId) {
        this.dataId = dataId;
    }

    public void setDataId2(String dataId2) {
        this.dataId2 = dataId2;
    }

    public void setNoteUrl(String noteUrl) {
        this.noteUrl = noteUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setSourcePuid(String sourcePuid) {
        this.sourcePuid = sourcePuid;
    }

    public void setSourceUid(String sourceUid) {
        this.sourceUid = sourceUid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeString(this.dataId);
        dest.writeString(this.dataId2);
        dest.writeString(this.url);
        dest.writeString(this.shareUrl);
        dest.writeString(this.sourcePuid);
        dest.writeString(this.sourceUid);
        dest.writeString(this.noteUrl);
    }
}
