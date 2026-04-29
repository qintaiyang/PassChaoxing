package com.networkbench.agent.impl.instrumentation;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.TypedValue;
import com.networkbench.agent.impl.harvest.type.MetricCategory;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29682ag;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSBitmapFactoryInstrumentation {
    private static final ArrayList<String> categoryParams = new ArrayList<>(Arrays.asList("category", MetricCategory.class.getName(), "IMAGE"));

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeByteArray(byte[] bArr, int i11, int i12, BitmapFactory.Options options) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeByteArray", categoryParams);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i11, i12, options);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeByteArray;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeFile(String str, BitmapFactory.Options options) {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeFile", categoryParams);
        } catch (Throwable th2) {
            C29245h.m117475c("decodeFile has an error : ", th2);
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        try {
            NBSTraceEngine.exitMethod();
        } catch (Throwable th3) {
            C29245h.m117475c("decodeFile has an error : ", th3);
        }
        return bitmapDecodeFile;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeFileDescriptor", categoryParams);
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, rect, options);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeFileDescriptor;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeResource(Resources resources, int i11, BitmapFactory.Options options) {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeResource", categoryParams);
        } catch (Throwable th2) {
            C29245h.m117475c("decodeResource has an error : ", th2);
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i11, options);
        try {
            NBSTraceEngine.exitMethod();
        } catch (Throwable th3) {
            C29245h.m117475c("decodeResource has an error : ", th3);
        }
        return bitmapDecodeResource;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeStream", categoryParams);
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, rect, options);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeStream;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeResourceStream(Resources resources, TypedValue typedValue, InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeResourceStream", categoryParams);
        } catch (Throwable th2) {
            C29245h.m117475c("decodeResourceStream has an error : ", th2);
        }
        Bitmap bitmapDecodeResourceStream = BitmapFactory.decodeResourceStream(resources, typedValue, inputStream, rect, options);
        try {
            NBSTraceEngine.exitMethod();
        } catch (Throwable th3) {
            C29245h.m117475c("decodeResourceStream has an error : ", th3);
        }
        return bitmapDecodeResourceStream;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeByteArray(byte[] bArr, int i11, int i12) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeByteArray", categoryParams);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i11, i12);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeByteArray;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeFileDescriptor(FileDescriptor fileDescriptor) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeFileDescriptor", categoryParams);
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeFileDescriptor;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeStream(InputStream inputStream) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeStream", categoryParams);
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
        NBSTraceEngine.exitMethod();
        return bitmapDecodeStream;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeFile(String str) {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeFile", categoryParams);
        } catch (Throwable th2) {
            C29245h.m117475c("decodeFile has an error : ", th2);
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        try {
            NBSTraceEngine.exitMethod();
        } catch (Throwable th3) {
            C29245h.m117475c("decodeFile has an error : ", th3);
        }
        return bitmapDecodeFile;
    }

    @NBSReplaceCallSite(isStatic = true, scope = "android.graphics.BitmapFactory")
    public static Bitmap decodeResource(Resources resources, int i11) {
        try {
            NBSTraceEngine.enterMethod(C29682ag.m119615b() + "BitmapFactory#decodeResource", categoryParams);
        } catch (Throwable th2) {
            C29245h.m117475c("decodeResource has an error : ", th2);
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i11);
        try {
            NBSTraceEngine.exitMethod();
        } catch (Throwable th3) {
            C29245h.m117475c("decodeResource has an error : ", th3);
        }
        return bitmapDecodeResource;
    }

    @Deprecated
    /* renamed from: a */
    public void m118525a() {
    }
}
