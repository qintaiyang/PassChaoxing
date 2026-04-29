package com.chaoxing.library.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ListModel<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ListModel> CREATOR = new C8158a();
    private int lastPage;
    private int lastValue;
    private ArrayList<T> list;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.data.ListModel$a */
    public class C8158a implements Parcelable.Creator<ListModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListModel createFromParcel(Parcel in2) {
            return new ListModel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ListModel[] newArray(int size) {
            return new ListModel[size];
        }
    }

    public ListModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ListModel(ArrayList<T> list, int pageSize, int lastPage, int lastValue) {
        this.list = list;
        this.pageSize = pageSize;
        this.lastPage = lastPage;
        this.lastValue = lastValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public int getLastValue() {
        return this.lastValue;
    }

    public ArrayList<T> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(int lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(ArrayList<T> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("list", this.list);
        dest.writeBundle(bundle);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
        dest.writeInt(this.lastValue);
    }

    public ListModel(Parcel in2) {
        this.list = in2.readBundle().getParcelableArrayList("list");
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readInt();
    }
}
