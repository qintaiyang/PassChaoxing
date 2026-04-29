package com.chaoxing.mobile.group.module;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicOffsetListData<T> implements Parcelable {
    public static final Parcelable.Creator<TopicOffsetListData> CREATOR = new C14194a();
    private TopicOffsetData<T> data;
    private String errorMsg;
    private String jsonData;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.TopicOffsetListData$a */
    public class C14194a implements Parcelable.Creator<TopicOffsetListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicOffsetListData createFromParcel(Parcel in2) {
            return new TopicOffsetListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicOffsetListData[] newArray(int size) {
            return new TopicOffsetListData[size];
        }
    }

    public TopicOffsetListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicOffsetListData(Parcel in2) {
        this.jsonData = in2.readString();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
        this.result = in2.readInt();
    }

    public TopicOffsetData<T> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getJsonData() {
        return this.jsonData;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(TopicOffsetData<T> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.jsonData);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
        dest.writeInt(this.result);
    }
}
