package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ActiveData implements Parcelable {
    public static final Parcelable.Creator<ActiveData> CREATOR = new C13674a();
    private List<ActiveDetailBean> data;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ActiveData$a */
    public class C13674a implements Parcelable.Creator<ActiveData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveData createFromParcel(Parcel in2) {
            return new ActiveData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActiveData[] newArray(int size) {
            return new ActiveData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ActiveDetailBean> getData() {
        return this.data;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<ActiveDetailBean> data) {
        this.data = data;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeTypedList(this.data);
    }

    public ActiveData(Parcel in2) {
        this.result = in2.readInt();
        this.data = in2.createTypedArrayList(ActiveDetailBean.CREATOR);
    }
}
