package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RemindBean implements Parcelable {
    public static final Parcelable.Creator<RemindBean> CREATOR = new C8294a();
    public Long creatTime;
    public Long happenTime;

    /* renamed from: id */
    public int f27086id;
    public int isRead;
    public List<AttImage> localImgs;
    public int needNoti;
    public String noteJsonString;
    public String remindContent;
    public Long remindTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.RemindBean$a */
    public class C8294a implements Parcelable.Creator<RemindBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemindBean createFromParcel(Parcel parcel) {
            return new RemindBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RemindBean[] newArray(int i11) {
            return new RemindBean[i11];
        }
    }

    public RemindBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RemindBean(int i11, Long l11, Long l12, Long l13, String str, int i12) {
        this.f27086id = i11;
        this.isRead = i12;
        this.creatTime = l11;
        this.happenTime = l12;
        this.remindTime = l13;
        this.remindContent = str;
    }

    public Long getCreatTime() {
        return this.creatTime;
    }

    public Long getHappenTime() {
        return this.happenTime;
    }

    public int getId() {
        return this.f27086id;
    }

    public int getIsRead() {
        return this.isRead;
    }

    public List<AttImage> getLocalImgs() {
        return this.localImgs;
    }

    public int getNeedNoti() {
        return this.needNoti;
    }

    public String getNoteJsonString() {
        return this.noteJsonString;
    }

    public String getRemindContent() {
        return this.remindContent;
    }

    public Long getRemindTime() {
        return this.remindTime;
    }

    public void setCreatTime(Long l11) {
        this.creatTime = l11;
    }

    public void setHappenTime(Long l11) {
        this.happenTime = l11;
    }

    public void setId(int i11) {
        this.f27086id = i11;
    }

    public void setIsRead(int i11) {
        this.isRead = i11;
    }

    public void setLocalImgs(List<AttImage> list) {
        this.localImgs = list;
    }

    public void setNeedNoti(int i11) {
        this.needNoti = i11;
    }

    public void setNoteJsonString(String str) {
        this.noteJsonString = str;
    }

    public void setRemindContent(String str) {
        this.remindContent = str;
    }

    public void setRemindTime(Long l11) {
        this.remindTime = l11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f27086id);
        parcel.writeValue(this.creatTime);
        parcel.writeValue(this.happenTime);
        parcel.writeValue(this.remindTime);
        parcel.writeString(this.remindContent);
        parcel.writeInt(this.isRead);
        parcel.writeString(this.noteJsonString);
        parcel.writeInt(this.needNoti);
        parcel.writeTypedList(this.localImgs);
    }

    public RemindBean(Parcel parcel) {
        this.f27086id = parcel.readInt();
        this.creatTime = (Long) parcel.readValue(Long.class.getClassLoader());
        this.happenTime = (Long) parcel.readValue(Long.class.getClassLoader());
        this.remindTime = (Long) parcel.readValue(Long.class.getClassLoader());
        this.remindContent = parcel.readString();
        this.isRead = parcel.readInt();
        this.noteJsonString = parcel.readString();
        this.needNoti = parcel.readInt();
        this.localImgs = parcel.createTypedArrayList(AttImage.CREATOR);
    }
}
