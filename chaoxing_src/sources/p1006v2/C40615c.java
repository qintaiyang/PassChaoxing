package p1006v2;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC4460w;
import com.alipay.android.phone.mrpc.core.C4435aa;
import com.alipay.android.phone.mrpc.core.C4445h;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40615c implements InterfaceC40613a {

    /* renamed from: d */
    public static C40615c f148129d;

    /* renamed from: e */
    public static DataReportResult f148130e;

    /* renamed from: a */
    public AbstractC4460w f148131a;

    /* renamed from: b */
    public BugTrackMessageService f148132b;

    /* renamed from: c */
    public DataReportService f148133c;

    @Override // p1006v2.InterfaceC40613a
    /* renamed from: a */
    public DataReportResult mo165250a(DataReportRequest dataReportRequest) throws InterruptedException {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f148133c != null) {
            f148130e = null;
            new Thread(new RunnableC40614b(this, dataReportRequest)).start();
            for (int i11 = 300000; f148130e == null && i11 >= 0; i11 -= 50) {
                Thread.sleep(50L);
            }
        }
        return f148130e;
    }

    /* renamed from: e */
    public static synchronized C40615c m165254e(Context context, String str) {
        try {
            if (f148129d == null) {
                f148129d = new C40615c(context, str);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f148129d;
    }

    public C40615c(Context context, String str) {
        this.f148131a = null;
        this.f148132b = null;
        this.f148133c = null;
        C4435aa c4435aa = new C4435aa();
        c4435aa.m11795a(str);
        C4445h c4445h = new C4445h(context);
        this.f148131a = c4445h;
        this.f148132b = (BugTrackMessageService) c4445h.mo11817a(BugTrackMessageService.class, c4435aa);
        this.f148133c = (DataReportService) this.f148131a.mo11817a(DataReportService.class, c4435aa);
    }

    @Override // p1006v2.InterfaceC40613a
    public boolean logCollect(String str) {
        BugTrackMessageService bugTrackMessageService;
        String strLogCollect;
        if (C39171a.m159571d(str) || (bugTrackMessageService = this.f148132b) == null) {
            return false;
        }
        try {
            strLogCollect = bugTrackMessageService.logCollect(C39171a.m159578k(str));
        } catch (Throwable unused) {
            strLogCollect = null;
        }
        if (C39171a.m159571d(strLogCollect)) {
            return false;
        }
        return ((Boolean) new JSONObject(strLogCollect).get("success")).booleanValue();
    }
}
