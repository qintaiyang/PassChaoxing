package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommonLog implements Parcelable {
    public static final Parcelable.Creator<CommonLog> CREATOR = new C17273a();
    private String mark;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.CommonLog$a */
    public class C17273a implements Parcelable.Creator<CommonLog> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommonLog createFromParcel(Parcel source) {
            return new CommonLog(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonLog[] newArray(int size) {
            return new CommonLog[size];
        }
    }

    public CommonLog() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommonLog(String name, String mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getMark() {
        return this.mark;
    }

    public String getName() {
        return this.name;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.mark);
    }

    public CommonLog(Parcel in2) {
        this.name = in2.readString();
        this.mark = in2.readString();
    }
}
