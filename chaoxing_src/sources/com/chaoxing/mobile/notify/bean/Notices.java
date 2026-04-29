package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.notify.NoticeInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Notices implements Parcelable {
    public static final Parcelable.Creator<Notices> CREATOR = new C19048a();
    private int lastGetId;
    private List<NoticeInfo> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.Notices$a */
    public class C19048a implements Parcelable.Creator<Notices> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Notices createFromParcel(Parcel source) {
            return new Notices(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Notices[] newArray(int size) {
            return new Notices[size];
        }
    }

    public Notices() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Notices(Parcel in2) {
        this.lastGetId = in2.readInt();
        this.list = in2.createTypedArrayList(NoticeInfo.CREATOR);
    }

    public int getLastGetId() {
        return this.lastGetId;
    }

    public List<NoticeInfo> getList() {
        return this.list;
    }

    public void setLastGetId(int lastGetId) {
        this.lastGetId = lastGetId;
    }

    public void setList(List<NoticeInfo> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastGetId);
        dest.writeTypedList(this.list);
    }
}
