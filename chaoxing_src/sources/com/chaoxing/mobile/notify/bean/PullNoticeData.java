package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.notify.NoticeInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PullNoticeData implements Parcelable {
    public static final Parcelable.Creator<PullNoticeData> CREATOR = new C19052a();
    private long lastAuxValue;
    private int lastPage;
    private long lastValue;
    private List<NoticeInfo> list;
    private long offsetAuxValue;
    private long offsetValue;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.PullNoticeData$a */
    public class C19052a implements Parcelable.Creator<PullNoticeData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PullNoticeData createFromParcel(Parcel source) {
            return new PullNoticeData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PullNoticeData[] newArray(int size) {
            return new PullNoticeData[size];
        }
    }

    public PullNoticeData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PullNoticeData(Parcel in2) {
        this.lastValue = in2.readLong();
        this.lastPage = in2.readInt();
        this.offsetValue = in2.readLong();
        this.pageSize = in2.readInt();
        this.list = in2.createTypedArrayList(NoticeInfo.CREATOR);
        this.lastAuxValue = in2.readLong();
        this.offsetAuxValue = in2.readLong();
    }

    public long getLastAuxValue() {
        return this.lastAuxValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<NoticeInfo> getList() {
        return this.list;
    }

    public long getOffsetAuxValue() {
        return this.offsetAuxValue;
    }

    public long getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastAuxValue(long lastAuxValue) {
        this.lastAuxValue = lastAuxValue;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<NoticeInfo> list) {
        this.list = list;
    }

    public void setOffsetAuxValue(long offsetAuxValue) {
        this.offsetAuxValue = offsetAuxValue;
    }

    public void setOffsetValue(long offsetValue) {
        this.offsetValue = offsetValue;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.lastValue);
        dest.writeInt(this.lastPage);
        dest.writeLong(this.offsetValue);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.list);
        dest.writeLong(this.lastAuxValue);
        dest.writeLong(this.offsetAuxValue);
    }
}
