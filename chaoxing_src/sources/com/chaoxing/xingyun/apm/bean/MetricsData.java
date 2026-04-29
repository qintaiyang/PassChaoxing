package com.chaoxing.xingyun.apm.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MetricsData implements Parcelable {
    public static final Parcelable.Creator<MetricsData> CREATOR = new C25185a();
    private String cpu;

    /* renamed from: fs */
    private String f95637fs;

    /* renamed from: m */
    private String f95638m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.bean.MetricsData$a */
    public class C25185a implements Parcelable.Creator<MetricsData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MetricsData createFromParcel(Parcel in2) {
            return new MetricsData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MetricsData[] newArray(int size) {
            return new MetricsData[size];
        }
    }

    public MetricsData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MetricsData(Parcel in2) {
        this.f95638m = in2.readString();
        this.f95637fs = in2.readString();
        this.cpu = in2.readString();
    }

    public String getCpu() {
        return this.cpu;
    }

    public String getFs() {
        return this.f95637fs;
    }

    public String getM() {
        return this.f95638m;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public void setFs(String fs2) {
        this.f95637fs = fs2;
    }

    public void setM(String m11) {
        this.f95638m = m11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f95638m);
        dest.writeString(this.f95637fs);
        dest.writeString(this.cpu);
    }
}
