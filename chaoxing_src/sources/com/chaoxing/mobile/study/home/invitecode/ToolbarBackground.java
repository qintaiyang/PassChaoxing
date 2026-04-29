package com.chaoxing.mobile.study.home.invitecode;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ToolbarBackground implements Parcelable {
    public static final Parcelable.Creator<ToolbarBackground> CREATOR = new C22159a();
    private String code;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ToolbarBackground$a */
    public class C22159a implements Parcelable.Creator<ToolbarBackground> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ToolbarBackground createFromParcel(Parcel in2) {
            return new ToolbarBackground(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ToolbarBackground[] newArray(int size) {
            return new ToolbarBackground[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCode() {
        return this.code;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.code);
        dest.writeString(this.url);
    }

    public ToolbarBackground(Parcel in2) {
        this.code = in2.readString();
        this.url = in2.readString();
    }
}
