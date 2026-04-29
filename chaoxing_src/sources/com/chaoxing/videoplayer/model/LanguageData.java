package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LanguageData implements Parcelable {
    public static final Parcelable.Creator<LanguageData> CREATOR = new C24983a();
    private List<LanguageItem> data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.LanguageData$a */
    public class C24983a implements Parcelable.Creator<LanguageData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LanguageData createFromParcel(Parcel in2) {
            return new LanguageData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LanguageData[] newArray(int size) {
            return new LanguageData[size];
        }
    }

    public LanguageData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LanguageData(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = in2.createTypedArrayList(LanguageItem.CREATOR);
    }

    public List<LanguageItem> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<LanguageItem> data) {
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
        dest.writeTypedList(this.data);
    }
}
