package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.bumptech.glide.Registry;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanResult;
import com.huawei.hms.scankit.p319p.C27599c5;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27746r3;
import com.huawei.hms.scankit.p319p.C27749r6;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.C27800x3;
import com.huawei.hms.scankit.p319p.C27809y3;
import com.huawei.hms.scankit.util.OpencvJNI;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27568f extends IRemoteDecoderDelegate.Stub {

    /* renamed from: c */
    private static volatile BinderC27568f f103811c = new BinderC27568f();

    /* renamed from: a */
    private volatile C27791w3 f103812a = null;

    /* renamed from: b */
    private volatile C27800x3 f103813b = null;

    /* renamed from: a */
    public static BinderC27568f m110960a() {
        return f103811c;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate
    public IObjectWrapper queryDeepLinkInfo(IObjectWrapper iObjectWrapper) throws RemoteException {
        return null;
    }

    /* renamed from: a */
    private HmsScan[] m110961a(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws SecurityException {
        boolean z11;
        int iM112311b;
        boolean z12;
        if (iObjectWrapper == null) {
            C27718o4.m111792b("IRemoteDecoder", "bitmap is null");
            return new HmsScan[0];
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            iM112311b = 0;
            z12 = true;
        } else {
            iM112311b = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PHOTO_MODE, false);
            int i11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            boolean z13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
            DetailRect.HMSSCAN_SDK_VALUE = i11;
            z = i11 >= 2;
            if (z) {
                iM112311b = C27795w7.m112311b(iM112311b);
            }
            boolean z14 = z;
            z = z13;
            z11 = z14;
        }
        C27746r3.f104636f = z;
        if (!(objUnwrap instanceof Bitmap)) {
            return new HmsScan[0];
        }
        HmsScan[] hmsScanArrM111971b = C27749r6.m111965a().m111971b((Bitmap) objUnwrap, iM112311b, z12, this.f103812a);
        return !z11 ? C27795w7.m112310a(hmsScanArrM111971b) : hmsScanArrM111971b;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate
    public IObjectWrapper buildBitmap(IObjectWrapper iObjectWrapper) throws RemoteException {
        if (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            throw new RemoteException("Bundle is Null");
        }
        Bundle bundle = (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
        String string = bundle.getString(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_CONTENT);
        int i11 = bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_FOTMAT);
        int i12 = bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_WIDTH);
        int i13 = bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_HEIGHT);
        int i14 = bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_MARGIN, 1);
        int i15 = bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_COLOR, -1);
        try {
            Bitmap bitmapM111182a = new C27599c5().m111182a(string, i11, i12, i13, new HmsBuildBitmapOption.Creator().setBitmapMargin(i14).setBitmapColor(i15).setBitmapBackgroundColor(bundle.getInt(HmsBuildBitmapOption.TYPE_BUILD_BITMAP_BACKCOLOR, -1)).create());
            if (bitmapM111182a != null) {
                return ObjectWrapper.wrap(bitmapM111182a);
            }
            throw new RemoteException("Bitmap is Null");
        } catch (WriterException e11) {
            throw new RemoteException(e11.getMessage());
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate
    public void buildBitmapLog(IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            return;
        }
        Bundle bundle = (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.f103813b == null) {
            try {
                this.f103813b = new C27800x3();
                this.f103813b.m112356c(bundle);
            } catch (RuntimeException unused) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "buildBitmapLog RuntimeException");
            } catch (Exception unused2) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "buildBitmapLog Exception");
            }
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate
    public HmsScan[] decodeWithBitmap(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z11;
        boolean z12;
        boolean z13;
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        Bundle bundle = (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper2);
        String string = "";
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
            z13 = true;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getString(DetailRect.CP_PACKAGE, "");
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
            z13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
        }
        C27746r3.f104636f = z13;
        if (z12 && !C27746r3.f104631a && z11) {
            return new HmsScan[]{C27749r6.m111966b()};
        }
        if (this.f103812a == null && C27809y3.m112418a(string, C27809y3.m112417a())) {
            try {
                this.f103812a = new C27791w3(bundle, Registry.f15623m);
            } catch (RuntimeException unused) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        return m110961a(iObjectWrapper, iObjectWrapper2);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate
    public HmsScanResult decodeWithBuffer(byte[] bArr, int i11, int i12, IObjectWrapper iObjectWrapper) throws RemoteException {
        boolean z11;
        int i13;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        if (bArr == null) {
            C27718o4.m111792b("IRemoteDecoder", "buffer is null");
            return new HmsScanResult(4096, new HmsScan[0]);
        }
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        if (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            z11 = true;
            i13 = 0;
            z12 = true;
            z13 = false;
        } else {
            int iM112311b = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getInt(DetailRect.FORMAT_FLAG);
            boolean z16 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.PHOTO_MODE, false);
            C27746r3.f104633c = z16;
            int i14 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getInt(DetailRect.TYPE_TRANS, 0);
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.PARSE_RESULT, true);
            DetailRect.HMSSCAN_SDK_VALUE = i14;
            boolean z17 = i14 >= 2;
            if (z17) {
                iM112311b = C27795w7.m112311b(iM112311b);
            }
            i13 = iM112311b;
            z12 = z16;
            z13 = z17;
        }
        Bundle bundle = (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
        String string = "";
        if (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            z14 = false;
            z15 = false;
        } else {
            string = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getString(DetailRect.CP_PACKAGE, "");
            z14 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.USE_APK, false);
            z15 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
        }
        if (z15 && !C27746r3.f104631a && z14) {
            return new HmsScanResult(4096, new HmsScan[]{C27749r6.m111966b()});
        }
        if (this.f103812a == null && C27809y3.m112418a(string, C27809y3.m112417a())) {
            try {
                this.f103812a = new C27791w3(bundle, Registry.f15623m);
            } catch (RuntimeException unused) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            } catch (Exception unused2) {
                C27718o4.m111792b("IRemoteDecoderDelegateImpl", "Ha error");
            }
        }
        C27746r3.f104636f = z11;
        return C27749r6.m111965a().m111968a(bArr, i11, i12, i13, z12, z13, this.f103812a);
    }
}
