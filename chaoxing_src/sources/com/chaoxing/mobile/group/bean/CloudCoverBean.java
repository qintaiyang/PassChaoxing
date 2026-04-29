package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CloudCoverBean implements Parcelable {
    public static final Parcelable.Creator<CloudCoverBean> CREATOR = new C13682a();
    private int count;
    private List<Integer> data;
    private String fileNameFormat;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.CloudCoverBean$a */
    public class C13682a implements Parcelable.Creator<CloudCoverBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudCoverBean createFromParcel(Parcel source) {
            return new CloudCoverBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudCoverBean[] newArray(int size) {
            return new CloudCoverBean[size];
        }
    }

    public CloudCoverBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudCoverBean(Parcel in2) {
        this.count = in2.readInt();
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        in2.readList(arrayList, Integer.class.getClassLoader());
        this.fileNameFormat = in2.readString();
    }

    public int getCount() {
        return this.count;
    }

    public List<Integer> getData() {
        return this.data;
    }

    public String getFileNameFormat() {
        return this.fileNameFormat;
    }

    public void setCount(int pCount) {
        this.count = pCount;
    }

    public void setData(List<Integer> pData) {
        this.data = pData;
    }

    public void setFileNameFormat(String pFileNameFormat) {
        this.fileNameFormat = pFileNameFormat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count);
        dest.writeList(this.data);
        dest.writeString(this.fileNameFormat);
    }

    public void readFromParcel(Parcel source) {
        this.count = source.readInt();
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        source.readList(arrayList, Integer.class.getClassLoader());
        this.fileNameFormat = source.readString();
    }
}
