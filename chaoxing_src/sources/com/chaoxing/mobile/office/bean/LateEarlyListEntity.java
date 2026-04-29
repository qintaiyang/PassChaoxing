package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LateEarlyListEntity implements Parcelable {
    public static final Parcelable.Creator<LateEarlyListEntity> CREATOR = new C19953a();
    private List<LateEarlyEntity> countList;
    private int cpage;
    private List<LateEarlyEntity> earlyList;
    private List<LateEarlyEntity> lateList;
    private int pageSize;
    private List<LateEarlyEntity> punchList;
    private int total;
    private int userCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LateEarlyListEntity$a */
    public class C19953a implements Parcelable.Creator<LateEarlyListEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LateEarlyListEntity createFromParcel(Parcel in2) {
            return new LateEarlyListEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LateEarlyListEntity[] newArray(int size) {
            return new LateEarlyListEntity[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<LateEarlyEntity> getCountList() {
        return this.countList;
    }

    public int getCpage() {
        return this.cpage;
    }

    public List<LateEarlyEntity> getEarlyList() {
        return this.earlyList;
    }

    public List<LateEarlyEntity> getLateList() {
        return this.lateList;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public List<LateEarlyEntity> getPunchList() {
        return this.punchList;
    }

    public int getTotal() {
        return this.total;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public void setCountList(List<LateEarlyEntity> countList) {
        this.countList = countList;
    }

    public void setCpage(int cpage) {
        this.cpage = cpage;
    }

    public void setEarlyList(List<LateEarlyEntity> earlyList) {
        this.earlyList = earlyList;
    }

    public void setLateList(List<LateEarlyEntity> lateList) {
        this.lateList = lateList;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setPunchList(List<LateEarlyEntity> punchList) {
        this.punchList = punchList;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setUserCount(int userCount) {
        this.userCount = userCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.total);
        dest.writeInt(this.cpage);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.userCount);
        dest.writeTypedList(this.lateList);
        dest.writeTypedList(this.earlyList);
        dest.writeTypedList(this.countList);
        dest.writeTypedList(this.punchList);
    }

    public LateEarlyListEntity(Parcel in2) {
        this.total = in2.readInt();
        this.cpage = in2.readInt();
        this.pageSize = in2.readInt();
        this.userCount = in2.readInt();
        Parcelable.Creator<LateEarlyEntity> creator = LateEarlyEntity.CREATOR;
        this.lateList = in2.createTypedArrayList(creator);
        this.earlyList = in2.createTypedArrayList(creator);
        this.countList = in2.createTypedArrayList(creator);
        this.punchList = in2.createTypedArrayList(creator);
    }
}
