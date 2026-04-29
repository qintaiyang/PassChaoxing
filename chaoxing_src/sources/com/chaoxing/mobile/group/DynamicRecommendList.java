package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicRecommendList implements Parcelable {
    public static final Parcelable.Creator<DynamicRecommendList> CREATOR = new C13506a();
    private List<DynamicRecommend> list;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicRecommendList$a */
    public class C13506a implements Parcelable.Creator<DynamicRecommendList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicRecommendList createFromParcel(Parcel in2) {
            return new DynamicRecommendList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicRecommendList[] newArray(int size) {
            return new DynamicRecommendList[size];
        }
    }

    public DynamicRecommendList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicRecommendList(Parcel in2) {
        this.type = in2.readInt();
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        in2.readList(arrayList, TopicImage.class.getClassLoader());
    }

    public List<DynamicRecommend> getList() {
        return this.list;
    }

    public int getType() {
        return this.type;
    }

    public void setList(List<DynamicRecommend> list) {
        this.list = list;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.type);
        if (this.list == null) {
            this.list = new ArrayList();
        }
        parcel.writeList(this.list);
    }
}
