package com.chaoxing.mobile.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NationalCode implements Parcelable, Comparable<NationalCode> {
    public static final Parcelable.Creator<NationalCode> CREATOR = new C22059a();
    private String code;

    /* renamed from: en */
    private String f81434en;
    private String indicator;
    private String initials;
    private String pinyin;

    /* renamed from: zh */
    private String f81435zh;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCode$a */
    public class C22059a implements Parcelable.Creator<NationalCode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NationalCode createFromParcel(Parcel in2) {
            return new NationalCode(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NationalCode[] newArray(int size) {
            return new NationalCode[size];
        }
    }

    public NationalCode() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NationalCode(String code, String en2, String zh2, String initials) {
        this.code = code;
        this.f81434en = en2;
        this.f81435zh = zh2;
        this.initials = initials;
    }

    @Override // java.lang.Comparable
    public int compareTo(NationalCode o11) {
        String initials = o11.getInitials();
        for (int i11 = 0; i11 < this.initials.length() && i11 < initials.length(); i11++) {
            if (this.initials.charAt(i11) < initials.charAt(i11)) {
                return -1;
            }
            if (this.initials.charAt(i11) > initials.charAt(i11)) {
                return 1;
            }
        }
        if (this.initials.length() < initials.length()) {
            return -1;
        }
        return this.initials.length() > initials.length() ? 1 : 0;
    }

    public String getCode() {
        return this.code;
    }

    public String getEn() {
        return this.f81434en;
    }

    public String getIndicator() {
        return this.indicator;
    }

    public String getInitials() {
        return this.initials;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    public String getZh() {
        return this.f81435zh;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setEn(String en2) {
        this.f81434en = en2;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    public void setInitials(String initials) {
        this.initials = initials;
    }

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin;
    }

    public void setZh(String zh2) {
        this.f81435zh = zh2;
    }

    public String toString() {
        return "NationalCode{code='" + this.code + "', en='" + this.f81434en + "', zh='" + this.f81435zh + "', initials='" + this.initials + "', indicator='" + this.indicator + "', pinyin='" + this.pinyin + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.code);
        dest.writeString(this.f81434en);
        dest.writeString(this.f81435zh);
        dest.writeString(this.initials);
        dest.writeString(this.indicator);
        dest.writeString(this.pinyin);
    }

    public NationalCode(Parcel in2) {
        this.code = in2.readString();
        this.f81434en = in2.readString();
        this.f81435zh = in2.readString();
        this.initials = in2.readString();
        this.indicator = in2.readString();
        this.pinyin = in2.readString();
    }
}
