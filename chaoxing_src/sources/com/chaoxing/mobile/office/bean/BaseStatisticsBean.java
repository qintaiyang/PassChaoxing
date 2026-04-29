package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BaseStatisticsBean implements Parcelable {
    public static final Parcelable.Creator<BaseStatisticsBean> CREATOR = new C19934a();
    private String cause;
    private int deptId;
    private long edate;

    /* renamed from: id */
    private int f73496id;
    private long inserttime;
    private int lday;
    private int lhour;
    private String linkUrl;
    private int lminute;
    private List<String> picture;
    private long sdate;
    private int uid;
    private String uname;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.BaseStatisticsBean$a */
    public class C19934a implements Parcelable.Creator<BaseStatisticsBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseStatisticsBean createFromParcel(Parcel source) {
            return new BaseStatisticsBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseStatisticsBean[] newArray(int size) {
            return new BaseStatisticsBean[size];
        }
    }

    public BaseStatisticsBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseStatisticsBean(Parcel in2) {
        this.cause = in2.readString();
        this.deptId = in2.readInt();
        this.edate = in2.readLong();
        this.f73496id = in2.readInt();
        this.inserttime = in2.readLong();
        this.lday = in2.readInt();
        this.lhour = in2.readInt();
        this.lminute = in2.readInt();
        this.picture = in2.readArrayList(String.class.getClassLoader());
        this.sdate = in2.readLong();
        this.uid = in2.readInt();
        this.uname = in2.readString();
        this.updatetime = in2.readLong();
        this.linkUrl = in2.readString();
    }

    public String getCause() {
        return this.cause;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public long getEdate() {
        return this.edate;
    }

    public int getId() {
        return this.f73496id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public int getLday() {
        return this.lday;
    }

    public int getLhour() {
        return this.lhour;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public int getLminute() {
        return this.lminute;
    }

    public List<String> getPicture() {
        return this.picture;
    }

    public long getSdate() {
        return this.sdate;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cause);
        dest.writeInt(this.deptId);
        dest.writeLong(this.edate);
        dest.writeInt(this.f73496id);
        dest.writeLong(this.inserttime);
        dest.writeInt(this.lday);
        dest.writeInt(this.lhour);
        dest.writeInt(this.lminute);
        dest.writeList(this.picture);
        dest.writeLong(this.sdate);
        dest.writeInt(this.uid);
        dest.writeString(this.uname);
        dest.writeLong(this.updatetime);
        dest.writeString(this.linkUrl);
    }
}
