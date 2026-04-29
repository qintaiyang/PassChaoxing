package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MenuInfoList implements Parcelable {
    public static final Parcelable.Creator<MenuInfoList> CREATOR = new C7671a();
    public String menu;
    public String option;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.MenuInfoList$a */
    public class C7671a implements Parcelable.Creator<MenuInfoList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MenuInfoList createFromParcel(Parcel parcel) {
            return new MenuInfoList(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MenuInfoList[] newArray(int i11) {
            return new MenuInfoList[i11];
        }
    }

    public MenuInfoList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MenuInfoList(Parcel parcel) {
        this.menu = parcel.readString();
        this.option = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.menu);
        parcel.writeString(this.option);
    }
}
