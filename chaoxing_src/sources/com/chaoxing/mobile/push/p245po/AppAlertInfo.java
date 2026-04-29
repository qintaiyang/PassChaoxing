package com.chaoxing.mobile.push.p245po;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AppAlertInfo implements Parcelable {
    public static final Parcelable.Creator<AppAlertInfo> CREATOR = new C20728a();
    private String cancelTitle;
    private String msg;
    private String okTitle;
    private ReceiptConfig receiptConfig;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ReceiptConfig implements Parcelable {
        public static final Parcelable.Creator<ReceiptConfig> CREATOR = new C20727a();
        private String receiptUrl;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.push.po.AppAlertInfo$ReceiptConfig$a */
        public class C20727a implements Parcelable.Creator<ReceiptConfig> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ReceiptConfig createFromParcel(Parcel in2) {
                return new ReceiptConfig(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ReceiptConfig[] newArray(int size) {
                return new ReceiptConfig[size];
            }
        }

        public ReceiptConfig() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ReceiptConfig(Parcel in2) {
            this.receiptUrl = in2.readString();
        }

        public String getReceiptUrl() {
            return this.receiptUrl;
        }

        public void setReceiptUrl(String receiptUrl) {
            this.receiptUrl = receiptUrl;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.receiptUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.po.AppAlertInfo$a */
    public class C20728a implements Parcelable.Creator<AppAlertInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppAlertInfo createFromParcel(Parcel in2) {
            return new AppAlertInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppAlertInfo[] newArray(int size) {
            return new AppAlertInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCancelTitle() {
        return this.cancelTitle;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOkTitle() {
        return this.okTitle;
    }

    public ReceiptConfig getReceiptConfig() {
        return this.receiptConfig;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCancelTitle(String cancelTitle) {
        this.cancelTitle = cancelTitle;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOkTitle(String okTitle) {
        this.okTitle = okTitle;
    }

    public void setReceiptConfig(ReceiptConfig receiptConfig) {
        this.receiptConfig = receiptConfig;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.msg);
        dest.writeString(this.cancelTitle);
        dest.writeString(this.okTitle);
        dest.writeParcelable(this.receiptConfig, flags);
    }

    public AppAlertInfo(Parcel in2) {
        this.title = in2.readString();
        this.msg = in2.readString();
        this.cancelTitle = in2.readString();
        this.okTitle = in2.readString();
        this.receiptConfig = (ReceiptConfig) in2.readParcelable(ReceiptConfig.class.getClassLoader());
    }
}
