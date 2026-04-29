package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.DepartmentEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DepartmentResponse implements Parcelable {
    public static final Parcelable.Creator<DepartmentResponse> CREATOR = new C19842a();
    private DepartmentEntity data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.DepartmentResponse$a */
    public class C19842a implements Parcelable.Creator<DepartmentResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DepartmentResponse createFromParcel(Parcel in2) {
            return new DepartmentResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DepartmentResponse[] newArray(int size) {
            return new DepartmentResponse[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DepartmentEntity getData() {
        if (this.data == null) {
            this.data = new DepartmentEntity();
        }
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(DepartmentEntity data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msg);
        dest.writeInt(this.result);
        dest.writeParcelable(this.data, flags);
    }

    public DepartmentResponse(Parcel in2) {
        this.msg = in2.readString();
        this.result = in2.readInt();
        this.data = (DepartmentEntity) in2.readParcelable(DepartmentEntity.class.getClassLoader());
    }
}
