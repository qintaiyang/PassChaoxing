package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.p317ml.scan.HmsScanFrame;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27809y3;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C27481b {

    /* renamed from: a */
    private static volatile IRemoteHmsDecoderDelegate f103425a = null;

    /* renamed from: b */
    private static final String f103426b = "b";

    /* JADX WARN: Removed duplicated region for block: B:40:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HmsScan[] m110581a(Context context, MLFrame mLFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        HmsScan[] hmsScanArrDetectWithByteBuffer;
        int i11;
        C27718o4.m111794d("scankit mul", "start detectForHmsDector");
        HmsScan[] hmsScanArr = new HmsScan[0];
        if (f103425a == null) {
            IRemoteCreator iRemoteCreatorM110597c = C27486g.m110597c(context);
            if (iRemoteCreatorM110597c != null) {
                try {
                    f103425a = iRemoteCreatorM110597c.newRemoteHmsDecoderDelegate();
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
                if (f103425a != null) {
                }
            }
        } else if (f103425a != null) {
            try {
                DetailRect detailRect = mLFrame.acquireProperty() != null ? new DetailRect(mLFrame.acquireProperty().getWidth(), mLFrame.acquireProperty().getHeight()) : new DetailRect();
                Bundle bundle = new Bundle();
                if (hmsScanAnalyzerOptions != null && (i11 = hmsScanAnalyzerOptions.mode) != 0) {
                    bundle.putInt(DetailRect.FORMAT_FLAG, i11);
                    bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                }
                bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
                bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
                bundle.putAll(C27809y3.m112416a(context));
                if (mLFrame.readBitmap() != null) {
                    C27718o4.m111794d("scankit mul", "end detectForHmsDector");
                    hmsScanArrDetectWithByteBuffer = f103425a.decodeInBitmap(detailRect, ObjectWrapper.wrap(mLFrame.readBitmap()), ObjectWrapper.wrap(bundle));
                } else {
                    hmsScanArrDetectWithByteBuffer = f103425a.detectWithByteBuffer(detailRect, ObjectWrapper.wrap(mLFrame.acquireGrayByteBuffer()), ObjectWrapper.wrap(bundle));
                }
                C27485f.m110588a(hmsScanArrDetectWithByteBuffer);
                if (C27486g.m110595a()) {
                    IRemoteCreator iRemoteCreatorM110597c2 = C27486g.m110597c(context);
                    if (iRemoteCreatorM110597c2 != null) {
                        try {
                            f103425a = iRemoteCreatorM110597c2.newRemoteHmsDecoderDelegate();
                        } catch (RemoteException unused2) {
                            C27718o4.m111792b(f103426b, "RemoteException");
                        }
                        C27718o4.m111794d("scankit mul", "iRemoteDecoderDelegate rollback");
                        hmsScanArrDetectWithByteBuffer = mLFrame.readBitmap() != null ? f103425a.decodeInBitmap(detailRect, ObjectWrapper.wrap(mLFrame.readBitmap()), ObjectWrapper.wrap(bundle)) : f103425a.detectWithByteBuffer(detailRect, ObjectWrapper.wrap(mLFrame.acquireGrayByteBuffer()), ObjectWrapper.wrap(bundle));
                        if (hmsScanArrDetectWithByteBuffer == null) {
                        }
                    }
                } else if (hmsScanArrDetectWithByteBuffer == null) {
                    return hmsScanArrDetectWithByteBuffer;
                }
            } catch (RemoteException unused3) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }
        return hmsScanArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HmsScan[] m110580a(Context context, HmsScanFrame hmsScanFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        HmsScan[] hmsScanArrDetectWithByteBuffer;
        HmsScan[] hmsScanArrDetectWithByteBuffer2;
        C27718o4.m111794d("scankit mul", "start detectForHmsDector");
        HmsScan[] hmsScanArr = new HmsScan[0];
        if (f103425a == null) {
            IRemoteCreator iRemoteCreatorM110597c = C27486g.m110597c(context);
            if (iRemoteCreatorM110597c != null) {
                try {
                    f103425a = iRemoteCreatorM110597c.newRemoteHmsDecoderDelegate();
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
                if (f103425a != null) {
                }
            }
        } else if (f103425a != null) {
            try {
                DetailRect detailRect = new DetailRect(hmsScanFrame.getWidth(), hmsScanFrame.getHeight());
                Bundle bundle = new Bundle();
                if (hmsScanAnalyzerOptions != null) {
                    bundle.putInt(DetailRect.FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
                    bundle.putBoolean(DetailRect.PARSE_RESULT, hmsScanAnalyzerOptions.parseResult);
                    bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
                }
                bundle.putBoolean(DetailRect.SUPPORT_ROLLBACK, C27486g.f103438c);
                bundle.putBoolean(DetailRect.USE_APK, C27486g.f103436a);
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putBoolean(DetailRect.NEW_VERSION, true);
                bundle.putString(DetailRect.CP_PACKAGE, C27809y3.m112419b(context));
                bundle.putAll(C27809y3.m112416a(context));
                if (hmsScanFrame.getBitmap() != null) {
                    C27718o4.m111794d("scankit mul", "end detectForHmsDector");
                    hmsScanArrDetectWithByteBuffer = f103425a.decodeInBitmap(detailRect, ObjectWrapper.wrap(hmsScanFrame.getBitmap()), ObjectWrapper.wrap(bundle));
                } else {
                    hmsScanArrDetectWithByteBuffer = f103425a.detectWithByteBuffer(detailRect, ObjectWrapper.wrap(ByteBuffer.wrap(hmsScanFrame.getYuvImage().getYuvData())), ObjectWrapper.wrap(bundle));
                }
                C27485f.m110588a(hmsScanArrDetectWithByteBuffer);
                if (C27486g.m110595a()) {
                    IRemoteCreator iRemoteCreatorM110597c2 = C27486g.m110597c(context);
                    if (iRemoteCreatorM110597c2 != null) {
                        try {
                            f103425a = iRemoteCreatorM110597c2.newRemoteHmsDecoderDelegate();
                        } catch (RemoteException unused2) {
                            C27718o4.m111792b(f103426b, "RemoteException");
                        }
                        C27718o4.m111794d("scankit mul", "iRemoteDecoderDelegate rollback");
                        if (hmsScanFrame.getBitmap() != null) {
                            hmsScanArrDetectWithByteBuffer2 = f103425a.decodeInBitmap(detailRect, ObjectWrapper.wrap(hmsScanFrame.getBitmap()), ObjectWrapper.wrap(bundle));
                        } else {
                            hmsScanArrDetectWithByteBuffer2 = f103425a.detectWithByteBuffer(detailRect, ObjectWrapper.wrap(ByteBuffer.wrap(hmsScanFrame.getYuvImage().getYuvData())), ObjectWrapper.wrap(bundle));
                        }
                        hmsScanArrDetectWithByteBuffer = hmsScanArrDetectWithByteBuffer2;
                        if (hmsScanArrDetectWithByteBuffer == null) {
                        }
                    }
                } else if (hmsScanArrDetectWithByteBuffer == null) {
                    return hmsScanArrDetectWithByteBuffer;
                }
            } catch (RemoteException unused3) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }
        return hmsScanArr;
    }
}
