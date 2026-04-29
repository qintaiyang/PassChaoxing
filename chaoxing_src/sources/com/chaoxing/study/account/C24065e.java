package com.chaoxing.study.account;

import com.chaoxing.android.crypto.Plaintext;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.library.network.okhttp.interceptor.RequestInterceptor;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.secrets.Keys;
import de.C32535s;
import ge.InterfaceC33345h;
import ie.C33964j;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import mt.C37812b;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import org.json.JSONObject;
import p570f9.C32999e;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24065e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$a */
    public class a implements InterfaceC39534f<PassportResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90640a;

        public a(InterfaceC33345h interfaceC33345h) {
            this.f90640a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PassportResult> interfaceC39530d, Throwable th2) {
            this.f90640a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PassportResult> interfaceC39530d, C39533e0<PassportResult> c39533e0) {
            if (c39533e0.m160417g()) {
                if (c39533e0.m160413a() != null) {
                    this.f90640a.onResponse(c39533e0.m160413a());
                    return;
                } else {
                    this.f90640a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90640a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$b */
    public class b implements InterfaceC39534f<PassportResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90642a;

        public b(InterfaceC33345h interfaceC33345h) {
            this.f90642a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PassportResult> interfaceC39530d, Throwable th2) {
            this.f90642a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PassportResult> interfaceC39530d, C39533e0<PassportResult> c39533e0) {
            if (c39533e0.m160417g()) {
                if (c39533e0.m160413a() != null) {
                    this.f90642a.onResponse(c39533e0.m160413a());
                    return;
                } else {
                    this.f90642a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90642a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$c */
    public class c implements InterfaceC39534f<LoginResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90644a;

        public c(InterfaceC33345h interfaceC33345h) {
            this.f90644a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LoginResult> interfaceC39530d, Throwable th2) {
            this.f90644a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LoginResult> interfaceC39530d, C39533e0<LoginResult> c39533e0) {
            if (c39533e0.m160417g()) {
                LoginResult loginResultM160413a = c39533e0.m160413a();
                if (loginResultM160413a != null) {
                    this.f90644a.onResponse(loginResultM160413a);
                    return;
                } else {
                    this.f90644a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90644a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$d */
    public class d implements InterfaceC39534f<RequestCodeResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90646a;

        public d(InterfaceC33345h interfaceC33345h) {
            this.f90646a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<RequestCodeResult> interfaceC39530d, Throwable th2) {
            this.f90646a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<RequestCodeResult> interfaceC39530d, C39533e0<RequestCodeResult> c39533e0) {
            if (c39533e0.m160417g()) {
                RequestCodeResult requestCodeResultM160413a = c39533e0.m160413a();
                if (requestCodeResultM160413a != null) {
                    this.f90646a.onResponse(requestCodeResultM160413a);
                    return;
                } else {
                    this.f90646a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90646a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$e */
    public class e implements InterfaceC39534f<PassportResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90648a;

        public e(InterfaceC33345h interfaceC33345h) {
            this.f90648a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PassportResult> interfaceC39530d, Throwable th2) {
            this.f90648a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PassportResult> interfaceC39530d, C39533e0<PassportResult> c39533e0) {
            if (c39533e0.m160417g()) {
                PassportResult passportResultM160413a = c39533e0.m160413a();
                if (passportResultM160413a != null) {
                    this.f90648a.onResponse(passportResultM160413a);
                    return;
                } else {
                    this.f90648a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90648a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$f */
    public class f implements InterfaceC39534f<LoginResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90650a;

        public f(InterfaceC33345h interfaceC33345h) {
            this.f90650a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LoginResult> interfaceC39530d, Throwable th2) {
            this.f90650a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LoginResult> interfaceC39530d, C39533e0<LoginResult> c39533e0) {
            if (c39533e0.m160417g()) {
                LoginResult loginResultM160413a = c39533e0.m160413a();
                if (loginResultM160413a != null) {
                    this.f90650a.onResponse(loginResultM160413a);
                    return;
                } else {
                    this.f90650a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90650a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.e$g */
    public class g implements InterfaceC39534f<LoginResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f90652a;

        public g(InterfaceC33345h interfaceC33345h) {
            this.f90652a = interfaceC33345h;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LoginResult> interfaceC39530d, Throwable th2) {
            this.f90652a.onFailure(th2);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LoginResult> interfaceC39530d, C39533e0<LoginResult> c39533e0) {
            if (c39533e0.m160417g()) {
                LoginResult loginResultM160413a = c39533e0.m160413a();
                if (loginResultM160413a != null) {
                    this.f90652a.onResponse(loginResultM160413a);
                    return;
                } else {
                    this.f90652a.onFailure(new ApiDataEmptyException());
                    return;
                }
            }
            this.f90652a.onFailure(new ServerException(c39533e0.m160414b()));
        }
    }

    /* renamed from: a */
    public void m98087a(String str, String str2, InterfaceC33345h<LoginResult> interfaceC33345h) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            HttpUrl httpUrlBuild = HttpUrl.parse(str);
            if (!AccountManager.m97946E().m98012c0()) {
                httpUrlBuild = httpUrlBuild.newBuilder().addQueryParameter("puid", AccountManager.m97946E().m97969F().getPuid()).addQueryParameter("hddInfo", str2).addQueryParameter(C37812b.f139587j, str2.length() + "").build();
            }
            FormBody.Builder builder = new FormBody.Builder();
            if (!str2.isEmpty()) {
                builder.add("data", str2);
            }
            ((InterfaceC24069g) C32535s.m132431c("https://sso.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98103g(httpUrlBuild.toString(), builder.build()).mo160392i(new g(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: b */
    public void m98088b(InterfaceC33345h<LoginResult> interfaceC33345h, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = InterfaceC24071h.f90660e;
        }
        try {
            HttpUrl httpUrlBuild = HttpUrl.parse(str2);
            if (!AccountManager.m97946E().m98012c0()) {
                httpUrlBuild = httpUrlBuild.newBuilder().addQueryParameter("puid", AccountManager.m97946E().m97969F().getPuid()).addQueryParameter("hddInfo", str).addQueryParameter(C37812b.f139587j, str.length() + "").build();
            }
            FormBody.Builder builder = new FormBody.Builder();
            if (!str.isEmpty()) {
                builder.add("data", str);
            }
            ((InterfaceC24069g) C32535s.m132431c("https://sso.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98099c(httpUrlBuild.toString(), builder.build()).mo160392i(new f(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: d */
    public void m98090d(String str, String str2, String str3, String str4, int i11, InterfaceC33345h<PassportResult> interfaceC33345h) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C13436b.f46171h, str2);
            jSONObject.put("code", str4);
            ((InterfaceC24069g) C32535s.m132429a().m135166a(new C24060b0()).m135171f(15000L).m135177l(30000L).m135180o(30000L).m135168c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98098b(C32999e.m134103b(Keys.KEY_26.getBytes(StandardCharsets.UTF_8)).mo134099a(new Plaintext(jSONObject.toString())).getBytes_Base64(2), str, str3, i11, true, 1).mo160392i(new a(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: g */
    public void m98093g(Map<String, String> map, String str, InterfaceC33345h<PassportResult> interfaceC33345h) {
        try {
            HttpUrl httpUrl = HttpUrl.parse("https://fysso.chaoxing.com/sso/xstsso");
            if (str != null && !str.isEmpty()) {
                map.put("data", str);
            }
            ((InterfaceC24069g) C32535s.m132429a().m135171f(15000L).m135177l(30000L).m135180o(30000L).m135166a(new RequestInterceptor(RequestInterceptor.METHOD.POST, map)).m135168c(InterfaceC24071h.f90658c).m160426g(InterfaceC24069g.class)).m98101e(httpUrl.toString()).mo160392i(new e(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: c */
    public void m98089c(String str, String str2, InterfaceC33345h<LoginResult> interfaceC33345h) {
        try {
            HttpUrl httpUrl = HttpUrl.parse(str);
            FormBody.Builder builder = new FormBody.Builder();
            if (str2 != null && !str2.isEmpty()) {
                builder.add("data", str2);
            }
            ((InterfaceC24069g) C32535s.m132431c("https://sso.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98097a(httpUrl.toString(), builder.build()).mo160392i(new c(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: e */
    public void m98091e(String str, InterfaceC33345h<PassportResult> interfaceC33345h) {
        try {
            ((InterfaceC24069g) C32535s.m132429a().m135166a(new C24060b0()).m135171f(15000L).m135177l(30000L).m135180o(30000L).m135168c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98100d(str).mo160392i(new b(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }

    /* renamed from: f */
    public void m98092f(String str, String str2, String str3, InterfaceC33345h<RequestCodeResult> interfaceC33345h) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC24069g) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC24069g.class)).m98102f(str, str2, str3, jCurrentTimeMillis, C33964j.m137169c(str + Keys.KEY_27 + jCurrentTimeMillis)).mo160392i(new d(interfaceC33345h));
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC33345h.onFailure(th2);
        }
    }
}
