package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WeiXinSetting implements Parcelable {
    public static final Parcelable.Creator<WeiXinSetting> CREATOR = new C12303a();
    private ConfigBean config;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ConfigBean implements Parcelable {
        public static final Parcelable.Creator<ConfigBean> CREATOR = new C12302a();
        private int pushToWeixin;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.model.WeiXinSetting$ConfigBean$a */
        public class C12302a implements Parcelable.Creator<ConfigBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ConfigBean createFromParcel(Parcel source) {
                return new ConfigBean(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ConfigBean[] newArray(int size) {
                return new ConfigBean[size];
            }
        }

        public ConfigBean() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ConfigBean(Parcel in2) {
            this.pushToWeixin = in2.readInt();
        }

        public int getPushToWeixin() {
            return this.pushToWeixin;
        }

        public void setPushToWeixin(int pushToWeixin) {
            this.pushToWeixin = pushToWeixin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.pushToWeixin);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.WeiXinSetting$a */
    public class C12303a implements Parcelable.Creator<WeiXinSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeiXinSetting createFromParcel(Parcel source) {
            return new WeiXinSetting(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WeiXinSetting[] newArray(int size) {
            return new WeiXinSetting[size];
        }
    }

    public WeiXinSetting() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeiXinSetting(Parcel in2) {
        this.config = (ConfigBean) in2.readParcelable(ConfigBean.class.getClassLoader());
    }

    public ConfigBean getConfig() {
        return this.config;
    }

    public void setConfig(ConfigBean config) {
        this.config = config;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.config, flags);
    }
}
