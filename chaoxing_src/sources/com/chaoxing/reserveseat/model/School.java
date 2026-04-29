package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p722kq.InterfaceC37253a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class School implements Parcelable, InterfaceC37253a {
    public static final Parcelable.Creator<School> CREATOR = new C23991a();
    private int cid;
    private String cname;
    private String dongxiaoqu;
    private int fid;
    private String inserttime;
    private List<Library> librarys;
    private String position;
    private String simplepinyin;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.School$a */
    public class C23991a implements Parcelable.Creator<School> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public School createFromParcel(Parcel parcel) {
            return new School(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public School[] newArray(int i11) {
            return new School[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCid() {
        return this.cid;
    }

    public String getCname() {
        return this.cname;
    }

    public String getDongxiaoqu() {
        return this.dongxiaoqu;
    }

    public int getFid() {
        return this.fid;
    }

    public String getInserttime() {
        return this.inserttime;
    }

    public List<Library> getLibrarys() {
        return this.librarys;
    }

    @Override // p722kq.InterfaceC37253a
    public String getPickerViewText() {
        return this.cname;
    }

    public String getPosition() {
        return this.position;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public void setCid(int i11) {
        this.cid = i11;
    }

    public void setCname(String str) {
        this.cname = str;
    }

    public void setDongxiaoqu(String str) {
        this.dongxiaoqu = str;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setInserttime(String str) {
        this.inserttime = str;
    }

    public void setLibrarys(List<Library> list) {
        this.librarys = list;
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
        parcel.writeString(this.inserttime);
        parcel.writeString(this.dongxiaoqu);
        parcel.writeTypedList(this.librarys);
        parcel.writeString(this.simplepinyin);
        parcel.writeString(this.cname);
        parcel.writeString(this.position);
        parcel.writeInt(this.cid);
    }

    public School(Parcel parcel) {
        this.fid = parcel.readInt();
        this.inserttime = parcel.readString();
        this.dongxiaoqu = parcel.readString();
        this.librarys = parcel.createTypedArrayList(Library.CREATOR);
        this.simplepinyin = parcel.readString();
        this.cname = parcel.readString();
        this.position = parcel.readString();
        this.cid = parcel.readInt();
    }
}
