package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ThreadLog implements Parcelable {
    public static final Parcelable.Creator<ThreadLog> CREATOR = new C17323a();
    private long createTime;

    /* renamed from: id */
    private String f61855id;
    private String msg;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.ThreadLog$a */
    public class C17323a implements Parcelable.Creator<ThreadLog> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThreadLog createFromParcel(Parcel source) {
            return new ThreadLog(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThreadLog[] newArray(int size) {
            return new ThreadLog[size];
        }
    }

    public ThreadLog() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ThreadLog(Parcel in2) {
        this.f61855id = in2.readString();
        this.msg = in2.readString();
        this.createTime = in2.readLong();
        this.puid = in2.readString();
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getId() {
        return this.f61855id;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setId(String id2) {
        this.f61855id = id2;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public String toString() {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.createTime));
        return "recordTime:" + str + "   puid:" + this.puid + "\nmsg:" + this.msg + "\nend:" + str + "\n";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f61855id);
        dest.writeString(this.msg);
        dest.writeLong(this.createTime);
        dest.writeString(this.puid);
    }
}
