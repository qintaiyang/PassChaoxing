package p370v2;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC3934w;
import com.alipay.android.phone.mrpc.core.C3909aa;
import com.alipay.android.phone.mrpc.core.C3919h;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7420c implements InterfaceC7418a {

    /* renamed from: d */
    public static C7420c f23087d;

    /* renamed from: e */
    public static DataReportResult f23088e;

    /* renamed from: a */
    public AbstractC3934w f23089a;

    /* renamed from: b */
    public BugTrackMessageService f23090b;

    /* renamed from: c */
    public DataReportService f23091c;

    @Override // p370v2.InterfaceC7418a
    /* renamed from: a */
    public DataReportResult mo24854a(DataReportRequest dataReportRequest) throws InterruptedException {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f23091c != null) {
            f23088e = null;
            new Thread(new RunnableC7419b(this, dataReportRequest)).start();
            for (int i9 = 300000; f23088e == null && i9 >= 0; i9 -= 50) {
                Thread.sleep(50L);
            }
        }
        return f23088e;
    }

    /* renamed from: e */
    public static synchronized C7420c m24858e(Context context, String str) {
        try {
            if (f23087d == null) {
                f23087d = new C7420c(context, str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23087d;
    }

    public C7420c(Context context, String str) {
        this.f23089a = null;
        this.f23090b = null;
        this.f23091c = null;
        C3909aa c3909aa = new C3909aa();
        c3909aa.m8513a(str);
        C3919h c3919h = new C3919h(context);
        this.f23089a = c3919h;
        this.f23090b = (BugTrackMessageService) c3919h.mo8535a(BugTrackMessageService.class, c3909aa);
        this.f23091c = (DataReportService) this.f23089a.mo8535a(DataReportService.class, c3909aa);
    }

    @Override // p370v2.InterfaceC7418a
    public boolean logCollect(String str) {
        BugTrackMessageService bugTrackMessageService;
        String strLogCollect;
        if (C6671a.m22033d(str) || (bugTrackMessageService = this.f23090b) == null) {
            return false;
        }
        try {
            strLogCollect = bugTrackMessageService.logCollect(C6671a.m22040k(str));
        } catch (Throwable unused) {
            strLogCollect = null;
        }
        if (C6671a.m22033d(strLogCollect)) {
            return false;
        }
        return ((Boolean) new JSONObject(strLogCollect).get("success")).booleanValue();
    }
}
