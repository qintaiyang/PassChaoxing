package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReadInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeReadInfo> CREATOR = new C19038a();
    private int count_all;
    private int count_read;

    /* renamed from: id */
    private int f69652id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeReadInfo$a */
    public class C19038a implements Parcelable.Creator<NoticeReadInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeReadInfo createFromParcel(Parcel source) {
            return new NoticeReadInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeReadInfo[] newArray(int size) {
            return new NoticeReadInfo[size];
        }
    }

    public NoticeReadInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeReadInfo(Parcel in2) {
        this.count_all = in2.readInt();
        this.count_read = in2.readInt();
        this.f69652id = in2.readInt();
    }

    public int getCount_all() {
        return this.count_all;
    }

    public int getCount_read() {
        return this.count_read;
    }

    public int getId() {
        return this.f69652id;
    }

    public void setCount_all(int count_all) {
        this.count_all = count_all;
    }

    public void setCount_read(int count_read) {
        this.count_read = count_read;
    }

    public void setId(int id2) {
        this.f69652id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count_all);
        dest.writeInt(this.count_read);
        dest.writeInt(this.f69652id);
    }
}
