package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMACmdMessageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMCmdMessageBody extends EMMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMCmdMessageBody> CREATOR = new Parcelable.Creator<EMCmdMessageBody>() { // from class: com.hyphenate.chat.EMCmdMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMCmdMessageBody createFromParcel(Parcel parcel) {
            return new EMCmdMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMCmdMessageBody[] newArray(int i11) {
            return new EMCmdMessageBody[i11];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMACmdMessageBody] */
    public EMCmdMessageBody(String str) {
        this.emaObject = new EMACmdMessageBody(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String action() {
        return ((EMACmdMessageBody) this.emaObject).action();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deliverOnlineOnly(boolean z11) {
        ((EMACmdMessageBody) this.emaObject).deliverOnlineOnly(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDeliverOnlineOnly() {
        return ((EMACmdMessageBody) this.emaObject).isDeliverOnlineOnly();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        return "cmd:\"" + ((EMACmdMessageBody) this.emaObject).action() + "\"";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(((EMACmdMessageBody) this.emaObject).action());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMCmdMessageBody(EMACmdMessageBody eMACmdMessageBody) {
        this.emaObject = eMACmdMessageBody;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMACmdMessageBody] */
    private EMCmdMessageBody(Parcel parcel) {
        this.emaObject = new EMACmdMessageBody(parcel.readString());
    }
}
