package com.chaoxing.mobile.live.voicelive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DanmakuTagModel implements Parcelable {
    public static final Parcelable.Creator<DanmakuTagModel> CREATOR = new C16713a();
    private CharSequence message;
    private String messageId;
    private String sendUid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.DanmakuTagModel$a */
    public class C16713a implements Parcelable.Creator<DanmakuTagModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DanmakuTagModel createFromParcel(Parcel source) {
            return new DanmakuTagModel(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DanmakuTagModel[] newArray(int size) {
            return new DanmakuTagModel[size];
        }
    }

    public DanmakuTagModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DanmakuTagModel(Parcel in2) {
        this.messageId = in2.readString();
        this.message = in2.readString();
        this.sendUid = in2.readString();
    }

    public CharSequence getMessage() {
        return this.message;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getSendUid() {
        return this.sendUid;
    }

    public void setMessage(CharSequence message) {
        this.message = message;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setSendUid(String sendUid) {
        this.sendUid = sendUid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageId);
        CharSequence charSequence = this.message;
        dest.writeString(charSequence == null ? "" : charSequence.toString());
        dest.writeString(this.sendUid);
    }
}
