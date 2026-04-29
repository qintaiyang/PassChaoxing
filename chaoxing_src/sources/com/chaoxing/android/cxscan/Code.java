package com.chaoxing.android.cxscan;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Code implements Parcelable {
    public static final Parcelable.Creator<Code> CREATOR = new C6296a();
    public final String content;
    public final int imageHeight;
    public final int imageWidth;
    public final int orientation;
    public final Rect rect;
    public final int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxscan.Code$a */
    public class C6296a implements Parcelable.Creator<Code> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Code createFromParcel(Parcel parcel) {
            return new Code(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Code[] newArray(int i11) {
            return new Code[i11];
        }
    }

    public Code(String str, int i11, int i12, int i13, Rect rect) {
        this(str, i11, i12, i13, rect, 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Code(String str, int i11, int i12, int i13, Rect rect, int i14) {
        this.content = str;
        this.type = i11;
        this.imageWidth = i12;
        this.imageHeight = i13;
        this.rect = rect;
        this.orientation = i14;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.content);
        parcel.writeInt(this.type);
        parcel.writeInt(this.imageWidth);
        parcel.writeInt(this.imageHeight);
        parcel.writeParcelable(this.rect, i11);
        parcel.writeInt(this.orientation);
    }

    public Code(Parcel parcel) {
        this.content = parcel.readString();
        this.type = parcel.readInt();
        this.imageWidth = parcel.readInt();
        this.imageHeight = parcel.readInt();
        this.rect = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.orientation = parcel.readInt();
    }
}
