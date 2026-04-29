package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DataChatRecord implements Parcelable {
    public static final Parcelable.Creator<DataChatRecord> CREATOR = new C8577a();
    private String errorMsg;
    private long lastTime;
    private ArrayList<ChatRecord> list;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.DataChatRecord$a */
    public class C8577a implements Parcelable.Creator<DataChatRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataChatRecord createFromParcel(Parcel source) {
            return new DataChatRecord(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DataChatRecord[] newArray(int size) {
            return new DataChatRecord[size];
        }
    }

    public DataChatRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DataChatRecord(Parcel in2) {
        this.result = in2.readInt();
        this.list = in2.createTypedArrayList(ChatRecord.CREATOR);
        this.lastTime = in2.readLong();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getLastTime() {
        return this.lastTime;
    }

    public ArrayList<ChatRecord> getList() {
        return this.list;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setLastTime(long lastTime) {
        this.lastTime = lastTime;
    }

    public void setList(ArrayList<ChatRecord> list) {
        this.list = list;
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
        dest.writeTypedList(this.list);
        dest.writeLong(this.lastTime);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
    }
}
