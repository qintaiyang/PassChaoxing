package com.chaoxing.mobile.resource.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecommendResourceList implements Parcelable {
    public static final Parcelable.Creator<RecommendResourceList> CREATOR = new C21086a();
    private int count;
    private int page;
    private List<Resource> resourceList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.bean.RecommendResourceList$a */
    public class C21086a implements Parcelable.Creator<RecommendResourceList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendResourceList createFromParcel(Parcel in2) {
            return new RecommendResourceList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendResourceList[] newArray(int size) {
            return new RecommendResourceList[size];
        }
    }

    public RecommendResourceList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendResourceList(Parcel in2) {
        this.page = in2.readInt();
        this.count = in2.readInt();
        this.resourceList = in2.createTypedArrayList(Resource.CREATOR);
    }

    public int getCount() {
        return this.count;
    }

    public int getPage() {
        return this.page;
    }

    public List<Resource> getResourceList() {
        return this.resourceList;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setResourceList(List<Resource> resourceList) {
        this.resourceList = resourceList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.page);
        dest.writeInt(this.count);
        dest.writeTypedList(this.resourceList);
    }
}
