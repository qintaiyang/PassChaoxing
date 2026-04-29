package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReadResult implements Parcelable {
    public static final Parcelable.Creator<NoticeReadResult> CREATOR = new C19039a();
    private int count_read;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeReadResult$a */
    public class C19039a implements Parcelable.Creator<NoticeReadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeReadResult createFromParcel(Parcel source) {
            return new NoticeReadResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeReadResult[] newArray(int size) {
            return new NoticeReadResult[size];
        }
    }

    public NoticeReadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeReadResult(Parcel in2) {
        this.count_read = in2.readInt();
    }

    public int getCount_read() {
        return this.count_read;
    }

    public void setCount_read(int count_read) {
        this.count_read = count_read;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count_read);
    }
}
