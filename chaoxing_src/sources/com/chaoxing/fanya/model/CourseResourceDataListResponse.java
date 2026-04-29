package com.chaoxing.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseResourceDataListResponse implements Parcelable {
    public static final Parcelable.Creator<CourseResourceDataListResponse> CREATOR = new C7431a();
    private String _from_;
    private int count;
    private List<Resource> data;
    private int loadMore;
    private String msg;
    private int result;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.model.CourseResourceDataListResponse$a */
    public class C7431a implements Parcelable.Creator<CourseResourceDataListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse createFromParcel(Parcel source) {
            return new CourseResourceDataListResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse[] newArray(int size) {
            return new CourseResourceDataListResponse[size];
        }
    }

    public CourseResourceDataListResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseResourceDataListResponse(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.count = in2.readInt();
        this._from_ = in2.readString();
        this.status = in2.readByte() != 0;
        this.data = in2.createTypedArrayList(Resource.CREATOR);
        this.loadMore = in2.readInt();
    }

    public int getCount() {
        return this.count;
    }

    public List<Resource> getData() {
        return this.data;
    }

    public int getLoadMore() {
        return this.loadMore;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public String get_from_() {
        return this._from_;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setData(List<Resource> data) {
        this.data = data;
    }

    public void setLoadMore(int loadMore) {
        this.loadMore = loadMore;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void set_from_(String _from_) {
        this._from_ = _from_;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeString(this.msg);
        parcel.writeInt(this.count);
        parcel.writeString(this._from_);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.data);
        parcel.writeInt(this.loadMore);
    }
}
