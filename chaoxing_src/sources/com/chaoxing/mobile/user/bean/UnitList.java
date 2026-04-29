package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitList implements Parcelable {
    public static final Parcelable.Creator<UnitList> CREATOR = new C22730a();
    private List<UnitConfig> configList;
    private List<UnitDetail> fidDetailList;
    private List<Long> fidList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.UnitList$a */
    public class C22730a implements Parcelable.Creator<UnitList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitList createFromParcel(Parcel parcel) {
            return new UnitList(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitList[] newArray(int i11) {
            return new UnitList[i11];
        }
    }

    public UnitList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitList(Parcel parcel) {
        this.fidList = new ArrayList();
        int i11 = parcel.readInt();
        if (i11 > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                this.fidList.add(Long.valueOf(parcel.readLong()));
            }
        }
        this.configList = parcel.createTypedArrayList(UnitConfig.CREATOR);
        this.fidDetailList = parcel.createTypedArrayList(UnitDetail.CREATOR);
    }

    public List<UnitConfig> getConfigList() {
        return this.configList;
    }

    public List<UnitDetail> getFidDetailList() {
        return this.fidDetailList;
    }

    public List<Long> getFidList() {
        return this.fidList;
    }

    public void setConfigList(List<UnitConfig> list) {
        this.configList = list;
    }

    public void setFidDetailList(List<UnitDetail> list) {
        this.fidDetailList = list;
    }

    public void setFidList(List<Long> list) {
        this.fidList = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        List<Long> list = this.fidList;
        if (list != null) {
            parcel.writeInt(list.size());
            Iterator<Long> it = this.fidList.iterator();
            while (it.hasNext()) {
                parcel.writeLong(it.next().longValue());
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeTypedList(this.configList);
        parcel.writeTypedList(this.fidDetailList);
    }
}
