package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class KeywordsListInfo implements Parcelable {
    public static final Parcelable.Creator<KeywordsListInfo> CREATOR = new C19030a();
    private List<NoticeFilter> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.KeywordsListInfo$a */
    public class C19030a implements Parcelable.Creator<KeywordsListInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public KeywordsListInfo createFromParcel(Parcel source) {
            return new KeywordsListInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeywordsListInfo[] newArray(int size) {
            return new KeywordsListInfo[size];
        }
    }

    public KeywordsListInfo() {
        this.list = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<NoticeFilter> getList() {
        return this.list;
    }

    public void readFromParcel(Parcel source) {
        this.list = source.createTypedArrayList(NoticeFilter.CREATOR);
    }

    public void setList(List<NoticeFilter> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }

    public KeywordsListInfo(Parcel in2) {
        this.list = new ArrayList();
        this.list = in2.createTypedArrayList(NoticeFilter.CREATOR);
    }
}
