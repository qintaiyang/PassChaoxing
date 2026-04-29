package com.chaoxing.android.cxfile.mediastore;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Audio extends Media {
    public static final Parcelable.Creator<Audio> CREATOR = new C6290a();
    private int isAlarm;
    private int isAudiobook;
    private int isMusic;
    private int isNotification;
    private int isPodcast;
    private int isRecording;
    private int isRingtone;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.Audio$a */
    public class C6290a implements Parcelable.Creator<Audio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Audio createFromParcel(Parcel parcel) {
            return new Audio(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Audio[] newArray(int i11) {
            return new Audio[i11];
        }
    }

    public Audio() {
    }

    public Audio(Parcel parcel) {
        super(parcel);
        this.isMusic = parcel.readInt();
        this.isPodcast = parcel.readInt();
        this.isRingtone = parcel.readInt();
        this.isAlarm = parcel.readInt();
        this.isNotification = parcel.readInt();
        this.isAudiobook = parcel.readInt();
        this.isRecording = parcel.readInt();
    }

    public int getIsAlarm() {
        return this.isAlarm;
    }

    public int getIsAudiobook() {
        return this.isAudiobook;
    }

    public int getIsMusic() {
        return this.isMusic;
    }

    public int getIsNotification() {
        return this.isNotification;
    }

    public int getIsPodcast() {
        return this.isPodcast;
    }

    public int getIsRecording() {
        return this.isRecording;
    }

    public int getIsRingtone() {
        return this.isRingtone;
    }

    public void setIsAlarm(int i11) {
        this.isAlarm = i11;
    }

    public void setIsAudiobook(int i11) {
        this.isAudiobook = i11;
    }

    public void setIsMusic(int i11) {
        this.isMusic = i11;
    }

    public void setIsNotification(int i11) {
        this.isNotification = i11;
    }

    public void setIsPodcast(int i11) {
        this.isPodcast = i11;
    }

    public void setIsRecording(int i11) {
        this.isRecording = i11;
    }

    public void setIsRingtone(int i11) {
        this.isRingtone = i11;
    }

    @Override // com.chaoxing.android.cxfile.mediastore.Media, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.isMusic);
        parcel.writeInt(this.isPodcast);
        parcel.writeInt(this.isRingtone);
        parcel.writeInt(this.isAlarm);
        parcel.writeInt(this.isNotification);
        parcel.writeInt(this.isAudiobook);
        parcel.writeInt(this.isRecording);
    }
}
