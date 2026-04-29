package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ForceOprationMsgEvent implements Parcelable {
    public static final Parcelable.Creator<ForceOprationMsgEvent> CREATOR = new C22850a();
    private int eventType;
    private String message;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ForceOprationMsgEvent$a */
    public class C22850a implements Parcelable.Creator<ForceOprationMsgEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForceOprationMsgEvent createFromParcel(Parcel in2) {
            return new ForceOprationMsgEvent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForceOprationMsgEvent[] newArray(int size) {
            return new ForceOprationMsgEvent[size];
        }
    }

    public ForceOprationMsgEvent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForceOprationMsgEvent(int eventType, String message) {
        this.eventType = eventType;
        this.message = message;
    }

    public int getEventType() {
        return this.eventType;
    }

    public String getMessage() {
        return this.message;
    }

    public void setEventType(int eventType) {
        this.eventType = eventType;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.eventType);
        dest.writeString(this.message);
    }

    public ForceOprationMsgEvent(Parcel in2) {
        this.eventType = in2.readInt();
        this.message = in2.readString();
    }
}
