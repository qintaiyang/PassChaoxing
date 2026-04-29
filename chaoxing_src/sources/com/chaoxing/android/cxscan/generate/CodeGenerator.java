package com.chaoxing.android.cxscan.generate;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxscan.generate.CodeGenerator;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import java.util.concurrent.atomic.AtomicBoolean;
import p738l9.C37415b;
import p738l9.InterfaceC37416c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CodeGenerator {

    /* renamed from: a */
    public int f19395a = 600;

    /* renamed from: b */
    public int f19396b = 600;

    /* renamed from: c */
    public int f19397c = 6;

    /* renamed from: d */
    public int f19398d = -16777216;

    /* renamed from: e */
    public int f19399e = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class QrCodeGenerator implements InterfaceC37416c<C37415b> {

        /* renamed from: a */
        public final int f19400a;

        /* renamed from: b */
        public final int f19401b;

        /* renamed from: c */
        public final int f19402c;

        /* renamed from: d */
        public final int f19403d;

        /* renamed from: e */
        public final int f19404e;

        /* renamed from: f */
        public Bitmap f19405f;

        /* renamed from: g */
        public ErrorCorrectionLevel f19406g = ErrorCorrectionLevel.L;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum ErrorCorrectionLevel {
            L,
            M,
            Q,
            H
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxscan.generate.CodeGenerator$QrCodeGenerator$a */
        public class C6304a implements InterfaceC37416c<LiveData<C37415b>> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.android.cxscan.generate.CodeGenerator$QrCodeGenerator$a$a */
            public class a extends LiveData<C37415b> {

                /* renamed from: a */
                public final AtomicBoolean f19412a = new AtomicBoolean(false);

                /* renamed from: b */
                public final /* synthetic */ String f19413b;

                public a(String str) {
                    this.f19413b = str;
                }

                @Override // androidx.lifecycle.LiveData
                public void onActive() {
                    super.onActive();
                    if (this.f19412a.compareAndSet(false, true)) {
                        final String str = this.f19413b;
                        new Thread(new Runnable() { // from class: l9.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                CodeGenerator.QrCodeGenerator.C6304a.a aVar = this.f138097a;
                                aVar.postValue(CodeGenerator.QrCodeGenerator.this.generate(str));
                            }
                        }).start();
                    }
                }
            }

            public C6304a() {
            }

            @Override // p738l9.InterfaceC37416c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LiveData<C37415b> generate(@NonNull String str) {
                return new a(str);
            }
        }

        /* renamed from: a */
        public InterfaceC37416c<LiveData<C37415b>> m22815a() {
            return new C6304a();
        }

        /* renamed from: b */
        public final HmsBuildBitmapOption.ErrorCorrectionLevel m22816b(ErrorCorrectionLevel errorCorrectionLevel) {
            int i11 = C6305a.f19415a[errorCorrectionLevel.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? HmsBuildBitmapOption.ErrorCorrectionLevel.L : HmsBuildBitmapOption.ErrorCorrectionLevel.H : HmsBuildBitmapOption.ErrorCorrectionLevel.Q : HmsBuildBitmapOption.ErrorCorrectionLevel.M;
        }

        /* renamed from: c */
        public QrCodeGenerator m22817c(@NonNull ErrorCorrectionLevel errorCorrectionLevel) {
            this.f19406g = errorCorrectionLevel;
            return this;
        }

        @Override // p738l9.InterfaceC37416c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C37415b generate(@NonNull String str) {
            try {
                return C37415b.m153723c(ScanUtil.buildBitmap(str, HmsScanBase.QRCODE_SCAN_TYPE, this.f19400a, this.f19401b, new HmsBuildBitmapOption.Creator().setBitmapMargin(this.f19402c).setBitmapColor(this.f19403d).setBitmapBackgroundColor(this.f19404e).setQRLogoBitmap(this.f19405f).setQRErrorCorrection(m22816b(this.f19406g)).create()));
            } catch (Exception e11) {
                e11.printStackTrace();
                return C37415b.m153722a(e11);
            }
        }

        /* renamed from: e */
        public QrCodeGenerator m22819e(Bitmap bitmap) {
            this.f19405f = bitmap;
            return this;
        }

        public QrCodeGenerator(int i11, int i12, int i13, int i14, int i15) {
            this.f19400a = i11;
            this.f19401b = i12;
            this.f19402c = i13;
            this.f19403d = i14;
            this.f19404e = i15;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxscan.generate.CodeGenerator$a */
    public static /* synthetic */ class C6305a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19415a;

        static {
            int[] iArr = new int[QrCodeGenerator.ErrorCorrectionLevel.values().length];
            f19415a = iArr;
            try {
                iArr[QrCodeGenerator.ErrorCorrectionLevel.M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19415a[QrCodeGenerator.ErrorCorrectionLevel.Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19415a[QrCodeGenerator.ErrorCorrectionLevel.H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public CodeGenerator m22809a(int i11) {
        this.f19399e = i11;
        return this;
    }

    /* renamed from: b */
    public CodeGenerator m22810b(int i11) {
        this.f19398d = i11;
        return this;
    }

    /* renamed from: c */
    public CodeGenerator m22811c(int i11) {
        this.f19396b = i11;
        return this;
    }

    /* renamed from: d */
    public CodeGenerator m22812d(int i11) {
        this.f19397c = i11;
        return this;
    }

    /* renamed from: e */
    public QrCodeGenerator m22813e() {
        return new QrCodeGenerator(this.f19395a, this.f19396b, this.f19397c, this.f19398d, this.f19399e);
    }

    /* renamed from: f */
    public CodeGenerator m22814f(int i11) {
        this.f19395a = i11;
        return this;
    }
}
