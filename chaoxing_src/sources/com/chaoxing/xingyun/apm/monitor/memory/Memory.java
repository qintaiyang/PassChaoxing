package com.chaoxing.xingyun.apm.monitor.memory;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Memory implements Parcelable {
    public static final Parcelable.Creator<Memory> CREATOR = new C25187a();
    private String dalvikPss;
    private String nativePss;
    private String otherPss;
    private String totalPss;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.monitor.memory.Memory$a */
    public class C25187a implements Parcelable.Creator<Memory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Memory createFromParcel(Parcel in2) {
            return new Memory(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Memory[] newArray(int size) {
            return new Memory[size];
        }
    }

    public Memory() {
        this.totalPss = "";
        this.nativePss = "";
        this.dalvikPss = "";
        this.otherPss = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDalvikPss() {
        return this.dalvikPss;
    }

    public String getNativePss() {
        return this.nativePss;
    }

    public String getOtherPss() {
        return this.otherPss;
    }

    public String getTotalPss() {
        return this.totalPss;
    }

    public void setDalvikPss(String dalvikPss) {
        this.dalvikPss = dalvikPss;
    }

    public void setNativePss(String nativePss) {
        this.nativePss = nativePss;
    }

    public void setOtherPss(String otherPss) {
        this.otherPss = otherPss;
    }

    public void setTotalPss(String totalPss) {
        this.totalPss = totalPss;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.totalPss);
        dest.writeString(this.nativePss);
        dest.writeString(this.dalvikPss);
        dest.writeString(this.otherPss);
    }

    public Memory(Parcel in2) {
        this.totalPss = "";
        this.nativePss = "";
        this.dalvikPss = "";
        this.otherPss = "";
        this.totalPss = in2.readString();
        this.nativePss = in2.readString();
        this.dalvikPss = in2.readString();
        this.otherPss = in2.readString();
    }
}
