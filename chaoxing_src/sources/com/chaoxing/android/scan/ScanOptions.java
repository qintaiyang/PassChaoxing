package com.chaoxing.android.scan;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScanOptions implements Parcelable {
    public static final Parcelable.Creator<ScanOptions> CREATOR = new C6452a();
    public final boolean gallery;
    public final boolean input;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScanOptions$a */
    public class C6452a implements Parcelable.Creator<ScanOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanOptions createFromParcel(Parcel parcel) {
            return new ScanOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanOptions[] newArray(int i11) {
            return new ScanOptions[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScanOptions$b */
    public static final class C6453b {

        /* renamed from: a */
        public boolean f19920a;

        /* renamed from: b */
        public boolean f19921b;

        public C6453b() {
            this.f19921b = true;
        }

        /* renamed from: a */
        public ScanOptions m23461a() {
            return new ScanOptions(this, null);
        }

        /* renamed from: b */
        public C6453b m23462b(boolean z11) {
            this.f19921b = z11;
            return this;
        }

        /* renamed from: c */
        public C6453b m23463c(boolean z11) {
            this.f19920a = z11;
            return this;
        }

        public C6453b(ScanOptions scanOptions) {
            this.f19921b = true;
            if (scanOptions != null) {
                this.f19920a = scanOptions.input;
                this.f19921b = scanOptions.gallery;
            }
        }
    }

    public /* synthetic */ ScanOptions(C6453b c6453b, C6452a c6452a) {
        this(c6453b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ScanOptions(C6453b c6453b) {
        this.input = c6453b.f19920a;
        this.gallery = c6453b.f19921b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.input ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.gallery ? (byte) 1 : (byte) 0);
    }

    public ScanOptions(Parcel parcel) {
        this.input = parcel.readByte() != 0;
        this.gallery = parcel.readByte() != 0;
    }
}
