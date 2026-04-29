package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.RemindBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttRemind implements Parcelable {
    public static final Parcelable.Creator<AttRemind> CREATOR = new C8323a();
    private long creatTime;
    private long happenTime;
    private RemindBean remindBean;
    private String remindContent;
    private int remindId;
    private long remindTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttRemind$a */
    public class C8323a implements Parcelable.Creator<AttRemind> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttRemind createFromParcel(Parcel parcel) {
            return new AttRemind(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttRemind[] newArray(int i11) {
            return new AttRemind[i11];
        }
    }

    public AttRemind() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttRemind(Parcel parcel) {
        this.happenTime = parcel.readLong();
        this.remindContent = parcel.readString();
        this.remindId = parcel.readInt();
        this.remindBean = (RemindBean) parcel.readParcelable(RemindBean.class.getClassLoader());
        this.creatTime = parcel.readLong();
        this.remindTime = parcel.readLong();
    }

    public long getCreatTime() {
        return this.creatTime;
    }

    public long getHappenTime() {
        return this.happenTime;
    }

    public RemindBean getRemindBean() {
        return this.remindBean;
    }

    public String getRemindContent() {
        return this.remindContent;
    }

    public int getRemindId() {
        return this.remindId;
    }

    public long getRemindTime() {
        return this.remindTime;
    }

    public void setCreatTime(long j11) {
        this.creatTime = j11;
    }

    public void setHappenTime(long j11) {
        this.happenTime = j11;
    }

    public void setRemindBean(RemindBean remindBean) {
        this.remindBean = remindBean;
    }

    public void setRemindContent(String str) {
        this.remindContent = str;
    }

    public void setRemindId(int i11) {
        this.remindId = i11;
    }

    public void setRemindTime(long j11) {
        this.remindTime = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.happenTime);
        parcel.writeString(this.remindContent);
        parcel.writeInt(this.remindId);
        parcel.writeParcelable(this.remindBean, i11);
        parcel.writeLong(this.creatTime);
        parcel.writeLong(this.remindTime);
    }
}
