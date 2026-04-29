package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.InterfaceC5424e;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC5424e<ParcelFileDescriptor> {

    /* renamed from: a */
    public final InternalRewinder f15802a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(21)
    public static final class InternalRewinder {

        /* renamed from: a */
        public final ParcelFileDescriptor f15803a;

        public ParcelFileDescriptor rewind() throws IOException, ErrnoException {
            try {
                Os.lseek(this.f15803a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f15803a;
            } catch (ErrnoException e11) {
                throw new IOException(e11);
            }
        }

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f15803a = parcelFileDescriptor;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    public static final class C5419a implements InterfaceC5424e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo17625a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC5424e<ParcelFileDescriptor> mo17626b(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    /* renamed from: c */
    public static boolean m17621c() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    @NonNull
    @RequiresApi(21)
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo17622a() throws IOException {
        return this.f15802a.rewind();
    }

    @RequiresApi(21)
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f15802a = new InternalRewinder(parcelFileDescriptor);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    /* renamed from: b */
    public void mo17623b() {
    }
}
