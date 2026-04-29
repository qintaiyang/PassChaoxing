package com.huawei.hms.scankit;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.C27486g;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27795w7;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Creator extends IRemoteCreator.Stub {
    private static final String TAG = "Creator";
    private BinderC27567e iRemoteViewDelegate = null;
    private BinderC27568f iRemoteDecoderDelegate = null;
    private BinderC27569g iRemoteHmsDecoderDelegate = null;

    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    public IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException {
        C27718o4.m111794d(TAG, "newRemoteDecoderDelegate()");
        BinderC27568f binderC27568fM110960a = BinderC27568f.m110960a();
        this.iRemoteDecoderDelegate = binderC27568fM110960a;
        return binderC27568fM110960a;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    public IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException {
        C27718o4.m111794d(TAG, "newRemoteHmsDecoderDelegate()");
        BinderC27569g binderC27569gM110963a = BinderC27569g.m110963a();
        this.iRemoteHmsDecoderDelegate = binderC27569gM110963a;
        return binderC27569gM110963a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws SecurityException, RemoteException {
        IObjectWrapper iObjectWrapper3;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Parcelable parcelable = null;
        if (iObjectWrapper == null) {
            C27718o4.m111792b("ScankitRemoteS", "Context is null");
            return null;
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        boolean z16 = false;
        if (iObjectWrapper2 != null) {
            Object objUnwrap2 = ObjectWrapper.unwrap(iObjectWrapper2);
            if (objUnwrap2 instanceof Bundle) {
                Bundle bundle = (Bundle) objUnwrap2;
                boolean z17 = bundle.getBoolean(DetailRect.CUSTOMED_FLAG, false);
                int iM112311b = bundle.getInt(DetailRect.FORMAT_FLAG, 0);
                Parcelable parcelable2 = bundle.getParcelable(DetailRect.RECT_FLAG);
                int i13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
                DetailRect.HMSSCAN_SDK_VALUE = i13;
                boolean z18 = i13 >= 2;
                if (z18) {
                    iM112311b = C27795w7.m112311b(iM112311b);
                }
                boolean z19 = bundle.getBoolean(DetailRect.RETURN_BITMAP, false);
                z12 = bundle.getBoolean(DetailRect.SCAN_NEW_UI, false);
                int i14 = bundle.getInt(DetailRect.SCAN_VIEWTYPE_FLAG, 0);
                z14 = bundle.getBoolean(DetailRect.SCAN_CAMERA_PERMISSION, true);
                boolean z21 = bundle.getBoolean(HmsScanBase.SCAN_GUIDE_FLAG, false);
                if (z12 && (objUnwrap instanceof Context)) {
                    try {
                        C27486g.m110596b((Context) objUnwrap);
                    } catch (ClassNotFoundException unused) {
                        C27718o4.m111789a(TAG, "ClassNotFoundException");
                    } catch (IllegalAccessException unused2) {
                        C27718o4.m111789a(TAG, "IllegalAccessException");
                    } catch (NoSuchMethodException unused3) {
                        C27718o4.m111789a(TAG, "NoSuchMethodException");
                    } catch (InvocationTargetException unused4) {
                        C27718o4.m111789a(TAG, "InvocationTargetException");
                    }
                }
                boolean z22 = z18;
                iObjectWrapper3 = iObjectWrapper2;
                i11 = i14;
                z13 = z19;
                z11 = z22;
                z15 = z21;
                z16 = z17;
                parcelable = parcelable2;
                i12 = iM112311b;
            }
            if (z16) {
                if (objUnwrap instanceof Context) {
                    if (z12) {
                        this.iRemoteViewDelegate = new ViewOnClickListenerC27570h((Context) objUnwrap, i12, iObjectWrapper3, z11, false, i11, z14, z15);
                    } else {
                        this.iRemoteViewDelegate = new BinderC27571i((Context) objUnwrap, i12, iObjectWrapper3, z11, true);
                    }
                }
            } else if (objUnwrap instanceof Context) {
                this.iRemoteViewDelegate = new BinderC27567e((Context) objUnwrap, i12, parcelable, iObjectWrapper3, z11, z13, !z12);
            }
            return this.iRemoteViewDelegate;
        }
        iObjectWrapper2 = ObjectWrapper.wrap(new Bundle());
        iObjectWrapper3 = iObjectWrapper2;
        i11 = 0;
        i12 = 0;
        z11 = false;
        z12 = false;
        z13 = false;
        z14 = true;
        z15 = false;
        if (z16) {
        }
        return this.iRemoteViewDelegate;
    }
}
