package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Content implements Parcelable {
    public static final Parcelable.Creator<Content> CREATOR = new C7403a();
    private String describe;
    private int itemType;
    private String left;
    private String needStyle;
    private String right;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_CONTENT,
        ITEM_LABEL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.Content$a */
    public class C7403a implements Parcelable.Creator<Content> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Content createFromParcel(Parcel source) {
            return new Content(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Content[] newArray(int size) {
            return new Content[size];
        }
    }

    public Content() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Content(Parcel in2) {
        this.itemType = in2.readInt();
        this.describe = in2.readString();
        this.needStyle = in2.readString();
        this.left = in2.readString();
        this.right = in2.readString();
    }

    public String getDescribe() {
        return this.describe;
    }

    public int getItemType() {
        return this.itemType;
    }

    public String getLeft() {
        return this.left;
    }

    public String getNeedStyle() {
        return this.needStyle;
    }

    public String getRight() {
        return this.right;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setLeft(String left) {
        this.left = left;
    }

    public void setNeedStyle(String needStyle) {
        this.needStyle = needStyle;
    }

    public void setRight(String right) {
        this.right = right;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.itemType);
        dest.writeString(this.describe);
        dest.writeString(this.needStyle);
        dest.writeString(this.left);
        dest.writeString(this.right);
    }
}
