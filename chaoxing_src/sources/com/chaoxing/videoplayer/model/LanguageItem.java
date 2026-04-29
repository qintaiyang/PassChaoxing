package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p1168zt.C41987c;
import p1168zt.InterfaceC41989e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LanguageItem implements Parcelable, InterfaceC41989e {
    public static final Parcelable.Creator<LanguageItem> CREATOR = new C24984a();
    private transient Object extObj;
    private transient C41987c itemType = new C41987c();
    private String lang;
    private String langName;
    private transient String languageUrl;
    private String srtObjectId;
    private String status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.LanguageItem$a */
    public class C24984a implements Parcelable.Creator<LanguageItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LanguageItem createFromParcel(Parcel in2) {
            return new LanguageItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LanguageItem[] newArray(int size) {
            return new LanguageItem[size];
        }
    }

    public LanguageItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object getExtObj() {
        return this.extObj;
    }

    @Override // p1168zt.InterfaceC41989e
    @NonNull
    public C41987c getItemType_() {
        return this.itemType;
    }

    public String getLang() {
        return this.lang;
    }

    public String getLangName() {
        return this.langName;
    }

    public String getLanguageUrl() {
        return this.languageUrl;
    }

    public String getSrtObjectId() {
        return this.srtObjectId;
    }

    public String getStatus() {
        return this.status;
    }

    public void setExtObj(Object extObj) {
        this.extObj = extObj;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public void setLangName(String langName) {
        this.langName = langName;
    }

    public void setLanguageUrl(String languageUrl) {
        this.languageUrl = languageUrl;
    }

    public void setSrtObjectId(String srtObjectId) {
        this.srtObjectId = srtObjectId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.lang);
        dest.writeString(this.langName);
        dest.writeString(this.srtObjectId);
        dest.writeString(this.status);
    }

    public LanguageItem(Parcel in2) {
        this.lang = in2.readString();
        this.langName = in2.readString();
        this.srtObjectId = in2.readString();
        this.status = in2.readString();
    }
}
