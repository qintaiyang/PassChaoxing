package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskGroupResponse implements Parcelable {
    public static final Parcelable.Creator<TaskGroupResponse> CREATOR = new C12257a();
    private List<TaskGroup> data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.TaskGroupResponse$a */
    public class C12257a implements Parcelable.Creator<TaskGroupResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaskGroupResponse createFromParcel(Parcel source) {
            return new TaskGroupResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TaskGroupResponse[] newArray(int size) {
            return new TaskGroupResponse[size];
        }
    }

    public TaskGroupResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaskGroupResponse(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
        this.data = in2.createTypedArrayList(TaskGroup.CREATOR);
    }

    public List<TaskGroup> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<TaskGroup> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
        dest.writeTypedList(this.data);
    }
}
