package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllowConfig implements Parcelable {
    public static final Parcelable.Creator<AllowConfig> CREATOR = new C24138a();
    private int contacts;
    private int structure;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.AllowConfig$a */
    public class C24138a implements Parcelable.Creator<AllowConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AllowConfig createFromParcel(Parcel in2) {
            return new AllowConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AllowConfig[] newArray(int size) {
            return new AllowConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getContacts() {
        return this.contacts;
    }

    public int getStructure() {
        return this.structure;
    }

    public void setContacts(int contacts) {
        this.contacts = contacts;
    }

    public void setStructure(int structure) {
        this.structure = structure;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.structure);
        dest.writeInt(this.contacts);
    }

    public AllowConfig(Parcel in2) {
        this.structure = in2.readInt();
        this.contacts = in2.readInt();
    }
}
