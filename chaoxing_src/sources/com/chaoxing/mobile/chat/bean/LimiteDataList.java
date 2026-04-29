package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LimiteDataList implements Parcelable {
    public static final Parcelable.Creator<LimiteDataList> CREATOR = new C8587a();
    private transient List<LimiteLinkData> common_list;
    private transient List<LimiteLinkData> fid_list;
    private int lastPage;
    private long lastValue;
    private List<LimiteLinkData> list;
    private int pageSize;
    private List<SenType> senTypeList;
    private UnitLimit unitLimit;
    private long version;
    private String warningUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.LimiteDataList$a */
    public class C8587a implements Parcelable.Creator<LimiteDataList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LimiteDataList createFromParcel(Parcel source) {
            return new LimiteDataList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LimiteDataList[] newArray(int size) {
            return new LimiteDataList[size];
        }
    }

    public LimiteDataList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LimiteDataList(Parcel in2) {
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        in2.readList(arrayList, LimiteLinkData.class.getClassLoader());
        this.lastValue = in2.readLong();
        this.lastPage = in2.readInt();
        this.pageSize = in2.readInt();
        this.unitLimit = (UnitLimit) in2.readParcelable(UnitLimit.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.senTypeList = arrayList2;
        in2.readList(arrayList2, SenType.class.getClassLoader());
        this.warningUrl = in2.readString();
        this.version = in2.readLong();
    }

    public List<LimiteLinkData> getCommon_list() {
        return this.common_list;
    }

    public List<LimiteLinkData> getFid_list() {
        return this.fid_list;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<LimiteLinkData> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public List<SenType> getSenTypeList() {
        return this.senTypeList;
    }

    public UnitLimit getUnitLimit() {
        return this.unitLimit;
    }

    public long getVersion() {
        return this.version;
    }

    public String getWarningUrl() {
        return this.warningUrl;
    }

    public void readFromParcel(Parcel source) {
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        source.readList(arrayList, LimiteLinkData.class.getClassLoader());
        this.lastValue = source.readLong();
        this.lastPage = source.readInt();
        this.pageSize = source.readInt();
        this.unitLimit = (UnitLimit) source.readParcelable(UnitLimit.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.senTypeList = arrayList2;
        source.readList(arrayList2, SenType.class.getClassLoader());
        this.warningUrl = source.readString();
        this.version = source.readLong();
    }

    public void setCommon_list(List<LimiteLinkData> common_list) {
        this.common_list = common_list;
    }

    public void setFid_list(List<LimiteLinkData> fid_list) {
        this.fid_list = fid_list;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<LimiteLinkData> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setSenTypeList(List<SenType> senTypeList) {
        this.senTypeList = senTypeList;
    }

    public void setUnitLimit(UnitLimit unitLimit) {
        this.unitLimit = unitLimit;
    }

    public void setVersion(long version) {
        this.version = version;
    }

    public void setWarningUrl(String pWarningUrl) {
        this.warningUrl = pWarningUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeList(this.list);
        dest.writeLong(this.lastValue);
        dest.writeInt(this.lastPage);
        dest.writeInt(this.pageSize);
        dest.writeParcelable(this.unitLimit, flags);
        dest.writeList(this.senTypeList);
        dest.writeString(this.warningUrl);
        dest.writeLong(this.version);
    }
}
