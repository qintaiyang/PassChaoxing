package com.chaoxing.mobile.group.p230ui;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UnReadResult implements Parcelable {
    public static final Parcelable.Creator<UnReadResult> CREATOR = new C15756a();
    private String data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UnReadResult$a */
    public class C15756a implements Parcelable.Creator<UnReadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnReadResult createFromParcel(Parcel in2) {
            return new UnReadResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnReadResult[] newArray(int size) {
            return new UnReadResult[size];
        }
    }

    public UnReadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnReadResult(Parcel in2) {
        this.result = in2.readInt();
        this.data = in2.readString();
        this.msg = in2.readString();
    }

    public String getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(String data) {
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
        dest.writeString(this.data);
        dest.writeString(this.msg);
    }
}
