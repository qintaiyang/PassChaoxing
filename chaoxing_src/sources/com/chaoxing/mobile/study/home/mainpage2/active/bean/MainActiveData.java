package com.chaoxing.mobile.study.home.mainpage2.active.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainActiveData implements Parcelable {
    public static final Parcelable.Creator<MainActiveData> CREATOR = new C22414a();
    private Resource resource;
    private int state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveData$a */
    public class C22414a implements Parcelable.Creator<MainActiveData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MainActiveData createFromParcel(Parcel in2) {
            return new MainActiveData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MainActiveData[] newArray(int size) {
            return new MainActiveData[size];
        }
    }

    public MainActiveData(Resource resource) {
        this.resource = resource;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Resource getResource() {
        return this.resource;
    }

    public int getState() {
        return this.state;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setState(int state) {
        this.state = state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.resource, flags);
        dest.writeInt(this.state);
    }

    public MainActiveData(Parcel in2) {
        this.resource = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.state = in2.readInt();
    }
}
