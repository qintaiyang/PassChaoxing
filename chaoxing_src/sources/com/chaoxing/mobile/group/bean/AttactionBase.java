package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AttactionBase implements Parcelable {
    public static final Parcelable.Creator<AttactionBase> CREATOR = new C13677a();
    private List<AttactionItem> data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.AttactionBase$a */
    public class C13677a implements Parcelable.Creator<AttactionBase> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttactionBase createFromParcel(Parcel in2) {
            return new AttactionBase(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttactionBase[] newArray(int size) {
            return new AttactionBase[size];
        }
    }

    public AttactionBase() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttactionBase(Parcel in2) {
        this.data = in2.createTypedArrayList(AttactionItem.CREATOR);
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
    }

    public List<AttactionItem> getData() {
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

    public void setData(List<AttactionItem> data) {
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
        dest.writeTypedList(this.data);
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
    }
}
