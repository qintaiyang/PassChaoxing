package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AudioContentResult implements Parcelable {
    public static final Parcelable.Creator<AudioContentResult> CREATOR = new C22686a();
    private SubjectAudioContent data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.AudioContentResult$a */
    public class C22686a implements Parcelable.Creator<AudioContentResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AudioContentResult createFromParcel(Parcel in2) {
            return new AudioContentResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AudioContentResult[] newArray(int size) {
            return new AudioContentResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubjectAudioContent getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(SubjectAudioContent data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeParcelable(this.data, flags);
    }

    public AudioContentResult(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = (SubjectAudioContent) in2.readParcelable(SubjectAudioContent.class.getClassLoader());
    }
}
