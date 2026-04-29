package com.chaoxing.aicore.web;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWebParams implements Parcelable {
    public static final Parcelable.Creator<AiWebParams> CREATOR = new C5943a();
    private String content;
    private boolean showToolbar;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.web.AiWebParams$a */
    public class C5943a implements Parcelable.Creator<AiWebParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiWebParams createFromParcel(Parcel in2) {
            return new AiWebParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiWebParams[] newArray(int size) {
            return new AiWebParams[size];
        }
    }

    public AiWebParams() {
        this.showToolbar = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isShowToolbar() {
        return this.showToolbar;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setShowToolbar(boolean showToolbar) {
        this.showToolbar = showToolbar;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.url);
        parcel.writeByte(this.showToolbar ? (byte) 1 : (byte) 0);
    }

    public AiWebParams(Parcel in2) {
        this.showToolbar = true;
        this.title = in2.readString();
        this.content = in2.readString();
        this.url = in2.readString();
        this.showToolbar = in2.readByte() != 0;
    }
}
