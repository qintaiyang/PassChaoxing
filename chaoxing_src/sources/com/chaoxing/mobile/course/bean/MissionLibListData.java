package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.fanya.ClassTask;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionLibListData implements Parcelable {
    public static final Parcelable.Creator<MissionLibListData> CREATOR = new C11545a();
    private List<ClassTask> data;
    private String msg;
    private boolean openChatView;
    private int pageSize;
    private int result;
    private int startTime;
    private int totalPage;
    private int totalResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.MissionLibListData$a */
    public class C11545a implements Parcelable.Creator<MissionLibListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MissionLibListData createFromParcel(Parcel source) {
            return new MissionLibListData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MissionLibListData[] newArray(int size) {
            return new MissionLibListData[size];
        }
    }

    public MissionLibListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MissionLibListData(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.totalResult = in2.readInt();
        this.totalPage = in2.readInt();
        this.openChatView = in2.readByte() != 0;
        this.pageSize = in2.readInt();
        this.startTime = in2.readInt();
        this.data = in2.createTypedArrayList(ClassTask.CREATOR);
    }

    public List<ClassTask> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getResult() {
        return this.result;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public int getTotalResult() {
        return this.totalResult;
    }

    public boolean isOpenChatView() {
        return this.openChatView;
    }

    public void setData(List<ClassTask> data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOpenChatView(boolean openChatView) {
        this.openChatView = openChatView;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    public void setTotalPage(int totalPage) {
        this.totalPage = totalPage;
    }

    public void setTotalResult(int totalResult) {
        this.totalResult = totalResult;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeString(this.msg);
        parcel.writeInt(this.totalResult);
        parcel.writeInt(this.totalPage);
        parcel.writeByte(this.openChatView ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.pageSize);
        parcel.writeInt(this.startTime);
        parcel.writeTypedList(this.data);
    }
}
