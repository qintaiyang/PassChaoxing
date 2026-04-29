package com.chaoxing.mobile.fanya.view;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzItem implements Parcelable {
    public static final Parcelable.Creator<ClazzItem> CREATOR = new C13237a();
    private String itemId;
    private boolean select;
    private String subtitle;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.ClazzItem$a */
    public class C13237a implements Parcelable.Creator<ClazzItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClazzItem createFromParcel(Parcel source) {
            return new ClazzItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClazzItem[] newArray(int size) {
            return new ClazzItem[size];
        }
    }

    public ClazzItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClazzItem(Parcel in2) {
        this.title = in2.readString();
        this.subtitle = in2.readString();
        this.select = in2.readByte() != 0;
        this.itemId = in2.readString();
    }

    public String getItemId() {
        return this.itemId;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isSelect() {
        return this.select;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setSelect(boolean select) {
        this.select = select;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeByte(this.select ? (byte) 1 : (byte) 0);
        parcel.writeString(this.itemId);
    }
}
