package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedPacketPayStatusInfo implements Parcelable {
    public static final Parcelable.Creator<RedPacketPayStatusInfo> CREATOR = new C8558a();
    private int payStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.RedPacketPayStatusInfo$a */
    public class C8558a implements Parcelable.Creator<RedPacketPayStatusInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPacketPayStatusInfo createFromParcel(Parcel source) {
            return new RedPacketPayStatusInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPacketPayStatusInfo[] newArray(int size) {
            return new RedPacketPayStatusInfo[size];
        }
    }

    public RedPacketPayStatusInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedPacketPayStatusInfo(Parcel in2) {
        this.payStatus = in2.readInt();
    }

    public int getPayStatus() {
        return this.payStatus;
    }

    public void setPayStatus(int payStatus) {
        this.payStatus = payStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.payStatus);
    }
}
