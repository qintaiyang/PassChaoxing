package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PushLabelActionParm implements Parcelable {
    public static final Parcelable.Creator<PushLabelActionParm> CREATOR = new C17208a();
    public String account;
    public int clientSource;
    public List<ServerLabelData> labels;
    public String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.PushLabelActionParm$a */
    public class C17208a implements Parcelable.Creator<PushLabelActionParm> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PushLabelActionParm createFromParcel(Parcel source) {
            return new PushLabelActionParm(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PushLabelActionParm[] newArray(int size) {
            return new PushLabelActionParm[size];
        }
    }

    public PushLabelActionParm() {
        this.clientSource = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccount() {
        return this.account;
    }

    public int getClientSource() {
        return this.clientSource;
    }

    public List<ServerLabelData> getLabels() {
        return this.labels;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setClientSource(int clientSource) {
        this.clientSource = clientSource;
    }

    public void setLabels(List<ServerLabelData> labels) {
        this.labels = labels;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.account);
        dest.writeString(this.puid);
        dest.writeInt(this.clientSource);
        dest.writeTypedList(this.labels);
    }

    public PushLabelActionParm(Parcel in2) {
        this.clientSource = 0;
        this.account = in2.readString();
        this.puid = in2.readString();
        this.clientSource = in2.readInt();
        this.labels = in2.createTypedArrayList(ServerLabelData.CREATOR);
    }

    public void readFromParcel(Parcel source) {
        this.account = source.readString();
        this.puid = source.readString();
        this.clientSource = source.readInt();
        this.labels = source.createTypedArrayList(ServerLabelData.CREATOR);
    }
}
