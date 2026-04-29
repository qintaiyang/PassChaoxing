package com.chaoxing.android.cxscan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxscan.C6300d;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanFrame;
import com.huawei.hms.p317ml.scan.HmsScanFrameOptions;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxscan.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6300d {

    /* renamed from: a */
    public final Context f19370a;

    /* renamed from: b */
    public int[] f19371b = {8191};

    /* renamed from: c */
    public boolean f19372c = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxscan.d$a */
    public static class a implements b<C6306h> {

        /* renamed from: a */
        public final Context f19373a;

        /* renamed from: b */
        public final Bitmap f19374b;

        /* renamed from: c */
        public final int[] f19375c;

        /* renamed from: d */
        public final boolean f19376d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxscan.d$a$a, reason: collision with other inner class name */
        public class C42054a implements b<LiveData<C6306h>> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.android.cxscan.d$a$a$a, reason: collision with other inner class name */
            public class C42055a extends LiveData<C6306h> {

                /* renamed from: a */
                public final AtomicBoolean f19378a = new AtomicBoolean(false);

                public C42055a() {
                }

                @Override // androidx.lifecycle.LiveData
                public void onActive() {
                    super.onActive();
                    if (this.f19378a.compareAndSet(false, true)) {
                        new Thread(new Runnable() { // from class: com.chaoxing.android.cxscan.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                C6300d.a.C42054a.C42055a c42055a = this.f19369a;
                                c42055a.postValue(C6300d.a.this.mo22800a());
                            }
                        }).start();
                    }
                }
            }

            public C42054a() {
            }

            @Override // com.chaoxing.android.cxscan.C6300d.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LiveData<C6306h> mo22800a() {
                return new C42055a();
            }
        }

        /* renamed from: b */
        public b<LiveData<C6306h>> m22801b() {
            return new C42054a();
        }

        @Override // com.chaoxing.android.cxscan.C6300d.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C6306h mo22800a() {
            int i11;
            int[] iArrCopyOfRange;
            HmsScan[] hmsScans;
            try {
                HmsScanFrame hmsScanFrame = new HmsScanFrame(this.f19374b);
                int[] iArr = this.f19375c;
                if (iArr == null || iArr.length == 0) {
                    i11 = 8191;
                } else {
                    if (iArr.length != 1) {
                        int i12 = iArr[0];
                        iArrCopyOfRange = Arrays.copyOfRange(iArr, 1, iArr.length);
                        i11 = i12;
                        hmsScans = ScanUtil.decode(this.f19373a, hmsScanFrame, new HmsScanFrameOptions.Creator().setHmsScanTypes(i11, iArrCopyOfRange).setPhotoMode(true).setMultiMode(this.f19376d).setParseResult(false).create()).getHmsScans();
                        if (hmsScans != null || hmsScans.length <= 0) {
                            return C6306h.m22822a(null);
                        }
                        Code[] codeArr = new Code[hmsScans.length];
                        for (int i13 = 0; i13 < hmsScans.length; i13++) {
                            HmsScan hmsScan = hmsScans[i13];
                            codeArr[i13] = new Code(hmsScan.originalValue, hmsScan.scanType, this.f19374b.getWidth(), this.f19374b.getHeight(), hmsScan.getBorderRect());
                        }
                        return C6306h.m22823c(codeArr);
                    }
                    i11 = iArr[0];
                }
                iArrCopyOfRange = null;
                hmsScans = ScanUtil.decode(this.f19373a, hmsScanFrame, new HmsScanFrameOptions.Creator().setHmsScanTypes(i11, iArrCopyOfRange).setPhotoMode(true).setMultiMode(this.f19376d).setParseResult(false).create()).getHmsScans();
                if (hmsScans != null) {
                }
                return C6306h.m22822a(null);
            } catch (Exception e11) {
                return C6306h.m22822a(e11);
            }
        }

        public a(@NonNull Context context, @NonNull Bitmap bitmap, int[] iArr, boolean z11) {
            this.f19373a = context;
            this.f19374b = bitmap;
            this.f19375c = iArr;
            this.f19376d = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxscan.d$b */
    public interface b<T> {
        /* renamed from: a */
        T mo22800a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxscan.d$c */
    public static class c implements b<C6306h> {

        /* renamed from: e */
        public static final /* synthetic */ boolean f19380e = false;

        /* renamed from: a */
        public final Context f19381a;

        /* renamed from: b */
        public final Uri f19382b;

        /* renamed from: c */
        public final int[] f19383c;

        /* renamed from: d */
        public final boolean f19384d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxscan.d$c$a */
        public class a implements b<LiveData<C6306h>> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.android.cxscan.d$c$a$a, reason: collision with other inner class name */
            public class C42056a extends LiveData<C6306h> {

                /* renamed from: a */
                public final AtomicBoolean f19386a = new AtomicBoolean(false);

                public C42056a() {
                }

                @Override // androidx.lifecycle.LiveData
                public void onActive() {
                    super.onActive();
                    if (this.f19386a.compareAndSet(false, true)) {
                        new Thread(new Runnable() { // from class: com.chaoxing.android.cxscan.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                C6300d.c.a.C42056a c42056a = this.f19388a;
                                c42056a.postValue(C6300d.c.this.mo22800a());
                            }
                        }).start();
                    }
                }
            }

            public a() {
            }

            @Override // com.chaoxing.android.cxscan.C6300d.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LiveData<C6306h> mo22800a() {
                return new C42056a();
            }
        }

        /* renamed from: b */
        public b<LiveData<C6306h>> m22805b() {
            return new a();
        }

        @Override // com.chaoxing.android.cxscan.C6300d.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C6306h mo22800a() throws IOException {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f19381a.getContentResolver().openFileDescriptor(this.f19382b, "r");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    int iM22795c = C6300d.m22795c(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    options.inSampleSize = iM22795c;
                    C6306h c6306hMo22800a = new a(this.f19381a, NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options), this.f19383c, this.f19384d).mo22800a();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return c6306hMo22800a;
                } finally {
                }
            } catch (Exception e11) {
                return C6306h.m22822a(e11);
            }
        }

        public c(@NonNull Context context, @NonNull Uri uri, int[] iArr, boolean z11) {
            this.f19381a = context;
            this.f19382b = uri;
            this.f19383c = iArr;
            this.f19384d = z11;
        }
    }

    /* renamed from: c */
    public static int m22795c(int i11, int i12) {
        int i13 = 1;
        while (i11 * i12 > 12192768) {
            i13 *= 2;
            i11 /= 2;
            i12 /= 2;
        }
        return i13;
    }

    /* renamed from: b */
    public a m22796b(@NonNull Bitmap bitmap) {
        return new a(this.f19370a, bitmap, this.f19371b, this.f19372c);
    }

    /* renamed from: d */
    public C6300d m22797d(boolean z11) {
        this.f19372c = z11;
        return this;
    }

    /* renamed from: e */
    public C6300d m22798e(int... iArr) {
        this.f19371b = iArr;
        return this;
    }

    /* renamed from: f */
    public c m22799f(@NonNull Uri uri) {
        return new c(this.f19370a, uri, this.f19371b, this.f19372c);
    }

    public C6300d(@NonNull Context context) {
        this.f19370a = context.getApplicationContext();
    }
}
