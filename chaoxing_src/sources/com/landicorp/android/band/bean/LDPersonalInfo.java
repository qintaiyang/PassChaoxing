package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDPersonalInfo implements Parcelable {
    public static final Parcelable.Creator<LDPersonalInfo> CREATOR = new Parcelable.Creator<LDPersonalInfo>() { // from class: com.landicorp.android.band.bean.LDPersonalInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDPersonalInfo createFromParcel(Parcel parcel) {
            return new LDPersonalInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDPersonalInfo[] newArray(int i11) {
            return new LDPersonalInfo[i11];
        }
    };
    private String birthday;
    private int height;
    private SEX sex;
    private int weight;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SEX implements Parcelable {
        FEMALE,
        MALE;

        public static final Parcelable.Creator<SEX> CREATOR = new Parcelable.Creator<SEX>() { // from class: com.landicorp.android.band.bean.LDPersonalInfo.SEX.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SEX createFromParcel(Parcel parcel) {
                return SEX.valuesCustom()[parcel.readInt()];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SEX[] newArray(int i11) {
                return new SEX[i11];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static SEX[] valuesCustom() {
            SEX[] sexArrValuesCustom = values();
            int length = sexArrValuesCustom.length;
            SEX[] sexArr = new SEX[length];
            System.arraycopy(sexArrValuesCustom, 0, sexArr, 0, length);
            return sexArr;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(ordinal());
        }
    }

    public LDPersonalInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDPersonalInfo(Parcel parcel) {
        this.height = parcel.readInt();
        this.weight = parcel.readInt();
        this.birthday = parcel.readString();
        this.sex = (SEX) parcel.readParcelable(SEX.class.getClassLoader());
    }

    public String getBirthday() {
        return this.birthday;
    }

    public int getHeight() {
        return this.height;
    }

    public SEX getSex() {
        return this.sex;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setSex(SEX sex) {
        this.sex = sex;
    }

    public void setWeight(int i11) {
        this.weight = i11;
    }

    public String toString() {
        return "heigth = " + this.height + "cm\nweight = " + this.weight + "kg\nbirthday = " + this.birthday + "\nsex = " + this.sex;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.height);
        parcel.writeInt(this.weight);
        parcel.writeString(this.birthday);
        parcel.writeParcelable(this.sex, i11);
    }
}
