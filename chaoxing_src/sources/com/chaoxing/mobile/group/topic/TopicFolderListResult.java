package com.chaoxing.mobile.group.topic;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicFolder;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderListResult implements Parcelable {
    public static final Parcelable.Creator<TopicFolderListResult> CREATOR = new C14393a();
    private List<TopicFolder> data;
    private String errorMsg;
    private String message;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderListResult$a */
    public class C14393a implements Parcelable.Creator<TopicFolderListResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicFolderListResult createFromParcel(Parcel in2) {
            return new TopicFolderListResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicFolderListResult[] newArray(int size) {
            return new TopicFolderListResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TopicFolder> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.message;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<TopicFolder> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.message = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeTypedList(this.data);
        dest.writeString(this.message);
        dest.writeString(this.errorMsg);
    }

    public TopicFolderListResult(Parcel in2) {
        this.result = in2.readInt();
        this.data = in2.createTypedArrayList(TopicFolder.CREATOR);
        this.message = in2.readString();
        this.errorMsg = in2.readString();
    }
}
