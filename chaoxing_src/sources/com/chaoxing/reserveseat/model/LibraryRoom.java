package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LibraryRoom implements Parcelable {
    public static final Parcelable.Creator<LibraryRoom> CREATOR = new C23987a();
    private int canApmCount;
    private Library library;
    private String pinyin;
    private String position;
    private int rid;
    private String rname;
    private List<Seat> seats;
    private String simplepinyin;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.LibraryRoom$a */
    public class C23987a implements Parcelable.Creator<LibraryRoom> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LibraryRoom createFromParcel(Parcel parcel) {
            return new LibraryRoom(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LibraryRoom[] newArray(int i11) {
            return new LibraryRoom[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCanApmCount() {
        return this.canApmCount;
    }

    public Library getLibrary() {
        return this.library;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    public String getPosition() {
        return this.position;
    }

    public int getRid() {
        return this.rid;
    }

    public String getRname() {
        return this.rname;
    }

    public List<Seat> getSeats() {
        return this.seats;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public void setCanApmCount(int i11) {
        this.canApmCount = i11;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }

    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setRid(int i11) {
        this.rid = i11;
    }

    public void setRname(String str) {
        this.rname = str;
    }

    public void setSeats(List<Seat> list) {
        this.seats = list;
    }

    public void setSimplepinyin(String str) {
        this.simplepinyin = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.pinyin);
        parcel.writeString(this.rname);
        parcel.writeString(this.simplepinyin);
        parcel.writeInt(this.canApmCount);
        parcel.writeString(this.position);
        parcel.writeInt(this.rid);
        parcel.writeParcelable(this.library, i11);
        parcel.writeTypedList(this.seats);
    }

    public LibraryRoom(Parcel parcel) {
        this.pinyin = parcel.readString();
        this.rname = parcel.readString();
        this.simplepinyin = parcel.readString();
        this.canApmCount = parcel.readInt();
        this.position = parcel.readString();
        this.rid = parcel.readInt();
        this.library = (Library) parcel.readParcelable(Library.class.getClassLoader());
        this.seats = parcel.createTypedArrayList(Seat.CREATOR);
    }
}
