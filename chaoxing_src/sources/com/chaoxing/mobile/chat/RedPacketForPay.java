package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.model.AttRedPacket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedPacketForPay extends AttRedPacket {
    public static final Parcelable.Creator<RedPacketForPay> CREATOR = new C8557a();
    private long date;
    private String params;
    private String params_sign;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.RedPacketForPay$a */
    public class C8557a implements Parcelable.Creator<RedPacketForPay> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPacketForPay createFromParcel(Parcel source) {
            return new RedPacketForPay(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPacketForPay[] newArray(int size) {
            return new RedPacketForPay[size];
        }
    }

    public RedPacketForPay() {
    }

    @Override // com.chaoxing.mobile.attachment.model.AttRedPacket, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedPacketForPay(Parcel in2) {
        super(in2);
        this.date = in2.readLong();
        this.params = in2.readString();
        this.params_sign = in2.readString();
    }

    public long getDate() {
        return this.date;
    }

    public String getParams() {
        return this.params;
    }

    public String getParams_sign() {
        return this.params_sign;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public void setParams(String params) {
        this.params = params;
    }

    public void setParams_sign(String params_sign) {
        this.params_sign = params_sign;
    }

    @Override // com.chaoxing.mobile.attachment.model.AttRedPacket, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeLong(this.date);
        dest.writeString(this.params);
        dest.writeString(this.params_sign);
    }
}
