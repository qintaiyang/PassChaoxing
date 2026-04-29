package o90;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import m90.C37701b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C38121b {

    /* renamed from: b */
    public static Object f140731b = new Object();

    /* renamed from: a */
    public MSCSessionInfo f140732a = new MSCSessionInfo();

    /* renamed from: c */
    public synchronized byte[] m156911c(Context context, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPDownloadData;
        synchronized (f140731b) {
            String strM154873q = C37701b.m154873q(context, z895zVar);
            DebugLog.LogD("[MSPSession downloadData]enter time:" + System.currentTimeMillis());
            C35111a.m139290a("LastDataFlag", null);
            bArrQMSPDownloadData = MSC.QMSPDownloadData(strM154873q.getBytes(z895zVar.getParamEncoding()), this.f140732a);
            C35111a.m139290a("GetNotifyResult", null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[MSPSession downloadData]leavel:");
            sb2.append(this.f140732a.errorcode);
            sb2.append(",data len = ");
            sb2.append(bArrQMSPDownloadData == null ? 0 : bArrQMSPDownloadData.length);
            DebugLog.LogD(sb2.toString());
            int i11 = this.f140732a.errorcode;
            if (i11 != 0 || bArrQMSPDownloadData == null) {
                throw new SpeechError(i11);
            }
        }
        return bArrQMSPDownloadData;
    }

    /* renamed from: d */
    public synchronized byte[] m156912d(Context context, z895z z895zVar, String str) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPSearch;
        synchronized (f140731b) {
            String strM154873q = C37701b.m154873q(context, z895zVar);
            DebugLog.LogD("[MSPSession searchResult]enter time:" + System.currentTimeMillis());
            byte[] bytes = str.getBytes("utf-8");
            C35111a.m139290a("LastDataFlag", null);
            bArrQMSPSearch = MSC.QMSPSearch(strM154873q.getBytes(z895zVar.getParamEncoding()), bytes, this.f140732a);
            C35111a.m139290a("GetNotifyResult", null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[QMSPSearch searchResult]leavel:");
            sb2.append(this.f140732a.errorcode);
            sb2.append(",data len = ");
            sb2.append(bArrQMSPSearch == null ? 0 : bArrQMSPSearch.length);
            DebugLog.LogD(sb2.toString());
            int i11 = this.f140732a.errorcode;
            if (i11 != 0 || bArrQMSPSearch == null) {
                throw new SpeechError(i11);
            }
        }
        return bArrQMSPSearch;
    }

    /* renamed from: e */
    public synchronized byte[] m156913e(Context context, String str, byte[] bArr, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bArrQMSPUploadData;
        synchronized (f140731b) {
            String strM154873q = C37701b.m154873q(context, z895zVar);
            DebugLog.LogD("[MSPSession uploadData]enter time:" + System.currentTimeMillis());
            bArrQMSPUploadData = MSC.QMSPUploadData(str.getBytes(z895zVar.getParamEncoding()), bArr, bArr.length, strM154873q.getBytes("utf-8"), this.f140732a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[MSPSession uploaddData]leavel:");
            sb2.append(this.f140732a.errorcode);
            sb2.append(",data len = ");
            sb2.append(bArrQMSPUploadData == null ? 0 : bArrQMSPUploadData.length);
            DebugLog.LogD(sb2.toString());
            int i11 = this.f140732a.errorcode;
            if (i11 != 0 || bArrQMSPUploadData == null) {
                throw new SpeechError(i11);
            }
        }
        return bArrQMSPUploadData;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m156909a(Context context, String str, String str2, z895z z895zVar) throws SpeechError, IOException {
        byte[] bytes;
        synchronized (f140731b) {
            try {
                String strM154860d = C37701b.m154860d(context, z895zVar);
                if (!TextUtils.isEmpty(str)) {
                    bytes = str.getBytes("utf-8");
                } else if (context != null) {
                    String strM154859c = C37701b.m154859c(context);
                    bytes = TextUtils.isEmpty(strM154859c) ? null : strM154859c.getBytes(z895zVar.getParamEncoding());
                }
                try {
                    int iQMSPLogin = MSC.QMSPLogin(bytes, TextUtils.isEmpty(str2) ? null : str2.getBytes(z895zVar.getParamEncoding()), strM154860d.getBytes(z895zVar.getParamEncoding()));
                    DebugLog.LogD("[MSPLogin]ret:" + iQMSPLogin);
                    if (iQMSPLogin != 0) {
                        throw new SpeechError(iQMSPLogin);
                    }
                } catch (UnsatisfiedLinkError e11) {
                    DebugLog.LogE(e11);
                    throw new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static boolean m156910b() {
        boolean z11 = false;
        if (!z895z.isEmpty()) {
            DebugLog.LogD("MscHandler is not empty while logout.");
            return false;
        }
        synchronized (f140731b) {
            if (MSC.QMSPLogOut() == 0) {
                z11 = true;
            }
        }
        return z11;
    }
}
