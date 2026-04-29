package com.chaoxing.mobile.group.bean;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReportItem implements Parcelable {
    public static final Parcelable.Creator<ReportItem> CREATOR = new C13717a();
    public static final int ITEM_ADD = 0;
    public static final int ITEM_IMAGE = 1;
    private String compressPath;
    private Uri data;
    private int itemType;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ReportItem$a */
    public class C13717a implements Parcelable.Creator<ReportItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReportItem createFromParcel(Parcel in2) {
            return new ReportItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReportItem[] newArray(int size) {
            return new ReportItem[size];
        }
    }

    private ReportItem(int itemType) {
        this.itemType = itemType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static ReportItem createAdd() {
        return new ReportItem(0);
    }

    public static ReportItem createImage(Uri uri) {
        ReportItem reportItem = new ReportItem(1);
        reportItem.data = uri;
        return reportItem;
    }

    public String getCompressPath() {
        return this.compressPath;
    }

    public Uri getData() {
        return this.data;
    }

    public int getItemType() {
        return this.itemType;
    }

    public String getName() {
        return this.name;
    }

    public void setCompressPath(String compressPath) {
        this.compressPath = compressPath;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.itemType);
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.compressPath);
        dest.writeString(this.name);
    }

    public ReportItem(Parcel in2) {
        this.itemType = in2.readInt();
        this.data = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.compressPath = in2.readString();
        this.name = in2.readString();
    }
}
