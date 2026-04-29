package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMACustomMessageBody;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMCustomMessageBody extends EMMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMCustomMessageBody> CREATOR = new Parcelable.Creator<EMCustomMessageBody>() { // from class: com.hyphenate.chat.EMCustomMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMCustomMessageBody createFromParcel(Parcel parcel) {
            return new EMCustomMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMCustomMessageBody[] newArray(int i11) {
            return new EMCustomMessageBody[i11];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMACustomMessageBody] */
    public EMCustomMessageBody(String str) {
        this.emaObject = new EMACustomMessageBody(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String event() {
        return ((EMACustomMessageBody) this.emaObject).event();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, String> getParams() {
        return ((EMACustomMessageBody) this.emaObject).params();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEvent(String str) {
        ((EMACustomMessageBody) this.emaObject).setEvent(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setParams(Map<String, String> map) {
        ((EMACustomMessageBody) this.emaObject).setParams(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(((EMACustomMessageBody) this.emaObject).event());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMCustomMessageBody(EMACustomMessageBody eMACustomMessageBody) {
        this.emaObject = eMACustomMessageBody;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMACustomMessageBody] */
    private EMCustomMessageBody(Parcel parcel) {
        this.emaObject = new EMACustomMessageBody(parcel.readString());
    }
}
