package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClearCacheItem implements Parcelable {
    public static final int CACHE_TYPE_BOOK = 40962;
    public static final int CACHE_TYPE_COURSE = 40960;
    public static final int CACHE_TYPE_SUBJECT = 40961;
    public static final int CACHE_TYPE_SUBJECT_CHAPTER = 40964;
    public static final Parcelable.Creator<ClearCacheItem> CREATOR = new C16880a();
    private List<ClearCacheItem> childItem;
    private String itemId;
    private String itemName;
    private String itemPath;
    private long itemSize;
    private int itemType;
    private int otherSet;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.ClearCacheItem$a */
    public class C16880a implements Parcelable.Creator<ClearCacheItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClearCacheItem createFromParcel(Parcel in2) {
            return new ClearCacheItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClearCacheItem[] newArray(int size) {
            return new ClearCacheItem[size];
        }
    }

    public ClearCacheItem() {
        this.childItem = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ClearCacheItem> getChildItem() {
        return this.childItem;
    }

    public String getItemId() {
        return this.itemId;
    }

    public String getItemName() {
        return this.itemName;
    }

    public String getItemPath() {
        return this.itemPath;
    }

    public long getItemSize() {
        return this.itemSize;
    }

    public int getItemType() {
        return this.itemType;
    }

    public int getOtherSet() {
        return this.otherSet;
    }

    public void setChildItem(List<ClearCacheItem> childItem) {
        this.childItem = childItem;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setItemPath(String itemPath) {
        this.itemPath = itemPath;
    }

    public void setItemSize(long itemSize) {
        this.itemSize = itemSize;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setOtherSet(int otherSet) {
        this.otherSet = otherSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.itemName);
        dest.writeLong(this.itemSize);
        dest.writeInt(this.itemType);
        dest.writeString(this.itemId);
        dest.writeString(this.itemPath);
        dest.writeTypedList(this.childItem);
        dest.writeInt(this.otherSet);
    }

    public ClearCacheItem(Parcel in2) {
        this.childItem = new ArrayList();
        this.itemName = in2.readString();
        this.itemSize = in2.readLong();
        this.itemType = in2.readInt();
        this.itemId = in2.readString();
        this.itemPath = in2.readString();
        this.childItem = in2.createTypedArrayList(CREATOR);
        this.otherSet = in2.readInt();
    }
}
