package com.chaoxing.mobile.study.home.mainpage2.active.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainActiveTab implements Parcelable {
    public static final Parcelable.Creator<MainActiveTab> CREATOR = new C22415a();
    private String cataid;

    /* renamed from: id */
    private String f82656id;
    private String name;
    private int sort;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab$a */
    public class C22415a implements Parcelable.Creator<MainActiveTab> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MainActiveTab createFromParcel(Parcel in2) {
            return new MainActiveTab(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MainActiveTab[] newArray(int size) {
            return new MainActiveTab[size];
        }
    }

    public MainActiveTab(String cataid, String name) {
        this.cataid = cataid;
        this.name = name;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getId() {
        return this.f82656id;
    }

    public String getName() {
        return this.name;
    }

    public int getSort() {
        return this.sort;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setId(String id2) {
        this.f82656id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cataid);
        dest.writeString(this.name);
        dest.writeString(this.f82656id);
        dest.writeInt(this.sort);
    }

    public MainActiveTab(Parcel in2) {
        this.cataid = in2.readString();
        this.name = in2.readString();
        this.f82656id = in2.readString();
        this.sort = in2.readInt();
    }
}
