package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FlexiblePunchSetEntity implements Parcelable {
    public static final Parcelable.Creator<FlexiblePunchSetEntity> CREATOR = new C19950a();
    private int effectiveType;
    private String offWorkHourMin;
    private boolean open;
    private String workHourMin;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.FlexiblePunchSetEntity$a */
    public class C19950a implements Parcelable.Creator<FlexiblePunchSetEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FlexiblePunchSetEntity createFromParcel(Parcel in2) {
            return new FlexiblePunchSetEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FlexiblePunchSetEntity[] newArray(int size) {
            return new FlexiblePunchSetEntity[size];
        }
    }

    private FlexiblePunchSetEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FlexiblePunchSetEntity(Parcel in2) {
        this.open = in2.readByte() != 0;
        this.workHourMin = in2.readString();
        this.offWorkHourMin = in2.readString();
        this.effectiveType = in2.readInt();
    }

    public int getEffectiveType() {
        return this.effectiveType;
    }

    public String getOffWorkHourMin() {
        return this.offWorkHourMin;
    }

    public String getWorkHourMin() {
        return this.workHourMin;
    }

    public boolean isOpen() {
        return this.open;
    }

    public void setEffectiveType(int effectiveType) {
        this.effectiveType = effectiveType;
    }

    public void setOffWorkHourMin(String offWorkHourMin) {
        this.offWorkHourMin = offWorkHourMin;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void setWorkHourMin(String workHourMin) {
        this.workHourMin = workHourMin;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.open ? (byte) 1 : (byte) 0);
        parcel.writeString(this.workHourMin);
        parcel.writeString(this.offWorkHourMin);
        parcel.writeInt(this.effectiveType);
    }
}
