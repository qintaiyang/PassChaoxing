package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskData implements Parcelable {
    public static final Parcelable.Creator<ClassTaskData> CREATOR = new C12231a();
    private DataBean data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataBean implements Parcelable {
        public static final Parcelable.Creator<DataBean> CREATOR = new C12230a();
        private List<ClassPPT> list;
        private int page;
        private int pageSize;
        private int totalCount;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ClassTaskData$DataBean$a */
        public class C12230a implements Parcelable.Creator<DataBean> {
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
            this.pageSize = in2.readInt();
            this.page = in2.readInt();
            this.totalCount = in2.readInt();
            ArrayList arrayList = new ArrayList();
            this.list = arrayList;
            in2.readList(arrayList, ClassTask.class.getClassLoader());
        }

        public List<ClassPPT> getList() {
            return this.list;
        }

        public int getPage() {
            return this.page;
        }

        public int getPageSize() {
            return this.pageSize;
        }

        public int getTotalCount() {
            return this.totalCount;
        }

        public void setList(List<ClassPPT> list) {
            this.list = list;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public void setPageSize(int pageSize) {
            this.pageSize = pageSize;
        }

        public void setTotalCount(int totalCount) {
            this.totalCount = totalCount;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.pageSize);
            dest.writeInt(this.page);
            dest.writeInt(this.totalCount);
            dest.writeList(this.list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ClassTaskData$a */
    public class C12231a implements Parcelable.Creator<ClassTaskData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassTaskData createFromParcel(Parcel source) {
            return new ClassTaskData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassTaskData[] newArray(int size) {
            return new ClassTaskData[size];
        }
    }

    public ClassTaskData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassTaskData(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = (DataBean) in2.readParcelable(DataBean.class.getClassLoader());
        this.errorMsg = in2.readString();
    }

    public DataBean getData() {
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

    public void setData(DataBean data) {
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
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.errorMsg);
    }
}
