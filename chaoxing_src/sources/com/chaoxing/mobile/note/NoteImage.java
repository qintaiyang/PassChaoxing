package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteImage extends TopicImage {
    public static final Parcelable.Creator<NoteImage> CREATOR = new C17289a();
    private long localFileTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteImage$a */
    public class C17289a implements Parcelable.Creator<NoteImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteImage createFromParcel(Parcel source) {
            return new NoteImage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteImage[] newArray(int size) {
            return new NoteImage[size];
        }
    }

    public NoteImage() {
    }

    @Override // com.chaoxing.mobile.group.TopicImage, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            String str = this.code;
            String str2 = ((NoteImage) o11).code;
            if (str == null ? str2 == null : str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public NoteImage(Parcel in2) {
        super(in2);
        this.localFileTime = in2.readLong();
    }

    public long getLocalFileTime() {
        return this.localFileTime;
    }

    public String getString() {
        return "（№♂◎┟ξψ┽" + this.code + "）";
    }

    public int hashCode() {
        String str = this.code;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setLocalFileTime(long localFileTime) {
        this.localFileTime = localFileTime;
    }

    public String toString() {
        return getString();
    }

    @Override // com.chaoxing.mobile.group.TopicImage, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeLong(this.localFileTime);
    }
}
