package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RowEntity implements Parcelable {
    public static final Parcelable.Creator<RowEntity> CREATOR = new C21797a();
    private List<LinkEntity> linkParameters;
    private String rowValue;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.RowEntity$a */
    public class C21797a implements Parcelable.Creator<RowEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RowEntity createFromParcel(Parcel source) {
            return new RowEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RowEntity[] newArray(int size) {
            return new RowEntity[size];
        }
    }

    public RowEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RowEntity(Parcel in2) {
        this.rowValue = in2.readString();
        in2.readList(this.linkParameters, Thread.currentThread().getContextClassLoader());
    }

    public List<LinkEntity> getLinkParameters() {
        return this.linkParameters;
    }

    public String getRowValue() {
        return this.rowValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.rowValue);
        dest.writeList(this.linkParameters);
    }
}
