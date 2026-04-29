package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttShareTeacherScreen implements Parcelable {
    public static final Parcelable.Creator<AttShareTeacherScreen> CREATOR = new C8326a();
    private String cmd;
    private AttShareTeacherScreenData data;
    private String logo;
    private long startTime;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttShareTeacherScreen$a */
    public class C8326a implements Parcelable.Creator<AttShareTeacherScreen> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttShareTeacherScreen createFromParcel(Parcel parcel) {
            return new AttShareTeacherScreen(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttShareTeacherScreen[] newArray(int i11) {
            return new AttShareTeacherScreen[i11];
        }
    }

    public AttShareTeacherScreen() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttShareTeacherScreen(Parcel parcel) {
        this.title = parcel.readString();
        this.logo = parcel.readString();
        this.cmd = parcel.readString();
        this.startTime = parcel.readLong();
        this.data = (AttShareTeacherScreenData) parcel.readParcelable(AttShareTeacherScreenData.class.getClassLoader());
    }

    public String getCmd() {
        return this.cmd;
    }

    public AttShareTeacherScreenData getData() {
        return this.data;
    }

    public String getLogo() {
        return this.logo;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setData(AttShareTeacherScreenData attShareTeacherScreenData) {
        this.data = attShareTeacherScreenData;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setStartTime(long j11) {
        this.startTime = j11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.logo);
        parcel.writeString(this.cmd);
        parcel.writeLong(this.startTime);
        parcel.writeParcelable(this.data, i11);
    }
}
