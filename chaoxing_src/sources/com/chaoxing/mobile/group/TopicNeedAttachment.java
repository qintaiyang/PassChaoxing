package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicNeedAttachment implements Parcelable {
    public static final Parcelable.Creator<TopicNeedAttachment> CREATOR = new C13637a();
    private boolean audio;
    private boolean file;
    private boolean pic;
    private boolean video;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicNeedAttachment$a */
    public class C13637a implements Parcelable.Creator<TopicNeedAttachment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicNeedAttachment createFromParcel(Parcel source) {
            return new TopicNeedAttachment(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicNeedAttachment[] newArray(int size) {
            return new TopicNeedAttachment[size];
        }
    }

    public TopicNeedAttachment() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicNeedAttachment(Parcel source) {
        this.file = source.readByte() != 0;
        this.audio = source.readByte() != 0;
        this.pic = source.readByte() != 0;
        this.video = source.readByte() != 0;
    }

    public boolean getAudio() {
        return this.audio;
    }

    public boolean getFile() {
        return this.file;
    }

    public boolean getPic() {
        return this.pic;
    }

    public boolean getVideo() {
        return this.video;
    }

    public void setAudio(boolean audio) {
        this.audio = audio;
    }

    public void setFile(boolean file) {
        this.file = file;
    }

    public void setPic(boolean pic) {
        this.pic = pic;
    }

    public void setVideo(boolean video) {
        this.video = video;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.file ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.audio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.pic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.video ? (byte) 1 : (byte) 0);
    }
}
