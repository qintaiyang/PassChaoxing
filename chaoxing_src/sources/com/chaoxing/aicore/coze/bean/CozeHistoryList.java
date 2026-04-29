package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeHistoryList implements Parcelable {
    public static final Parcelable.Creator<CozeHistoryList> CREATOR = new C5696a();
    private boolean hasOther;
    private List<CozeHistory> list;
    private int page;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeHistoryList$a */
    public class C5696a implements Parcelable.Creator<CozeHistoryList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeHistoryList createFromParcel(Parcel in2) {
            return new CozeHistoryList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeHistoryList[] newArray(int size) {
            return new CozeHistoryList[size];
        }
    }

    public CozeHistoryList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeHistoryList(Parcel in2) {
        this.hasOther = in2.readByte() != 0;
        this.page = in2.readInt();
        this.list = in2.createTypedArrayList(CozeHistory.CREATOR);
    }

    public List<CozeHistory> getList() {
        return this.list;
    }

    public int getPage() {
        return this.page;
    }

    public boolean isHasOther() {
        return this.hasOther;
    }

    public void setHasOther(boolean hasOther) {
        this.hasOther = hasOther;
    }

    public void setList(List<CozeHistory> list) {
        this.list = list;
    }

    public void setPage(int page) {
        this.page = page;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeByte(this.hasOther ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.page);
        parcel.writeTypedList(this.list);
    }
}
