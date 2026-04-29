package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TShareNoteDataList implements Parcelable {
    public static final Parcelable.Creator<TShareNoteDataList> CREATOR = new C17318a();
    private TShareNoteList data;
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.TShareNoteDataList$a */
    public class C17318a implements Parcelable.Creator<TShareNoteDataList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TShareNoteDataList createFromParcel(Parcel source) {
            return new TShareNoteDataList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TShareNoteDataList[] newArray(int size) {
            return new TShareNoteDataList[size];
        }
    }

    public TShareNoteDataList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TShareNoteDataList(Parcel in2) {
        this.data = (TShareNoteList) in2.readParcelable(TShareNoteList.class.getClassLoader());
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
        this.result = in2.readInt();
    }

    public TShareNoteList getData() {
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

    public void setData(TShareNoteList data) {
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
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
        dest.writeInt(this.result);
    }
}
