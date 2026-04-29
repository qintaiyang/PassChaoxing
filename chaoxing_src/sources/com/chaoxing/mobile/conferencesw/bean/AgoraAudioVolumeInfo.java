package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AgoraAudioVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<AgoraAudioVolumeInfo> CREATOR = new C11244a();
    public int uid;
    public long updateTime;
    public int volume;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.AgoraAudioVolumeInfo$a */
    public class C11244a implements Parcelable.Creator<AgoraAudioVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AgoraAudioVolumeInfo createFromParcel(Parcel in2) {
            return new AgoraAudioVolumeInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AgoraAudioVolumeInfo[] newArray(int size) {
            return new AgoraAudioVolumeInfo[size];
        }
    }

    public AgoraAudioVolumeInfo(int uid, int volume, long updateTime) {
        this.uid = uid;
        this.volume = volume;
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        return o11 != null && getClass() == o11.getClass() && this.uid == ((AgoraAudioVolumeInfo) o11).uid;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.uid));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.uid);
        dest.writeInt(this.volume);
        dest.writeLong(this.updateTime);
    }

    public AgoraAudioVolumeInfo(Parcel in2) {
        this.uid = in2.readInt();
        this.volume = in2.readInt();
        this.updateTime = in2.readLong();
    }
}
