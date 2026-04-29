package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.p317ml.scan.HmsScanFrame;
import com.huawei.hms.p317ml.scan.HmsScanResult;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27758s6;
import com.huawei.hms.scankit.p319p.C27776u6;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.C27800x3;
import com.huawei.hms.scankit.p319p.C27809y3;
import com.huawei.hms.scankit.p319p.C27812y6;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.UUID;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27485f {

    /* renamed from: a */
    private static volatile C27800x3 f103432a;

    /* renamed from: b */
    private static volatile IRemoteDecoderDelegate f103433b;

    /* renamed from: c */
    private static volatile C27791w3 f103434c;

    /* renamed from: d */
    private static volatile IRemoteFrameDecoderDelegate f103435d;

    /* renamed from: a */
    public static HmsScan[] m110592a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return m110593a(context, bitmap, hmsScanAnalyzerOptions, hmsScanAnalyzerOptions.mode);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hmsscankit.f$a */
    public class a extends SimpleDateFormat {
        public a(String str) {
            super(str);
            setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HmsScan[] m110593a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions, int i11) {
        HmsScan[] hmsScanArr = new HmsScan[0];
        if (f103433b != null) {
            if (f103433b != null) {
                return hmsScanArr;
            }
            try {
                Bundle bundle = new Bundle();
                if (hmsScanAnalyzerOptions != null) {
                    bundle.putInt(DetailRect.FORMAT_FLAG, i11);
                    bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                    bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
                }
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putString(DetailRect.CP_PACKAGE, C27809y3.m112419b(context));
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
                bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
                bundle.putAll(C27809y3.m112416a(context));
                HmsScan[] hmsScanArrDecodeWithBitmap = f103433b.decodeWithBitmap(ObjectWrapper.wrap(bitmap), ObjectWrapper.wrap(bundle));
                m110588a(hmsScanArrDecodeWithBitmap);
                if (C27486g.m110595a()) {
                    C27718o4.m111794d("ScankitRemoteDecoder", "iRemoteDecoderDelegate decodeWithBitmap rollback");
                    IRemoteCreator iRemoteCreatorM110597c = C27486g.m110597c(context);
                    if (iRemoteCreatorM110597c != null) {
                        try {
                            f103433b = iRemoteCreatorM110597c.newRemoteDecoderDelegate();
                        } catch (RemoteException unused) {
                            C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
                        }
                        hmsScanArrDecodeWithBitmap = f103433b.decodeWithBitmap(ObjectWrapper.wrap(bitmap), ObjectWrapper.wrap(bundle));
                    }
                }
                return hmsScanArrDecodeWithBitmap != null ? hmsScanArrDecodeWithBitmap : hmsScanArr;
            } catch (RemoteException unused2) {
                C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
                return hmsScanArr;
            }
        }
        IRemoteCreator iRemoteCreatorM110597c2 = C27486g.m110597c(context);
        if (iRemoteCreatorM110597c2 != null) {
            try {
                f103433b = iRemoteCreatorM110597c2.newRemoteDecoderDelegate();
            } catch (RemoteException unused3) {
                C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
            }
            if (f103433b != null) {
            }
        }
        return hmsScanArr;
    }

    /* renamed from: a */
    public static void m110588a(HmsScan[] hmsScanArr) {
        if (hmsScanArr.length == 1 && m110590a(hmsScanArr[0].getCornerPoints())) {
            C27486g.f103437b = true;
        } else {
            C27486g.f103437b = false;
        }
    }

    /* renamed from: a */
    public static void m110589a(C27758s6[] c27758s6Arr) {
        if (c27758s6Arr.length == 1 && m110591a(c27758s6Arr[0].m112044j())) {
            C27486g.f103437b = true;
        } else {
            C27486g.f103437b = false;
        }
    }

    /* renamed from: a */
    private static boolean m110590a(Point[] pointArr) {
        if (pointArr == null || pointArr.length == 0) {
            return false;
        }
        for (Point point : pointArr) {
            if (point.x != -2 && point.y != -2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m110591a(C27776u6[] c27776u6Arr) {
        if (c27776u6Arr == null || c27776u6Arr.length == 0) {
            return false;
        }
        for (C27776u6 c27776u6 : c27776u6Arr) {
            if (c27776u6.m112153b() - (-2.0f) > 1.0E-4d && c27776u6.m112154c() - (-2.0f) > 1.0E-4d) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HmsScanResult m110584a(Context context, byte[] bArr, int i11, int i12, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        HmsScanResult hmsScanResult = new HmsScanResult(4096, new HmsScan[0]);
        if (f103433b == null) {
            IRemoteCreator iRemoteCreatorM110597c = C27486g.m110597c(context);
            if (iRemoteCreatorM110597c != null) {
                try {
                    f103433b = iRemoteCreatorM110597c.newRemoteDecoderDelegate();
                } catch (RemoteException unused) {
                    C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
                }
                if (f103433b != null) {
                }
            }
        } else {
            if (f103433b != null) {
                return hmsScanResult;
            }
            try {
                Bundle bundle = new Bundle();
                if (hmsScanAnalyzerOptions != null) {
                    bundle.putInt(DetailRect.FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
                    bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                    bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
                }
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
                bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putString(DetailRect.CP_PACKAGE, C27809y3.m112419b(context));
                bundle.putAll(C27809y3.m112416a(context));
                HmsScanResult hmsScanResultDecodeWithBuffer = f103433b.decodeWithBuffer(bArr, i11, i12, ObjectWrapper.wrap(bundle));
                if (hmsScanResultDecodeWithBuffer != null && hmsScanResultDecodeWithBuffer.getHmsScans() != null) {
                    m110588a(hmsScanResultDecodeWithBuffer.getHmsScans());
                    if (C27486g.m110595a()) {
                        C27718o4.m111794d("ScankitRemoteDecoder", "iRemoteDecoderDelegate decodeWithBuffer rollback");
                        IRemoteCreator iRemoteCreatorM110597c2 = C27486g.m110597c(context);
                        if (iRemoteCreatorM110597c2 != null) {
                            try {
                                f103433b = iRemoteCreatorM110597c2.newRemoteDecoderDelegate();
                            } catch (RemoteException unused2) {
                                C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
                            }
                            hmsScanResultDecodeWithBuffer = f103433b.decodeWithBuffer(bArr, i11, i12, ObjectWrapper.wrap(bundle));
                        }
                    }
                }
                return hmsScanResultDecodeWithBuffer != null ? hmsScanResultDecodeWithBuffer : hmsScanResult;
            } catch (RemoteException unused3) {
                C27718o4.m111792b("ScankitRemoteDecoder", "RemoteException");
                return hmsScanResult;
            }
        }
        return hmsScanResult;
    }

    /* renamed from: a */
    public static HmsScanResult m110583a(Context context, HmsScanFrame hmsScanFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C27791w3.c cVarM112227a;
        HmsScan hmsScan;
        new HmsScanResult(4096, new HmsScan[0]);
        Log.d("Scankit", "use decodeCompatibility");
        if (f103435d == null) {
            Log.d("ScankitRemoteDecoder", "use remote decoder");
            m110586a(context);
        }
        if (f103435d != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putParcelable("Screen", new Point(hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putParcelable("Rect", new Rect(0, 0, hmsScanFrame.getWidth(), hmsScanFrame.getHeight()));
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
                bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
                if (f103434c == null) {
                    try {
                        try {
                            f103434c = new C27791w3(bundle, DetailRect.PHOTO_MODE);
                            f103434c.m112228a("single");
                            cVarM112227a = f103434c.m112227a(false, hmsScanFrame.getHeight() * hmsScanFrame.getWidth());
                        } catch (Exception unused) {
                            C27718o4.m111792b("ScankitRemoteDecoder", "Exception");
                        }
                    } catch (RuntimeException unused2) {
                        C27718o4.m111792b("ScankitRemoteDecoder", "RuntimeException");
                    }
                } else {
                    cVarM112227a = null;
                }
                int iM112311b = hmsScanAnalyzerOptions != null ? C27795w7.m112311b(hmsScanAnalyzerOptions.mode) : 8191;
                C27758s6[] c27758s6ArrDecode = f103435d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, iM112311b, ObjectWrapper.wrap(bundle));
                m110589a(c27758s6ArrDecode);
                if (C27486g.m110595a()) {
                    C27718o4.m111792b("ScankitRemoteDecoder", "iRemoteFrameDecoderDelegate decode rollback");
                    m110586a(context);
                    c27758s6ArrDecode = f103435d.decode(hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getWidth(), hmsScanFrame.getHeight(), 0, iM112311b, ObjectWrapper.wrap(bundle));
                }
                HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(c27758s6ArrDecode);
                if (f103434c != null) {
                    f103434c.m112229a(hmsScanArrM112432a, cVarM112227a);
                }
                if (hmsScanArrM112432a.length != 0 && (hmsScan = hmsScanArrM112432a[0]) != null && hmsScan.getOriginalValue() != null && hmsScanArrM112432a[0].getOriginalValue().length() != 0) {
                    return new HmsScanResult(0, hmsScanArrM112432a);
                }
                return new HmsScanResult(4096, hmsScanArrM112432a);
            } catch (RemoteException unused3) {
                Log.e("Scankit", "RemoteException");
            }
        }
        return new HmsScanResult(4096, new HmsScan[0]);
    }

    /* renamed from: a */
    private static void m110587a(Bundle bundle) {
        if (DynamicModuleInitializer.getContext() == null) {
            try {
                C27486g.m110596b(AGConnectInstance.getInstance().getContext());
            } catch (ClassNotFoundException unused) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog ClassNotFoundException");
            } catch (IllegalAccessException unused2) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog IllegalAccessException");
            } catch (NoSuchMethodException unused3) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog NoSuchMethodException");
            } catch (Exception unused4) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            } catch (NoClassDefFoundError unused5) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog NoClassDefFoundError");
                return;
            } catch (InvocationTargetException unused6) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog InvocationTargetException");
            }
        }
        if (f103432a == null) {
            try {
                f103432a = new C27800x3();
                f103432a.m112356c(bundle);
            } catch (RuntimeException unused7) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog RuntimeException");
            } catch (Exception unused8) {
                C27718o4.m111792b("ScankitRemoteDecoder", "buildBitmapLog Exception");
            }
        }
    }

    /* renamed from: a */
    public static Bundle m110582a(String str, int i11, int i12, int i13, HmsBuildBitmapOption hmsBuildBitmapOption) {
        Bundle bundle = new Bundle();
        bundle.putInt("contentLength", str == null ? -1 : str.length());
        bundle.putInt("scanType", i11);
        bundle.putInt("reqWidth", i12);
        bundle.putInt("reqHeight", i13);
        bundle.putString("buildBitmapOption", hmsBuildBitmapOption == null ? "null" : hmsBuildBitmapOption.toString());
        bundle.putString("apiName", "BuildBitmap");
        bundle.putLong("callTime", System.currentTimeMillis());
        bundle.putString(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, UUID.randomUUID().toString());
        return bundle;
    }

    /* renamed from: a */
    public static void m110585a(int i11, Bitmap bitmap, Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("result", i11);
            bundle.putInt("outputWidth", bitmap == null ? -1 : bitmap.getWidth());
            bundle.putInt("outputHeight", bitmap != null ? bitmap.getHeight() : -1);
            long j11 = bundle.getLong("callTime");
            bundle.putLong(WiseOpenHianalyticsData.UNION_COSTTIME, System.currentTimeMillis() - j11);
            bundle.putString("callTime", new a("yyyyMMddHHmmss.SSS").format(Long.valueOf(j11)));
            m110587a(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m110586a(Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Object objNewInstance;
        try {
            try {
                context = C27486g.m110599e(context);
            } catch (NoSuchMethodException | InvocationTargetException unused) {
            }
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
            context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
            objNewInstance = clsLoadClass.newInstance();
        } catch (ClassNotFoundException unused2) {
            C27718o4.m111789a("ScankitRemoteDecoder", "ClassNotFoundException");
            objNewInstance = null;
            if (objNewInstance instanceof IBinder) {
            }
        } catch (IllegalAccessException unused3) {
            C27718o4.m111789a("ScankitRemoteDecoder", "IllegalAccessException");
            objNewInstance = null;
            if (objNewInstance instanceof IBinder) {
            }
        } catch (InstantiationException unused4) {
            C27718o4.m111789a("ScankitRemoteDecoder", "InstantiationException");
            objNewInstance = null;
            if (objNewInstance instanceof IBinder) {
            }
        }
        if (objNewInstance instanceof IBinder) {
            return;
        }
        try {
            f103435d = IRemoteDecoderCreator.Stub.asInterface((IBinder) objNewInstance).newRemoteFrameDecoderDelegate();
        } catch (Exception unused5) {
            C27718o4.m111789a("ScankitRemoteDecoder", "remoteception");
        }
    }
}
