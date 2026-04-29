package com.chaoxing.mobile.notify;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class IssuingArray implements Parcelable {
    public static final Parcelable.Creator<IssuingArray> CREATOR = new C19009a();
    private int check;

    /* renamed from: id */
    private String f69617id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.IssuingArray$a */
    public class C19009a implements Parcelable.Creator<IssuingArray> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IssuingArray createFromParcel(Parcel source) {
            return new IssuingArray(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IssuingArray[] newArray(int size) {
            return new IssuingArray[size];
        }
    }

    public IssuingArray() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IssuingArray(Parcel in2) {
        this.f69617id = in2.readString();
        this.name = in2.readString();
        this.check = in2.readInt();
    }

    public int getCheck() {
        return this.check;
    }

    public String getId() {
        return this.f69617id;
    }

    public String getName() {
        return this.name;
    }

    public void setCheck(int check) {
        this.check = check;
    }

    public void setId(String id2) {
        this.f69617id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f69617id);
        dest.writeString(this.name);
        dest.writeInt(this.check);
    }
}
