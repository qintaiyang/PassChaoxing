package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseMoocResponse implements Parcelable {
    public static final Parcelable.Creator<CourseMoocResponse> CREATOR = new C11525a();
    private DataBean data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataBean implements Parcelable {
        public static final Parcelable.Creator<DataBean> CREATOR = new C11524a();
        private int checked;
        private int openStatus;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.CourseMoocResponse$DataBean$a */
        public class C11524a implements Parcelable.Creator<DataBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DataBean createFromParcel(Parcel source) {
                return new DataBean(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        }

        public DataBean() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DataBean(Parcel in2) {
            this.openStatus = in2.readInt();
            this.checked = in2.readInt();
        }

        public int getChecked() {
            return this.checked;
        }

        public int getOpenStatus() {
            return this.openStatus;
        }

        public void setChecked(int checked) {
            this.checked = checked;
        }

        public void setOpenStatus(int openStatus) {
            this.openStatus = openStatus;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.openStatus);
            dest.writeInt(this.checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CourseMoocResponse$a */
    public class C11525a implements Parcelable.Creator<CourseMoocResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseMoocResponse createFromParcel(Parcel source) {
            return new CourseMoocResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseMoocResponse[] newArray(int size) {
            return new CourseMoocResponse[size];
        }
    }

    public CourseMoocResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseMoocResponse(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = (DataBean) in2.readParcelable(DataBean.class.getClassLoader());
    }

    public DataBean getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(DataBean data) {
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
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeParcelable(this.data, flags);
    }
}
