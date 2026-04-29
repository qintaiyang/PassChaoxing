package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FilterLabelBean implements Parcelable {
    public static final Parcelable.Creator<FilterLabelBean> CREATOR = new C12239a();
    private static final int TYPE_TIME_CHOOSE = 1;

    /* renamed from: Id */
    private String f42088Id;
    private List<FilterItemBean> filterList;
    private boolean fold;
    private String name;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.FilterLabelBean$a */
    public class C12239a implements Parcelable.Creator<FilterLabelBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FilterLabelBean createFromParcel(Parcel source) {
            return new FilterLabelBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterLabelBean[] newArray(int size) {
            return new FilterLabelBean[size];
        }
    }

    public FilterLabelBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FilterLabelBean(Parcel in2) {
        this.name = in2.readString();
        this.f42088Id = in2.readString();
        this.type = in2.readInt();
        this.filterList = in2.createTypedArrayList(FilterItemBean.CREATOR);
        this.fold = in2.readByte() != 0;
    }

    public List<FilterItemBean> getFilterList() {
        return this.filterList;
    }

    public String getId() {
        return this.f42088Id;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public boolean isFold() {
        return this.fold;
    }

    public void setFilterList(List<FilterItemBean> filterList) {
        this.filterList = filterList;
    }

    public void setFold(boolean fold) {
        this.fold = fold;
    }

    public void setId(String id2) {
        this.f42088Id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.f42088Id);
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.filterList);
        parcel.writeByte(this.fold ? (byte) 1 : (byte) 0);
    }
}
