package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TListDraft implements Parcelable {
    public static final Parcelable.Creator<TListDraft> CREATOR = new C19059a();
    private int lastPage;
    private String lastValue;
    private List<NoticeDraft> list;
    private long sTagTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.TListDraft$a */
    public class C19059a implements Parcelable.Creator<TListDraft> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TListDraft createFromParcel(Parcel in2) {
            return new TListDraft(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TListDraft[] newArray(int size) {
            return new TListDraft[size];
        }
    }

    public TListDraft(Parcel in2) {
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
        this.list = in2.createTypedArrayList(NoticeDraft.CREATOR);
        this.sTagTime = in2.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public List<NoticeDraft> getList() {
        return this.list;
    }

    public long getsTagTime() {
        return this.sTagTime;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<NoticeDraft> list) {
        this.list = list;
    }

    public void setsTagTime(long sTagTime) {
        this.sTagTime = sTagTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastPage);
        dest.writeString(this.lastValue);
        dest.writeTypedList(this.list);
        dest.writeLong(this.sTagTime);
    }

    public TListDraft() {
    }
}
