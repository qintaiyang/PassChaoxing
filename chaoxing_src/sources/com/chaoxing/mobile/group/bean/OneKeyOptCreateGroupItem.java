package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OneKeyOptCreateGroupItem implements Parcelable {
    public static final Parcelable.Creator<OneKeyOptCreateGroupItem> CREATOR = new C13704a();
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.OneKeyOptCreateGroupItem$a */
    public class C13704a implements Parcelable.Creator<OneKeyOptCreateGroupItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OneKeyOptCreateGroupItem createFromParcel(Parcel in2) {
            return new OneKeyOptCreateGroupItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OneKeyOptCreateGroupItem[] newArray(int size) {
            return new OneKeyOptCreateGroupItem[size];
        }
    }

    public OneKeyOptCreateGroupItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OneKeyOptCreateGroupItem(Parcel in2) {
        this.puid = in2.readString();
    }

    public String getPuid() {
        return this.puid;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
    }
}
