package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PPTClassResponseResult extends BaseResponseResult {
    public static final Parcelable.Creator<PPTClassResponseResult> CREATOR = new C10335a();
    private Data data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C10334a();
        private int activeId;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.bean.PPTClassResponseResult$Data$a */
        public class C10334a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Data createFromParcel(Parcel source) {
                return new Data(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Data[] newArray(int size) {
                return new Data[size];
            }
        }

        public Data() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Data(Parcel in2) {
            this.activeId = in2.readInt();
            this.url = in2.readString();
        }

        public int getActiveId() {
            return this.activeId;
        }

        public String getUrl() {
            return this.url;
        }

        public void setActiveId(int activeId) {
            this.activeId = activeId;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.activeId);
            dest.writeString(this.url);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.PPTClassResponseResult$a */
    public class C10335a implements Parcelable.Creator<PPTClassResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTClassResponseResult createFromParcel(Parcel source) {
            return new PPTClassResponseResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTClassResponseResult[] newArray(int size) {
            return new PPTClassResponseResult[size];
        }
    }

    public PPTClassResponseResult() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.BaseResponseResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTClassResponseResult(Parcel in2) {
        super(in2);
        this.data = (Data) in2.readParcelable(Data.class.getClassLoader());
    }

    public Data getData() {
        return this.data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.BaseResponseResult, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.data, flags);
    }
}
