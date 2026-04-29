package com.chaoxing.mobile.common.view;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BottomItem implements Parcelable {
    public static final Parcelable.Creator<BottomItem> CREATOR = new C10890a();
    private int icon;

    /* renamed from: id */
    private int f36909id;
    private int left;
    private String option;
    private int right;
    private int textColor;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.view.BottomItem$a */
    public class C10890a implements Parcelable.Creator<BottomItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BottomItem createFromParcel(Parcel in2) {
            return new BottomItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BottomItem[] newArray(int size) {
            return new BottomItem[size];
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
        return this.f36909id;
    }

    public int getLeft() {
        return this.left;
    }

    public String getOption() {
        return this.option;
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

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public void setId(int id2) {
        this.f36909id = id2;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public void setRight(int right) {
        this.right = right;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f36909id);
        dest.writeString(this.title);
        dest.writeInt(this.icon);
        dest.writeInt(this.left);
        dest.writeInt(this.right);
        dest.writeInt(this.textColor);
        dest.writeString(this.option);
    }

    public BottomItem(String title) {
        this.left = -1;
        this.right = -1;
        this.textColor = -1;
        this.title = title;
    }

    public BottomItem(Parcel in2) {
        this.left = -1;
        this.right = -1;
        this.textColor = -1;
        this.f36909id = in2.readInt();
        this.title = in2.readString();
        this.icon = in2.readInt();
        this.left = in2.readInt();
        this.right = in2.readInt();
        this.textColor = in2.readInt();
        this.option = in2.readString();
    }
}
