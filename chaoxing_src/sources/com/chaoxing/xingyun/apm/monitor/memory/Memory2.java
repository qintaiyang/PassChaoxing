package com.chaoxing.xingyun.apm.monitor.memory;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Memory2 implements Parcelable {
    public static final Parcelable.Creator<Memory2> CREATOR = new C25188a();
    private String freeMemory;
    private String maxMemory;
    private String totalMemory;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.monitor.memory.Memory2$a */
    public class C25188a implements Parcelable.Creator<Memory2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Memory2 createFromParcel(Parcel in2) {
            return new Memory2(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Memory2[] newArray(int size) {
            return new Memory2[size];
        }
    }

    public Memory2() {
        this.maxMemory = "";
        this.totalMemory = "";
        this.freeMemory = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFreeMemory() {
        return this.freeMemory;
    }

    public String getMaxMemory() {
        return this.maxMemory;
    }

    public String getTotalMemory() {
        return this.totalMemory;
    }

    public void setFreeMemory(String freeMemory) {
        this.freeMemory = freeMemory;
    }

    public void setMaxMemory(String maxMemory) {
        this.maxMemory = maxMemory;
    }

    public void setTotalMemory(String totalMemory) {
        this.totalMemory = totalMemory;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.maxMemory);
        dest.writeString(this.totalMemory);
        dest.writeString(this.freeMemory);
    }

    public Memory2(Parcel in2) {
        this.maxMemory = "";
        this.totalMemory = "";
        this.freeMemory = "";
        this.maxMemory = in2.readString();
        this.totalMemory = in2.readString();
        this.freeMemory = in2.readString();
    }
}
