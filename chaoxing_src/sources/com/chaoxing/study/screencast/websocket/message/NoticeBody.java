package com.chaoxing.study.screencast.websocket.message;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoticeBody implements Parcelable {
    public static final Parcelable.Creator<NoticeBody> CREATOR = new C24806a();
    private WSBody msgBody;
    private int msgType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MsgType {
        TEACH_PLAN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.websocket.message.NoticeBody$a */
    public class C24806a implements Parcelable.Creator<NoticeBody> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeBody createFromParcel(Parcel parcel) {
            return new NoticeBody(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeBody[] newArray(int i11) {
            return new NoticeBody[i11];
        }
    }

    public NoticeBody(int i11, WSBody wSBody) {
        this.msgType = i11;
        this.msgBody = wSBody;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WSBody getMsg() {
        return this.msgBody;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public void setMsg(WSBody wSBody) {
        this.msgBody = wSBody;
    }

    public void setMsgType(int i11) {
        this.msgType = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.msgType);
        parcel.writeSerializable(this.msgBody);
    }

    public NoticeBody(Parcel parcel) {
        this.msgType = parcel.readInt();
        this.msgBody = (WSBody) parcel.readSerializable();
    }
}
