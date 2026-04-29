package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardOption implements Parcelable {
    public static final Parcelable.Creator<ForwardOption> CREATOR = new C13411a();
    private boolean available;
    private String disabledIcon;
    private String icon;
    private String option;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardOption$a */
    public class C13411a implements Parcelable.Creator<ForwardOption> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardOption createFromParcel(Parcel in2) {
            return new ForwardOption(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardOption[] newArray(int size) {
            return new ForwardOption[size];
        }
    }

    public ForwardOption() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardOption(String icon, String disabledIcon, String option) {
        this.icon = icon;
        this.disabledIcon = disabledIcon;
        this.option = option;
    }

    public String getDisabledIcon() {
        return this.disabledIcon;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getOption() {
        return this.option;
    }

    public boolean isAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setDisabledIcon(String disabledIcon) {
        this.disabledIcon = disabledIcon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setOption(String option) {
        this.option = option;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.icon);
        parcel.writeString(this.disabledIcon);
        parcel.writeString(this.option);
        parcel.writeByte(this.available ? (byte) 1 : (byte) 0);
    }

    public ForwardOption(Parcel in2) {
        this.icon = in2.readString();
        this.disabledIcon = in2.readString();
        this.option = in2.readString();
        this.available = in2.readByte() != 0;
    }
}
