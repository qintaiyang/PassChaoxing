package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyWorkHoursBean implements Parcelable {
    public static final Parcelable.Creator<DailyWorkHoursBean> CREATOR = new C19944a();
    private float avg;
    private int cpage;
    private List<ClockUser> list;
    private float schedule;
    private int totalPage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.DailyWorkHoursBean$a */
    public class C19944a implements Parcelable.Creator<DailyWorkHoursBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyWorkHoursBean createFromParcel(Parcel in2) {
            return new DailyWorkHoursBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyWorkHoursBean[] newArray(int size) {
            return new DailyWorkHoursBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAvg() {
        return this.avg;
    }

    public int getCpage() {
        return this.cpage;
    }

    public List<ClockUser> getList() {
        return this.list;
    }

    public float getSchedule() {
        return this.schedule;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setAvg(float avg) {
        this.avg = avg;
    }

    public void setCpage(int cpage) {
        this.cpage = cpage;
    }

    public void setList(List<ClockUser> list) {
        this.list = list;
    }

    public void setSchedule(float schedule) {
        this.schedule = schedule;
    }

    public void setTotalPage(int totalPage) {
        this.totalPage = totalPage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.schedule);
        dest.writeFloat(this.avg);
        dest.writeInt(this.cpage);
        dest.writeInt(this.totalPage);
        dest.writeTypedList(this.list);
    }

    public DailyWorkHoursBean(Parcel in2) {
        this.schedule = in2.readFloat();
        this.avg = in2.readFloat();
        this.cpage = in2.readInt();
        this.totalPage = in2.readInt();
        this.list = in2.createTypedArrayList(ClockUser.CREATOR);
    }
}
