package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AuthSetting implements Parcelable {
    public static final Parcelable.Creator<AuthSetting> CREATOR = new C10300a();
    private int authorStatus;
    private boolean checked;
    private boolean operable;
    private String options;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.AuthSetting$a */
    public class C10300a implements Parcelable.Creator<AuthSetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthSetting createFromParcel(Parcel in2) {
            return new AuthSetting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthSetting[] newArray(int size) {
            return new AuthSetting[size];
        }
    }

    public AuthSetting() {
        this.checked = false;
        this.operable = false;
        this.authorStatus = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAuthorStatus() {
        return this.authorStatus;
    }

    public String getOptions() {
        return this.options;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public boolean isOperable() {
        return this.operable;
    }

    public AuthSetting setAuthorStatus(int authorStatus) {
        this.authorStatus = authorStatus;
        return this;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public AuthSetting setOperable(boolean operable) {
        this.operable = operable;
        return this;
    }

    public void setOptions(String options) {
        this.options = options;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.options);
        parcel.writeByte(this.checked ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.operable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.authorStatus);
    }

    public AuthSetting(String title, String options, boolean checked, boolean operable) {
        this.authorStatus = 0;
        this.title = title;
        this.options = options;
        this.checked = checked;
        this.operable = operable;
    }

    public AuthSetting(Parcel in2) {
        this.checked = false;
        this.operable = false;
        this.authorStatus = 0;
        this.title = in2.readString();
        this.options = in2.readString();
        this.checked = in2.readByte() != 0;
        this.operable = in2.readByte() != 0;
        this.authorStatus = in2.readInt();
    }
}
