package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonReceiver implements Parcelable {
    public static final Parcelable.Creator<CommonReceiver> CREATOR = new C24117a();
    public static final int TYPE_UNIT_CONTACT = 17;
    public static final int TYPE_UNIT_CONTACT_AND_STRUCTURE = 18;
    public static final int TYPE_UNIT_STRUCTURE = 14;
    public static final int TYPE_UNIT_STRUCTURE_ROLE = 20;
    public static final int TYPE_UNIT_STRUCTURE_ROLE_GROUP = 19;
    private String ext;

    /* renamed from: id */
    private String f90729id;
    private String name;
    private int opt;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.CommonReceiver$a */
    public class C24117a implements Parcelable.Creator<CommonReceiver> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommonReceiver createFromParcel(Parcel in2) {
            return new CommonReceiver(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonReceiver[] newArray(int size) {
            return new CommonReceiver[size];
        }
    }

    public CommonReceiver() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            CommonReceiver commonReceiver = (CommonReceiver) o11;
            if (Objects.equals(this.f90729id, commonReceiver.f90729id) && Objects.equals(this.ext, commonReceiver.ext)) {
                return true;
            }
        }
        return false;
    }

    public CommonReceiver(Parcel in2) {
        this.f90729id = in2.readString();
        this.name = in2.readString();
        this.type = in2.readInt();
        this.ext = in2.readString();
        this.opt = in2.readInt();
    }

    public String getExt() {
        return this.ext;
    }

    public String getId() {
        return this.f90729id;
    }

    public String getName() {
        return this.name;
    }

    public int getOpt() {
        return this.opt;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.f90729id);
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setId(String id2) {
        this.f90729id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpt(int opt) {
        this.opt = opt;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f90729id);
        dest.writeString(this.name);
        dest.writeInt(this.type);
        dest.writeString(this.ext);
        dest.writeInt(this.opt);
    }
}
