package com.chaoxing.study.contacts.blacklist.persistence;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ListModel<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ListModel> CREATOR = new C24163a();
    private int lastPage;
    private String lastValue;
    private ArrayList<T> list;
    private String offsetValue;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.blacklist.persistence.ListModel$a */
    public class C24163a implements Parcelable.Creator<ListModel> {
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public ArrayList<T> getList() {
        return this.list;
    }

    public String getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(ArrayList<T> list) {
        this.list = list;
    }

    public void setOffsetValue(String offsetValue) {
        this.offsetValue = offsetValue;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("list", this.list);
        dest.writeBundle(bundle);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
        dest.writeString(this.lastValue);
        dest.writeString(this.offsetValue);
    }

    public ListModel(Parcel in2) {
        this.list = in2.readBundle().getParcelableArrayList("list");
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
        this.offsetValue = in2.readString();
    }
}
