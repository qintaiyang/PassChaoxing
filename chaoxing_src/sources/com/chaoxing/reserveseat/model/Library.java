package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;
import p722kq.InterfaceC37253a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Library implements Parcelable, InterfaceC37253a {
    public static final Parcelable.Creator<Library> CREATOR = new C23986a();
    private String cname;
    private int fid;
    private int lid;
    private String lname;
    private String pinyin;
    private String position;
    private String simplepinyin;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.Library$a */
    public class C23986a implements Parcelable.Creator<Library> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Library createFromParcel(Parcel parcel) {
            return new Library(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Library[] newArray(int i11) {
            return new Library[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCname() {
        return this.cname;
    }

    public int getFid() {
        return this.fid;
    }

    public int getLid() {
        return this.lid;
    }

    public String getLname() {
        return this.lname;
    }

    @Override // p722kq.InterfaceC37253a
    public String getPickerViewText() {
        return this.lname;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    public String getPosition() {
        return this.position;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public void setCname(String str) {
        this.cname = str;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setLid(int i11) {
        this.lid = i11;
    }

    public void setLname(String str) {
        this.lname = str;
    }

    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setSimplepinyin(String str) {
        this.simplepinyin = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fid);
        parcel.writeString(this.lname);
        parcel.writeString(this.pinyin);
        parcel.writeString(this.simplepinyin);
        parcel.writeInt(this.lid);
        parcel.writeString(this.position);
        parcel.writeString(this.cname);
    }

    public Library(Parcel parcel) {
        this.fid = parcel.readInt();
        this.lname = parcel.readString();
        this.pinyin = parcel.readString();
        this.simplepinyin = parcel.readString();
        this.lid = parcel.readInt();
        this.position = parcel.readString();
        this.cname = parcel.readString();
    }
}
