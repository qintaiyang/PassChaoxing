package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonalPrivacy implements Parcelable {
    public static final Parcelable.Creator<PersonalPrivacy> CREATOR = new C16884a();
    private long code;

    /* renamed from: id */
    private int f60047id;
    private long inserttime;
    private int openval;
    private int status;
    private String typeName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.PersonalPrivacy$a */
    public class C16884a implements Parcelable.Creator<PersonalPrivacy> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PersonalPrivacy createFromParcel(Parcel source) {
            return new PersonalPrivacy(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersonalPrivacy[] newArray(int size) {
            return new PersonalPrivacy[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public long getCode() {
        return this.code;
    }

    public int getId() {
        return this.f60047id;
    }

    public int getOpenval() {
        return this.openval;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setId(int id2) {
        this.f60047id = id2;
    }

    public void setOpenval(int openval) {
        this.openval = openval;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.code);
        dest.writeInt(this.f60047id);
        dest.writeLong(this.inserttime);
        dest.writeInt(this.openval);
        dest.writeInt(this.status);
        dest.writeString(this.typeName);
    }

    public PersonalPrivacy(Parcel source) {
        this.code = source.readLong();
        this.f60047id = source.readInt();
        this.inserttime = source.readLong();
        this.openval = source.readInt();
        this.status = source.readInt();
        this.typeName = source.readString();
    }
}
