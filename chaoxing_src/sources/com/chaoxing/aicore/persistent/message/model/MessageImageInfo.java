package com.chaoxing.aicore.persistent.message.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageImageInfo implements Parcelable {
    public static final Parcelable.Creator<MessageImageInfo> CREATOR = new C5808a();
    private int height;
    private String uri;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.model.MessageImageInfo$a */
    public class C5808a implements Parcelable.Creator<MessageImageInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageImageInfo createFromParcel(Parcel in2) {
            return new MessageImageInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageImageInfo[] newArray(int size) {
            return new MessageImageInfo[size];
        }
    }

    public MessageImageInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageImageInfo(Parcel in2) {
        this.uri = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return TextUtils.equals(this.uri, ((MessageImageInfo) o11).uri);
    }

    public int getHeight() {
        return this.height;
    }

    public String getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.uri);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
    }
}
