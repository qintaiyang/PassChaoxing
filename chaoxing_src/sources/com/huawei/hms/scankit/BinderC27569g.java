package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27746r3;
import com.huawei.hms.scankit.p319p.C27749r6;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.C27809y3;
import com.huawei.hms.scankit.util.OpencvJNI;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27569g extends IRemoteHmsDecoderDelegate.Stub {

    /* renamed from: b */
    private static volatile BinderC27569g f103814b = new BinderC27569g();

    /* renamed from: a */
    private volatile C27791w3 f103815a = null;

    /* renamed from: a */
    public static BinderC27569g m110963a() {
        return f103814b;
    }

    /* renamed from: a */
    private Bundle m110962a(IObjectWrapper iObjectWrapper) {
        return (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate
    public HmsScan[] decodeInBitmap(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z11;
        boolean z12;
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        C27718o4.m111794d("Scankit", "start decodeInBitmap");
        Bundle bundleM110962a = m110962a(iObjectWrapper2);
        String string = "";
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getString(DetailRect.CP_PACKAGE, "");
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
        }
        if (z12 && !C27746r3.f104631a && z11) {
            return new HmsScan[]{C27749r6.m111966b()};
        }
        if (this.f103815a == null && C27809y3.m112418a(string, C27809y3.m112417a())) {
            try {
                this.f103815a = new C27791w3(bundleM110962a, "MultiProcessor");
            } catch (RuntimeException unused) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        C27718o4.m111794d("scankit mul", "end decodeInBitmap");
        return m110964a(iObjectWrapper, iObjectWrapper2);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate
    public HmsScan[] detectWithByteBuffer(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z11;
        boolean z12;
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        Bundle bundleM110962a = m110962a(iObjectWrapper2);
        String string = "";
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getString(DetailRect.CP_PACKAGE, "");
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
        }
        if (z12 && !C27746r3.f104631a && z11) {
            return new HmsScan[]{C27749r6.m111966b()};
        }
        if (this.f103815a == null && C27809y3.m112418a(string, C27809y3.m112417a())) {
            try {
                this.f103815a = new C27791w3(bundleM110962a, "MultiProcessor");
            } catch (RuntimeException unused) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        return m110965a(detailRect, iObjectWrapper, iObjectWrapper2);
    }

    /* renamed from: a */
    private HmsScan[] m110964a(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws SecurityException {
        boolean z11;
        boolean z12;
        int iM112311b;
        boolean z13;
        C27718o4.m111794d("Scankit", "start getHmsMLVisionScanResultByBitmap");
        if (iObjectWrapper == null) {
            C27718o4.m111792b("ScankitRemote", "bitmap is null");
            return new HmsScan[0];
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
            iM112311b = 0;
            z13 = false;
        } else {
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PHOTO_MODE, false);
            C27746r3.f104633c = z12;
            iM112311b = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            boolean z14 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
            z13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, false);
            int i11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i11;
            z = i11 >= 2;
            if (z) {
                iM112311b = C27795w7.m112311b(iM112311b);
            }
            z11 = z;
            z = z14;
        }
        C27746r3.f104636f = z;
        C27746r3.f104637g = z13;
        if (objUnwrap instanceof Bitmap) {
            C27718o4.m111794d("Scankit", "end getHmsMLVisionScanResultByBitmap");
            HmsScan[] hmsScanArrM111969a = C27749r6.m111965a().m111969a((Bitmap) objUnwrap, iM112311b, z12, this.f103815a);
            return !z11 ? C27795w7.m112310a(hmsScanArrM111969a) : hmsScanArrM111969a;
        }
        return new HmsScan[0];
    }

    /* renamed from: a */
    private HmsScan[] m110965a(DetailRect detailRect, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws SecurityException {
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        if (iObjectWrapper == null) {
            C27718o4.m111792b("ScankitRemoteS", "bytebuffer is null");
            return new HmsScan[0];
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
            i11 = 0;
            z13 = false;
        } else {
            int iM112311b = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            boolean z14 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PHOTO_MODE, false);
            int i12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i12;
            boolean z15 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.NEW_VERSION, false);
            z = i12 >= 2;
            if (z) {
                iM112311b = C27795w7.m112311b(iM112311b);
            }
            i11 = iM112311b;
            z13 = z14;
            z12 = z;
            z = z15;
        }
        C27746r3.f104636f = z;
        C27746r3.f104637g = z11;
        if (objUnwrap instanceof ByteBuffer) {
            HmsScan[] hmsScanArrM111970a = C27749r6.m111965a().m111970a((ByteBuffer) objUnwrap, detailRect == null ? 1000 : detailRect.width, detailRect == null ? 1000 : detailRect.height, i11, z13, this.f103815a);
            return !z12 ? C27795w7.m112310a(hmsScanArrM111970a) : hmsScanArrM111970a;
        }
        return new HmsScan[0];
    }
}
