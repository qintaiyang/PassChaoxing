package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class DanmakuModel implements Parcelable {
    public static final Parcelable.Creator<DanmakuModel> CREATOR = new C16386a();
    private CharSequence message;
    private String messageId;
    private String sendUid;
    private long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.DanmakuModel$a */
    public class C16386a implements Parcelable.Creator<DanmakuModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DanmakuModel createFromParcel(Parcel source) {
            return new DanmakuModel(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DanmakuModel[] newArray(int size) {
            return new DanmakuModel[size];
        }
    }

    public DanmakuModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DanmakuModel(Parcel in2) {
        this.time = in2.readLong();
        this.message = in2.readString();
        this.messageId = in2.readString();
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

    public long getTime() {
        return this.time;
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

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.time);
        CharSequence charSequence = this.message;
        dest.writeString(charSequence == null ? "" : charSequence.toString());
        dest.writeString(this.messageId);
        dest.writeString(this.sendUid);
    }
}
