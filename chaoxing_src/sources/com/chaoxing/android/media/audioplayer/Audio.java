package com.chaoxing.android.media.audioplayer;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Audio implements Parcelable {
    public static final Parcelable.Creator<Audio> CREATOR = new C6358a();
    private String album;
    private Uri data;
    private long duration;
    private String durationF;

    /* renamed from: id */
    private String f19571id;
    private Object object;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.Audio$a */
    public class C6358a implements Parcelable.Creator<Audio> {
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
        this.f19571id = UUID.randomUUID().toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlbum() {
        return this.album;
    }

    public Uri getData() {
        return this.data;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getDurationF() {
        return this.durationF;
    }

    public String getId() {
        return this.f19571id;
    }

    public Object getObject() {
        return this.object;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setData(Uri uri) {
        this.data = uri;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setDurationF(String str) {
        this.durationF = str;
    }

    public void setId(String str) {
        this.f19571id = str;
    }

    public void setObject(Object obj) {
        this.object = obj;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f19571id);
        parcel.writeParcelable(this.data, i11);
        parcel.writeString(this.title);
        parcel.writeString(this.album);
        parcel.writeLong(this.duration);
        parcel.writeString(this.durationF);
    }

    public Audio(Parcel parcel) {
        this.f19571id = UUID.randomUUID().toString();
        this.f19571id = parcel.readString();
        this.data = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.title = parcel.readString();
        this.album = parcel.readString();
        this.duration = parcel.readLong();
        this.durationF = parcel.readString();
    }
}
