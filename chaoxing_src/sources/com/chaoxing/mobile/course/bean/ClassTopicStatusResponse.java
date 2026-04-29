package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTopicStatusResponse implements Parcelable {
    public static final Parcelable.Creator<ClassTopicStatusResponse> CREATOR = new C11519a();
    private DataBean data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataBean implements Parcelable {
        public static final Parcelable.Creator<DataBean> CREATOR = new C11518a();
        private String activeId;
        private String groupId;
        private int status;
        private String topicId;
        private String uuid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.ClassTopicStatusResponse$DataBean$a */
        public class C11518a implements Parcelable.Creator<DataBean> {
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
            this.topicId = in2.readString();
            this.groupId = in2.readString();
            this.activeId = in2.readString();
            this.uuid = in2.readString();
            this.status = in2.readInt();
        }

        public String getActiveId() {
            return this.activeId;
        }

        public String getGroupId() {
            return this.groupId;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTopicId() {
            return this.topicId;
        }

        public String getUuid() {
            return this.uuid;
        }

        public void setActiveId(String activeId) {
            this.activeId = activeId;
        }

        public void setGroupId(String groupId) {
            this.groupId = groupId;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public void setTopicId(String topicId) {
            this.topicId = topicId;
        }

        public void setUuid(String uuid) {
            this.uuid = uuid;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.topicId);
            dest.writeString(this.groupId);
            dest.writeString(this.activeId);
            dest.writeString(this.uuid);
            dest.writeInt(this.status);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.ClassTopicStatusResponse$a */
    public class C11519a implements Parcelable.Creator<ClassTopicStatusResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassTopicStatusResponse createFromParcel(Parcel source) {
            return new ClassTopicStatusResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassTopicStatusResponse[] newArray(int size) {
            return new ClassTopicStatusResponse[size];
        }
    }

    public ClassTopicStatusResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassTopicStatusResponse(Parcel in2) {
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
