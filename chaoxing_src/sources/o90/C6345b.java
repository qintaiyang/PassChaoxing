package o90;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C6091a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import m90.C6253b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6345b {

    /* renamed from: b */
    public static Object f19566b = new Object();

    /* renamed from: a */
    public MSCSessionInfo f19567a = new MSCSessionInfo();

    /* renamed from: c */
    public synchronized byte[] m21166c(Context context, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPDownloadData;
        synchronized (f19566b) {
            String strM20782q = C6253b.m20782q(context, z895zVar);
            DebugLog.LogD("[MSPSession downloadData]enter time:" + System.currentTimeMillis());
            C6091a.m20441a("LastDataFlag", null);
            bArrQMSPDownloadData = MSC.QMSPDownloadData(strM20782q.getBytes(z895zVar.getParamEncoding()), this.f19567a);
            C6091a.m20441a("GetNotifyResult", null);
            StringBuilder sb = new StringBuilder();
            sb.append("[MSPSession downloadData]leavel:");
            sb.append(this.f19567a.errorcode);
            sb.append(",data len = ");
            sb.append(bArrQMSPDownloadData == null ? 0 : bArrQMSPDownloadData.length);
            DebugLog.LogD(sb.toString());
            int i9 = this.f19567a.errorcode;
            if (i9 != 0 || bArrQMSPDownloadData == null) {
                throw new SpeechError(i9);
            }
        }
        return bArrQMSPDownloadData;
    }

    /* renamed from: d */
    public synchronized byte[] m21167d(Context context, z895z z895zVar, String str) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPSearch;
        synchronized (f19566b) {
            String strM20782q = C6253b.m20782q(context, z895zVar);
            DebugLog.LogD("[MSPSession searchResult]enter time:" + System.currentTimeMillis());
            byte[] bytes = str.getBytes("utf-8");
            C6091a.m20441a("LastDataFlag", null);
            bArrQMSPSearch = MSC.QMSPSearch(strM20782q.getBytes(z895zVar.getParamEncoding()), bytes, this.f19567a);
            C6091a.m20441a("GetNotifyResult", null);
            StringBuilder sb = new StringBuilder();
            sb.append("[QMSPSearch searchResult]leavel:");
            sb.append(this.f19567a.errorcode);
            sb.append(",data len = ");
            sb.append(bArrQMSPSearch == null ? 0 : bArrQMSPSearch.length);
            DebugLog.LogD(sb.toString());
            int i9 = this.f19567a.errorcode;
            if (i9 != 0 || bArrQMSPSearch == null) {
                throw new SpeechError(i9);
            }
        }
        return bArrQMSPSearch;
    }

    /* renamed from: e */
    public synchronized byte[] m21168e(Context context, String str, byte[] bArr, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPUploadData;
        synchronized (f19566b) {
            String strM20782q = C6253b.m20782q(context, z895zVar);
            DebugLog.LogD("[MSPSession uploadData]enter time:" + System.currentTimeMillis());
            bArrQMSPUploadData = MSC.QMSPUploadData(str.getBytes(z895zVar.getParamEncoding()), bArr, bArr.length, strM20782q.getBytes("utf-8"), this.f19567a);
            StringBuilder sb = new StringBuilder();
            sb.append("[MSPSession uploaddData]leavel:");
            sb.append(this.f19567a.errorcode);
            sb.append(",data len = ");
            sb.append(bArrQMSPUploadData == null ? 0 : bArrQMSPUploadData.length);
            DebugLog.LogD(sb.toString());
            int i9 = this.f19567a.errorcode;
            if (i9 != 0 || bArrQMSPUploadData == null) {
                throw new SpeechError(i9);
            }
        }
        return bArrQMSPUploadData;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m21164a(Context context, String str, String str2, z895z z895zVar) throws SpeechError, IOException {
        byte[] bytes;
        synchronized (f19566b) {
            try {
                String strM20769d = C6253b.m20769d(context, z895zVar);
                if (!TextUtils.isEmpty(str)) {
                    bytes = str.getBytes("utf-8");
                } else if (context != null) {
                    String strM20768c = C6253b.m20768c(context);
                    bytes = TextUtils.isEmpty(strM20768c) ? null : strM20768c.getBytes(z895zVar.getParamEncoding());
                }
                try {
                    int iQMSPLogin = MSC.QMSPLogin(bytes, TextUtils.isEmpty(str2) ? null : str2.getBytes(z895zVar.getParamEncoding()), strM20769d.getBytes(z895zVar.getParamEncoding()));
                    DebugLog.LogD("[MSPLogin]ret:" + iQMSPLogin);
                    if (iQMSPLogin != 0) {
                        throw new SpeechError(iQMSPLogin);
                    }
                } catch (UnsatisfiedLinkError e10) {
                    DebugLog.LogE(e10);
                    throw new SpeechError(20021);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static boolean m21165b() {
        boolean z9 = false;
        if (!z895z.isEmpty()) {
            DebugLog.LogD("MscHandler is not empty while logout.");
            return false;
        }
        synchronized (f19566b) {
            if (MSC.QMSPLogOut() == 0) {
                z9 = true;
            }
        }
        return z9;
    }
}
