package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FlexiblePunchSetBean implements Parcelable {
    public static final Parcelable.Creator<FlexiblePunchSetBean> CREATOR = new C19949a();
    private List<FlexiblePunchSetEntity> list;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.FlexiblePunchSetBean$a */
    public class C19949a implements Parcelable.Creator<FlexiblePunchSetBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FlexiblePunchSetBean createFromParcel(Parcel in2) {
            return new FlexiblePunchSetBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FlexiblePunchSetBean[] newArray(int size) {
            return new FlexiblePunchSetBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<FlexiblePunchSetEntity> getList() {
        return this.list;
    }

    public int getVersion() {
        return this.version;
    }

    public void setList(List<FlexiblePunchSetEntity> list) {
        this.list = list;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.version);
        dest.writeTypedList(this.list);
    }

    public FlexiblePunchSetBean(Parcel in2) {
        this.version = in2.readInt();
        this.list = in2.createTypedArrayList(FlexiblePunchSetEntity.CREATOR);
    }
}
