package com.kbeanie.multipicker.api.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChosenAudio extends ChosenFile {
    public static final Parcelable.Creator<ChosenAudio> CREATOR = new C28191a();
    private long duration;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.kbeanie.multipicker.api.entity.ChosenAudio$a */
    public static class C28191a implements Parcelable.Creator<ChosenAudio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChosenAudio createFromParcel(Parcel parcel) {
            return new ChosenAudio(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChosenAudio[] newArray(int i11) {
            return new ChosenAudio[i11];
        }
    }

    public ChosenAudio() {
    }

    public ChosenAudio(Parcel parcel) {
        super(parcel);
        this.duration = parcel.readLong();
    }

    public long getDuration() {
        return this.duration;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    @Override // com.kbeanie.multipicker.api.entity.ChosenFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeLong(this.duration);
    }
}
