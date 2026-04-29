package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeFiltersInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeFiltersInfo> CREATOR = new C19033a();
    private String extendParams;
    private String keyword;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeFiltersInfo$a */
    public class C19033a implements Parcelable.Creator<NoticeFiltersInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeFiltersInfo createFromParcel(Parcel source) {
            return new NoticeFiltersInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeFiltersInfo[] newArray(int size) {
            return new NoticeFiltersInfo[size];
        }
    }

    public NoticeFiltersInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeFiltersInfo(Parcel in2) {
        this.extendParams = in2.readString();
        this.name = in2.readString();
        this.keyword = in2.readString();
    }

    public String getExtendParams() {
        return this.extendParams;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getName() {
        return this.name;
    }

    public void setExtendParams(String extendParams) {
        this.extendParams = extendParams;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.extendParams);
        dest.writeString(this.name);
        dest.writeString(this.keyword);
    }

    public void readFromParcel(Parcel source) {
        this.extendParams = source.readString();
        this.name = source.readString();
        this.keyword = source.readString();
    }
}
