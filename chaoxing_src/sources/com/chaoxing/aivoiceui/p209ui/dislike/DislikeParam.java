package com.chaoxing.aivoiceui.p209ui.dislike;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DislikeParam implements Parcelable {
    public static final Parcelable.Creator<DislikeParam> CREATOR = new C6110a();
    public int agent;
    public String appId;
    public String clazzId;
    public String content;
    public String conversationId;
    public String courseId;
    public String messageId;
    public String robotId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.dislike.DislikeParam$a */
    public class C6110a implements Parcelable.Creator<DislikeParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DislikeParam createFromParcel(Parcel parcel) {
            return new DislikeParam(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DislikeParam[] newArray(int i11) {
            return new DislikeParam[i11];
        }
    }

    public DislikeParam() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DislikeParam(Parcel parcel) {
        this.appId = parcel.readString();
        this.robotId = parcel.readString();
        this.messageId = parcel.readString();
        this.conversationId = parcel.readString();
        this.courseId = parcel.readString();
        this.clazzId = parcel.readString();
        this.agent = parcel.readInt();
        this.content = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.appId);
        parcel.writeString(this.robotId);
        parcel.writeString(this.messageId);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.courseId);
        parcel.writeString(this.clazzId);
        parcel.writeInt(this.agent);
        parcel.writeString(this.content);
    }
}
