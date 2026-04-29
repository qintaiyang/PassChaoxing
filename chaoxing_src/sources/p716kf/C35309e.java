package p716kf;

import ae.C0133a;
import android.text.TextUtils;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24057a;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kf.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35309e {

    /* renamed from: d */
    public static C35309e f133323d;

    /* renamed from: e */
    public static HashMap<String, String> f133324e = new HashMap<>();

    /* renamed from: a */
    public String f133325a = InterfaceC35307c.f133319a;

    /* renamed from: b */
    public String f133326b = "";

    /* renamed from: c */
    public int f133327c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kf.e$a */
    public class a implements InterfaceC24057a {
        public a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            C35309e.this.f133326b = AccountManager.m97946E().m97969F().getFid();
            C35309e.this.m140625h();
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            C35309e.f133324e.clear();
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: d */
        public void mo31479d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kf.e$b */
    public class b extends AbstractC33340c<UserToken> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserToken mo879a(ResponseBody responseBody) throws IOException {
            try {
                return (UserToken) C0133a.m637b(responseBody.string(), UserToken.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: e */
    public static C35309e m140620e() {
        if (f133323d == null) {
            synchronized (C35309e.class) {
                try {
                    if (f133323d == null) {
                        f133323d = new C35309e();
                    }
                } finally {
                }
            }
        }
        return f133323d;
    }

    /* renamed from: c */
    public String m140621c() {
        return this.f133325a;
    }

    /* renamed from: d */
    public String m140622d() {
        return this.f133326b;
    }

    /* renamed from: f */
    public int m140623f() {
        return this.f133327c;
    }

    /* renamed from: h */
    public String m140625h() {
        String str;
        if (C33960f.m137127c(this.f133326b)) {
            this.f133326b = AccountManager.m97946E().m97969F().getFid();
        }
        if (C33960f.m137137m(this.f133326b)) {
            str = f133324e.get(this.f133327c + "_" + this.f133326b);
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            try {
                UserToken userTokenM160413a = ((InterfaceC35307c) C32535s.m132429a().m135176k(new b()).m135168c(m140621c()).m160426g(InterfaceC35307c.class)).m140615a().execute().m160413a();
                if (C33960f.m137137m(this.f133326b) && userTokenM160413a != null) {
                    f133324e.put(this.f133327c + "_" + this.f133326b, userTokenM160413a.get_token());
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (!C33960f.m137137m(this.f133326b)) {
            return "";
        }
        return f133324e.get(this.f133327c + "_" + this.f133326b);
    }

    /* renamed from: i */
    public void m140626i(String doMain) {
        this.f133325a = doMain;
    }

    /* renamed from: j */
    public void m140627j(String fid) {
        this.f133326b = fid;
    }

    /* renamed from: k */
    public void m140628k(int mirror) {
        this.f133327c = mirror;
    }

    public C35309e() {
        AccountManager.m97946E().m98021l(null, new a());
    }

    /* renamed from: g */
    public String m140624g(String fid, int mirror) {
        if (C33960f.m137137m(fid)) {
            return f133324e.get(mirror + "_" + fid);
        }
        return "";
    }
}
