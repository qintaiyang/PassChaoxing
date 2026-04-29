package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TagInfo implements Parcelable {
    public static final Parcelable.Creator<TagInfo> CREATOR = new C22253a();
    private String cataid;
    private String key;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.TagInfo$a */
    public class C22253a implements Parcelable.Creator<TagInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TagInfo createFromParcel(Parcel in2) {
            return new TagInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TagInfo[] newArray(int size) {
            return new TagInfo[size];
        }
    }

    public TagInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TagInfo(Parcel in2) {
        this.cataid = in2.readString();
        this.key = in2.readString();
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getKey() {
        return this.key;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setKey(String key) {
        this.key = key;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cataid);
        dest.writeString(this.key);
    }
}
