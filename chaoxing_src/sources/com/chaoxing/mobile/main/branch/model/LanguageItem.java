package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LanguageItem implements Parcelable {
    public static final Parcelable.Creator<LanguageItem> CREATOR = new C16951a();
    private String area;
    private String language;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.LanguageItem$a */
    public class C16951a implements Parcelable.Creator<LanguageItem> {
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

    public LanguageItem(Parcel in2) {
        this.name = in2.readString();
        this.language = in2.readString();
        this.area = in2.readString();
    }

    public String getArea() {
        return this.area;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getName() {
        return this.name;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.language);
        dest.writeString(this.area);
    }
}
