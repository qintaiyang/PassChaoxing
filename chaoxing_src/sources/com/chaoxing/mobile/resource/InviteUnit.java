package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class InviteUnit implements Parcelable {
    public static final Parcelable.Creator<InviteUnit> CREATOR = new C20829a();
    private int canDel;
    private String displayname;
    private String dwcode;
    private int isActive;
    private int isshowcode;
    private boolean placeholder;
    private String weburl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.InviteUnit$a */
    public class C20829a implements Parcelable.Creator<InviteUnit> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteUnit createFromParcel(Parcel source) {
            return new InviteUnit(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteUnit[] newArray(int size) {
            return new InviteUnit[size];
        }
    }

    public InviteUnit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InviteUnit(Parcel in2) {
        this.displayname = in2.readString();
        this.dwcode = in2.readString();
        this.weburl = in2.readString();
        this.isActive = in2.readInt();
        this.canDel = in2.readInt();
        this.placeholder = in2.readInt() != 0;
        this.isshowcode = in2.readInt();
    }

    public int getCanDel() {
        return this.canDel;
    }

    public String getDisplayname() {
        return this.displayname;
    }

    public String getDwcode() {
        return this.dwcode;
    }

    public int getIsActive() {
        return this.isActive;
    }

    public int getIsshowcode() {
        return this.isshowcode;
    }

    public String getWeburl() {
        return this.weburl;
    }

    public boolean isPlaceholder() {
        return this.placeholder;
    }

    public void setCanDel(int canDel) {
        this.canDel = canDel;
    }

    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }

    public void setDwcode(String dwcode) {
        this.dwcode = dwcode;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }

    public void setIsshowcode(int isshowcode) {
        this.isshowcode = isshowcode;
    }

    public void setPlaceholder(boolean placeholder) {
        this.placeholder = placeholder;
    }

    public void setWeburl(String weburl) {
        this.weburl = weburl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.displayname);
        parcel.writeString(this.dwcode);
        parcel.writeString(this.weburl);
        parcel.writeInt(this.isActive);
        parcel.writeInt(this.canDel);
        parcel.writeInt(this.placeholder ? 1 : 0);
        parcel.writeInt(this.isshowcode);
    }
}
