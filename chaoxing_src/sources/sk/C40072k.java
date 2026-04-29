package sk;

import android.content.Context;
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.datarepository.WiFiDataBase;
import com.chaoxing.study.account.AccountManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40072k {

    /* renamed from: c */
    public static C40072k f146066c;

    /* renamed from: a */
    public WiFiDataBase f146067a;

    /* renamed from: b */
    public AccountManager f146068b = AccountManager.m97946E();

    /* renamed from: d */
    public static C40072k m162909d(Context context) {
        if (f146066c == null) {
            synchronized (C40072k.class) {
                try {
                    if (f146066c == null) {
                        f146066c = new C40072k(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f146066c;
    }

    /* renamed from: a */
    public int m162910a(long id2) {
        return this.f146067a.mo79070j().mo160559a(id2, this.f146068b.m97969F().getPuid());
    }

    /* renamed from: b */
    public int m162911b(long bindRemindId) {
        return this.f146067a.mo79069i().mo160555e(bindRemindId);
    }

    /* renamed from: c */
    public RemindInfo m162912c(long id2) {
        return this.f146067a.mo79070j().mo160562d(id2, this.f146068b.m97969F().getPuid());
    }

    /* renamed from: e */
    public RemindConfig m162913e(long id2) {
        return this.f146067a.mo79069i().mo160551a(id2);
    }

    /* renamed from: f */
    public RemindInfo m162914f(long id2) {
        return this.f146067a.mo79069i().mo160552b(id2, this.f146068b.m97969F().getPuid());
    }

    /* renamed from: g */
    public List<RemindInfo> m162915g(String puid) {
        return this.f146067a.mo79070j().mo160560b(puid);
    }

    /* renamed from: h */
    public long m162916h(RemindInfo remindInfo) {
        return this.f146067a.mo79070j().mo160563e(remindInfo);
    }

    /* renamed from: i */
    public long m162917i(RemindConfig remindConfig) {
        return this.f146067a.mo79069i().mo160553c(remindConfig);
    }

    /* renamed from: j */
    public int m162918j(RemindInfo remindInfo) {
        return this.f146067a.mo79070j().mo160561c(remindInfo);
    }

    /* renamed from: k */
    public int m162919k(RemindConfig remindConfig) {
        return this.f146067a.mo79069i().mo160554d(remindConfig);
    }

    public C40072k(Context context) {
        this.f146067a = WiFiDataBase.m79068h(context.getApplicationContext());
    }
}
