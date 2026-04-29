package p587fw;

import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.statistics.dao.StatisticInfo;
import com.fanzhou.task.InterfaceC26057a;
import gw.C33419c;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33169a {

    /* renamed from: e */
    public static C33169a f127513e;

    /* renamed from: a */
    public Context f127514a;

    /* renamed from: b */
    public C33170b f127515b;

    /* renamed from: c */
    public a f127516c = new a();

    /* renamed from: d */
    public C33419c f127517d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fw.a$a */
    public class a implements InterfaceC26057a {
        public a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || !(obj instanceof StatisticInfo)) {
                return;
            }
            C33169a.this.f127517d.m135384a(((StatisticInfo) obj).getId());
            C33169a.this.m134770f();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* renamed from: c */
    public static synchronized C33169a m134766c(Context context) {
        try {
            if (f127513e == null) {
                f127513e = new C33169a(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f127513e;
    }

    /* renamed from: b */
    public void m134767b(Context context, StatisticInfo statisticInfo) {
        this.f127517d.m135389g(statisticInfo);
        m134770f();
    }

    /* renamed from: f */
    public void m134770f() {
        if (C33960f.m137136l(this.f127514a)) {
            m134771g(this.f127517d.m135387d(m134768d(), m134769e()));
        }
    }

    /* renamed from: g */
    public void m134771g(StatisticInfo statisticInfo) {
        C33170b c33170b = this.f127515b;
        if ((c33170b == null || c33170b.m106461l()) && statisticInfo != null) {
            C33170b c33170b2 = new C33170b(this.f127514a.getApplicationContext());
            this.f127515b = c33170b2;
            c33170b2.m134775x(this.f127516c);
            this.f127515b.m106456f(statisticInfo);
        }
    }

    public C33169a(Context context) {
        this.f127514a = context;
        this.f127517d = C33419c.m135383e(context.getApplicationContext());
    }

    /* renamed from: d */
    public String m134768d() {
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (fid != null) {
            return fid;
        }
        return "";
    }

    /* renamed from: e */
    public String m134769e() {
        return AccountManager.m97946E().m97969F().getUid();
    }
}
