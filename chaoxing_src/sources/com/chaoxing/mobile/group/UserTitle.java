package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserTitle implements Parcelable {
    public static final Parcelable.Creator<UserTitle> CREATOR = new C13653a();
    private int height;
    private String logo;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.UserTitle$a */
    public class C13653a implements Parcelable.Creator<UserTitle> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserTitle createFromParcel(Parcel in2) {
            return new UserTitle(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserTitle[] newArray(int size) {
            return new UserTitle[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getHeight() {
        return this.height;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.logo);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
    }

    public UserTitle(Parcel in2) {
        this.logo = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
    }

    public void readFromParcel(Parcel source) {
        this.logo = source.readString();
        this.width = source.readInt();
        this.height = source.readInt();
    }
}
