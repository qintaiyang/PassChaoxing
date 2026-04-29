package com.chaoxing.android.cxfile.filepicker;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PickOptions implements Parcelable {
    public static final Parcelable.Creator<PickOptions> CREATOR = new C6267a();
    public final long fileSizeLimit;
    public final String[] mimeTypes;
    public final int quantityLimit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickOptions$a */
    public class C6267a implements Parcelable.Creator<PickOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PickOptions createFromParcel(Parcel parcel) {
            return new PickOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PickOptions[] newArray(int i11) {
            return new PickOptions[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickOptions$b */
    public static class C6268b {

        /* renamed from: a */
        public String[] f19290a;

        /* renamed from: b */
        public long f19291b;

        /* renamed from: c */
        public int f19292c;

        public C6268b() {
        }

        public C6268b(PickOptions pickOptions) {
            this.f19290a = pickOptions.mimeTypes;
            this.f19291b = pickOptions.fileSizeLimit;
            this.f19292c = pickOptions.quantityLimit;
        }

        /* renamed from: d */
        public PickOptions m22691d() {
            return new PickOptions(this, null);
        }

        /* renamed from: e */
        public C6268b m22692e(long j11) {
            this.f19291b = j11;
            return this;
        }

        /* renamed from: f */
        public C6268b m22693f(String[] strArr) {
            this.f19290a = strArr;
            return this;
        }

        /* renamed from: g */
        public C6268b m22694g(int i11) {
            this.f19292c = i11;
            return this;
        }
    }

    public /* synthetic */ PickOptions(C6268b c6268b, C6267a c6267a) {
        this(c6268b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private PickOptions(C6268b c6268b) {
        this.mimeTypes = c6268b.f19290a;
        this.fileSizeLimit = c6268b.f19291b;
        this.quantityLimit = c6268b.f19292c;
    }

    public C6268b newBuilder() {
        return new C6268b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringArray(this.mimeTypes);
        parcel.writeLong(this.fileSizeLimit);
        parcel.writeInt(this.quantityLimit);
    }

    public PickOptions(Parcel parcel) {
        this.mimeTypes = parcel.createStringArray();
        this.fileSizeLimit = parcel.readLong();
        this.quantityLimit = parcel.readInt();
    }
}
