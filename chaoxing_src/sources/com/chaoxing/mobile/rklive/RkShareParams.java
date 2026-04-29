package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkShareParams implements Parcelable {
    public static final Parcelable.Creator<RkShareParams> CREATOR = new C21690a();
    private String content;
    private String cover;
    private String title;
    private String webUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkShareParams$a */
    public class C21690a implements Parcelable.Creator<RkShareParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RkShareParams createFromParcel(Parcel in2) {
            return new RkShareParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RkShareParams[] newArray(int size) {
            return new RkShareParams[size];
        }
    }

    public RkShareParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RkShareParams(Parcel in2) {
        this.title = in2.readString();
        this.content = in2.readString();
        this.webUrl = in2.readString();
        this.cover = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getCover() {
        return this.cover;
    }

    public String getTitle() {
        return this.title;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.webUrl);
        dest.writeString(this.cover);
    }
}
