package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.android.log.C6335d;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatMessageBody implements Parcelable {
    public static final Parcelable.Creator<ChatMessageBody> CREATOR = new C8569a();
    private EMMessageBody messageBody;
    private String textMixings;
    private EMMessage.Type type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatMessageBody$a */
    public class C8569a implements Parcelable.Creator<ChatMessageBody> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatMessageBody createFromParcel(Parcel source) {
            return new ChatMessageBody(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatMessageBody[] newArray(int size) {
            return new ChatMessageBody[size];
        }
    }

    public ChatMessageBody() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatMessageBody(Parcel in2) {
        try {
            int i11 = in2.readInt();
            this.type = i11 == -1 ? null : EMMessage.Type.values()[i11];
            this.messageBody = (EMMessageBody) in2.readParcelable(EMMessageBody.class.getClassLoader());
            this.textMixings = in2.readString();
        } catch (Throwable th2) {
            C6335d.m22919d().m23008u().mo22909i("ChatMessageBody", "new error = " + th2);
        }
    }

    public EMMessageBody getMessageBody() {
        return this.messageBody;
    }

    public String getTextMixings() {
        return this.textMixings;
    }

    public EMMessage.Type getType() {
        return this.type;
    }

    public void setMessageBody(EMMessageBody messageBody) {
        this.messageBody = messageBody;
    }

    public void setTextMixings(String textMixings) {
        this.textMixings = textMixings;
    }

    public void setType(EMMessage.Type type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        EMMessage.Type type = this.type;
        dest.writeInt(type == null ? -1 : type.ordinal());
        dest.writeParcelable(this.messageBody, flags);
        dest.writeString(this.textMixings);
    }
}
