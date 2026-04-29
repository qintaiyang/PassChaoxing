package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LimiteSendTypeDataList implements Parcelable {
    public static final Parcelable.Creator<LimiteSendTypeDataList> CREATOR = new C8590a();
    private List<SenType> senTypeList;
    private UnitLimit unitLimit;
    private String warningUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.LimiteSendTypeDataList$a */
    public class C8590a implements Parcelable.Creator<LimiteSendTypeDataList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LimiteSendTypeDataList createFromParcel(Parcel source) {
            return new LimiteSendTypeDataList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LimiteSendTypeDataList[] newArray(int size) {
            return new LimiteSendTypeDataList[size];
        }
    }

    public LimiteSendTypeDataList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LimiteSendTypeDataList(Parcel in2) {
        this.unitLimit = (UnitLimit) in2.readParcelable(UnitLimit.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.senTypeList = arrayList;
        in2.readList(arrayList, SenType.class.getClassLoader());
        this.warningUrl = in2.readString();
    }

    public List<SenType> getSenTypeList() {
        return this.senTypeList;
    }

    public UnitLimit getUnitLimit() {
        return this.unitLimit;
    }

    public String getWarningUrl() {
        return this.warningUrl;
    }

    public void readFromParcel(Parcel source) {
        this.unitLimit = (UnitLimit) source.readParcelable(UnitLimit.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.senTypeList = arrayList;
        source.readList(arrayList, SenType.class.getClassLoader());
        this.warningUrl = source.readString();
    }

    public void setSenTypeList(List<SenType> senTypeList) {
        this.senTypeList = senTypeList;
    }

    public void setUnitLimit(UnitLimit unitLimit) {
        this.unitLimit = unitLimit;
    }

    public void setWarningUrl(String pWarningUrl) {
        this.warningUrl = pWarningUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.unitLimit, flags);
        dest.writeList(this.senTypeList);
        dest.writeString(this.warningUrl);
    }
}
