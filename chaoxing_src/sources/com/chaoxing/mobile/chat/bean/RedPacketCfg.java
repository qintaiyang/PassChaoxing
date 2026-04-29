package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedPacketCfg implements Parcelable {
    public static final Parcelable.Creator<RedPacketCfg> CREATOR = new C8605a();
    private int fee;
    private String formartFee;
    private String formartPrizeFee;
    private String payMent;
    private int permission;
    private int prizeFee;
    private int showPrize;
    private int size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.RedPacketCfg$a */
    public class C8605a implements Parcelable.Creator<RedPacketCfg> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPacketCfg createFromParcel(Parcel source) {
            return new RedPacketCfg(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPacketCfg[] newArray(int size) {
            return new RedPacketCfg[size];
        }
    }

    public RedPacketCfg() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedPacketCfg(Parcel in2) {
        this.fee = in2.readInt();
        this.size = in2.readInt();
        this.formartFee = in2.readString();
        this.formartPrizeFee = in2.readString();
        this.showPrize = in2.readInt();
        this.prizeFee = in2.readInt();
        this.permission = in2.readInt();
        this.payMent = in2.readString();
    }

    public int getFee() {
        return this.fee;
    }

    public String getFormartFee() {
        return this.formartFee;
    }

    public String getFormartPrizeFee() {
        return this.formartPrizeFee;
    }

    public String getPayMent() {
        return this.payMent;
    }

    public int getPermission() {
        return this.permission;
    }

    public int getPrizeFee() {
        return this.prizeFee;
    }

    public int getShowPrize() {
        return this.showPrize;
    }

    public int getSize() {
        return this.size;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }

    public void setFormartFee(String formartFee) {
        this.formartFee = formartFee;
    }

    public void setFormartPrizeFee(String formartPrizeFee) {
        this.formartPrizeFee = formartPrizeFee;
    }

    public void setPayMent(String payMent) {
        this.payMent = payMent;
    }

    public void setPermission(int permission) {
        this.permission = permission;
    }

    public void setPrizeFee(int prizeFee) {
        this.prizeFee = prizeFee;
    }

    public void setShowPrize(int showPrize) {
        this.showPrize = showPrize;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fee);
        dest.writeInt(this.size);
        dest.writeString(this.formartFee);
        dest.writeString(this.formartPrizeFee);
        dest.writeInt(this.showPrize);
        dest.writeInt(this.prizeFee);
        dest.writeInt(this.permission);
        dest.writeString(this.payMent);
    }
}
