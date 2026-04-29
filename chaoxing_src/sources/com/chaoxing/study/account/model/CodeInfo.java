package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CodeInfo implements Parcelable {
    public static final Parcelable.Creator<CodeInfo> CREATOR = new C24081a();
    private String dwcode;
    private int dwtype;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.CodeInfo$a */
    public class C24081a implements Parcelable.Creator<CodeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CodeInfo createFromParcel(Parcel parcel) {
            return new CodeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CodeInfo[] newArray(int i11) {
            return new CodeInfo[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDwcode() {
        return this.dwcode;
    }

    public int getDwtype() {
        return this.dwtype;
    }

    public void setDwcode(String str) {
        this.dwcode = str;
    }

    public void setDwtype(int i11) {
        this.dwtype = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.dwcode);
        parcel.writeInt(this.dwtype);
    }

    public CodeInfo(Parcel parcel) {
        this.dwcode = parcel.readString();
        this.dwtype = parcel.readInt();
    }
}
