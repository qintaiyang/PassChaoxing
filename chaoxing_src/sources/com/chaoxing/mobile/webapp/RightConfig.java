package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RightConfig implements Parcelable {
    public static final Parcelable.Creator<RightConfig> CREATOR = new C22865a();
    private String enIcon;
    private String icon;
    private String option;
    private int show;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.RightConfig$a */
    public class C22865a implements Parcelable.Creator<RightConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RightConfig createFromParcel(Parcel source) {
            return new RightConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RightConfig[] newArray(int size) {
            return new RightConfig[size];
        }
    }

    public RightConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RightConfig(Parcel in2) {
        this.icon = in2.readString();
        this.enIcon = in2.readString();
        this.option = in2.readString();
        this.show = in2.readInt();
        this.url = in2.readString();
    }

    public String getEnIcon() {
        return this.enIcon;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getOption() {
        return this.option;
    }

    public int getShow() {
        return this.show;
    }

    public String getUrl() {
        return this.url;
    }

    public void setEnIcon(String enIcon) {
        this.enIcon = enIcon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public void setShow(int show) {
        this.show = show;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.icon);
        dest.writeString(this.enIcon);
        dest.writeString(this.option);
        dest.writeInt(this.show);
        dest.writeString(this.url);
    }
}
