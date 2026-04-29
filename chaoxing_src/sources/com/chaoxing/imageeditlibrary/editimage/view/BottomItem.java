package com.chaoxing.imageeditlibrary.editimage.view;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BottomItem implements Parcelable {
    public static final Parcelable.Creator<BottomItem> CREATOR = new C7554a();
    private int icon;

    /* renamed from: id */
    private int f24175id;
    private int left;
    private int right;
    private int textColor;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum OptionType {
        OPTION_CLOUD,
        OPTION_SHARE,
        OPTION_SEND,
        OPTION_SAVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.BottomItem$a */
    public class C7554a implements Parcelable.Creator<BottomItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BottomItem createFromParcel(Parcel parcel) {
            return new BottomItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BottomItem[] newArray(int i11) {
            return new BottomItem[i11];
        }
    }

    public BottomItem() {
        this.left = -1;
        this.right = -1;
        this.textColor = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f24175id;
    }

    public int getLeft() {
        return this.left;
    }

    public int getRight() {
        return this.right;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public String getTitle() {
        return this.title;
    }

    public void setIcon(int i11) {
        this.icon = i11;
    }

    public void setId(int i11) {
        this.f24175id = i11;
    }

    public void setLeft(int i11) {
        this.left = i11;
    }

    public void setRight(int i11) {
        this.right = i11;
    }

    public void setTextColor(int i11) {
        this.textColor = i11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeInt(this.icon);
        parcel.writeInt(this.left);
        parcel.writeInt(this.right);
        parcel.writeInt(this.textColor);
        parcel.writeInt(this.f24175id);
    }

    public BottomItem(String str) {
        this.left = -1;
        this.right = -1;
        this.textColor = -1;
        this.title = str;
    }

    public BottomItem(Parcel parcel) {
        this.left = -1;
        this.right = -1;
        this.textColor = -1;
        this.title = parcel.readString();
        this.icon = parcel.readInt();
        this.left = parcel.readInt();
        this.right = parcel.readInt();
        this.textColor = parcel.readInt();
        this.f24175id = parcel.readInt();
    }
}
