package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommenImage extends TopicImage {
    public static final Parcelable.Creator<CommenImage> CREATOR = new C13497a();
    private int getOriginSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.CommenImage$a */
    public class C13497a implements Parcelable.Creator<CommenImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommenImage createFromParcel(Parcel source) {
            return new CommenImage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommenImage[] newArray(int size) {
            return new CommenImage[size];
        }
    }

    public CommenImage() {
    }

    @Override // com.chaoxing.mobile.group.TopicImage, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommenImage(Parcel source) {
        super(source);
        this.getOriginSize = source.readInt();
    }

    public int getGetOriginSize() {
        return this.getOriginSize;
    }

    public void setGetOriginSize(int getOriginSize) {
        this.getOriginSize = getOriginSize;
    }

    @Override // com.chaoxing.mobile.group.TopicImage, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.getOriginSize);
    }
}
