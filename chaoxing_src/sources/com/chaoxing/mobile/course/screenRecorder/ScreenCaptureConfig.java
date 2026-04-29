package com.chaoxing.mobile.course.screenRecorder;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenCaptureConfig implements Parcelable {
    public static final Parcelable.Creator<ScreenCaptureConfig> CREATOR = new C11606a();
    private int addSafeFlag;
    private int enable;
    private String funconfig;

    /* renamed from: internal, reason: collision with root package name */
    private long f152669internal;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureConfig$a */
    public class C11606a implements Parcelable.Creator<ScreenCaptureConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScreenCaptureConfig createFromParcel(Parcel source) {
            return new ScreenCaptureConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScreenCaptureConfig[] newArray(int size) {
            return new ScreenCaptureConfig[size];
        }
    }

    public ScreenCaptureConfig() {
        this.addSafeFlag = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAddSafeFlag() {
        return this.addSafeFlag;
    }

    public int getEnable() {
        return this.enable;
    }

    public String getFunconfig() {
        return this.funconfig;
    }

    public long getInternal() {
        return this.f152669internal;
    }

    public void setAddSafeFlag(int addSafeFlag) {
        this.addSafeFlag = addSafeFlag;
    }

    public void setEnable(int enable) {
        this.enable = enable;
    }

    public void setFunconfig(String funconfig) {
        this.funconfig = funconfig;
    }

    public void setInternal(long internal2) {
        this.f152669internal = internal2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.enable);
        dest.writeLong(this.f152669internal);
        dest.writeInt(this.addSafeFlag);
        dest.writeString(this.funconfig);
    }

    public ScreenCaptureConfig(Parcel in2) {
        this.addSafeFlag = -1;
        this.enable = in2.readInt();
        this.f152669internal = in2.readLong();
        this.addSafeFlag = in2.readInt();
        this.funconfig = in2.readString();
    }
}
