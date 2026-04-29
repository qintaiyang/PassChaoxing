package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SubjectAudioContent implements Parcelable {
    public static final Parcelable.Creator<SubjectAudioContent> CREATOR = new C22691a();
    private String mediaPathIOS;
    private String mp3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.SubjectAudioContent$a */
    public class C22691a implements Parcelable.Creator<SubjectAudioContent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectAudioContent createFromParcel(Parcel in2) {
            return new SubjectAudioContent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectAudioContent[] newArray(int size) {
            return new SubjectAudioContent[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMediaPathIOS() {
        return this.mediaPathIOS;
    }

    public String getMp3() {
        return this.mp3;
    }

    public void setMediaPathIOS(String mediaPathIOS) {
        this.mediaPathIOS = mediaPathIOS;
    }

    public void setMp3(String mp3) {
        this.mp3 = mp3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mp3);
        dest.writeString(this.mediaPathIOS);
    }

    public SubjectAudioContent(Parcel in2) {
        this.mp3 = in2.readString();
        this.mediaPathIOS = in2.readString();
    }
}
