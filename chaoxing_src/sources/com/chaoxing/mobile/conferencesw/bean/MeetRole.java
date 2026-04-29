package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public enum MeetRole implements Parcelable {
    CREATOR(0),
    TEACHER(1),
    ASSISTANT(3),
    STUDENT(4),
    SPECTATOR(1000),
    ASS_SPECTATOR(1001);

    public final int value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    MeetRole(int value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
    }
}
