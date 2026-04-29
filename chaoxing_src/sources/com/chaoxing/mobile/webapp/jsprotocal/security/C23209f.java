package com.chaoxing.mobile.webapp.jsprotocal.security;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.webapp.jsprotocal.security.DomainData;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import p011aa.C0117a;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p540e9.SharedPreferencesC32779b;
import p570f9.C32999e;
import p678j9.C35095f;
import p684jg.InterfaceC35144c;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23209f {

    /* renamed from: k */
    public static final String f85621k = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA29cSXHqEsRaEcefBdZ+F\ndWbOGgSwHG9at1umDtTBriHCA4MCUg74MgmrS4YUVnQjWs64y2P5vagDKNi9vWVR\nbIisb6i5XGD+sb7sEa9btyDElSH7CbWyDi1U/mCvpUMggzA+Pb4ABGpQqqBfHoIV\nXpBug0JBlvTXQdaoahXBN3K2Jq1kKVg37AmJ3clVKyDUuh2vp7hPm7jOPVcIJLPE\nieekKjpZCfOPclBEAba/uPwTlOXu/meLgkIBp373lzNrCKr2itea+w/mvrHFcKyw\n6dkktweh4/Ri8vjh3/I60ZhXMlsKzZ6GEkkdKP5WxZWQmbwk6nbfVj/gulaJn5is\nPwIDAQAB\n";

    /* renamed from: l */
    public static volatile C23209f f85622l = null;

    /* renamed from: m */
    public static final String f85623m = "q@Mx1mUm3P#p9u(*&^";

    /* renamed from: n */
    public static final String f85624n = "ZrCrNWlM5K1X8HGw";

    /* renamed from: q */
    public static final String f85627q = "/mooc-ans/hello.html";

    /* renamed from: a */
    public SslResult f85630a;

    /* renamed from: b */
    public int f85631b = -1;

    /* renamed from: c */
    public final Random f85632c = new Random();

    /* renamed from: d */
    public final int f85633d = 20000;

    /* renamed from: e */
    public long f85634e = 0;

    /* renamed from: f */
    public int f85635f = 0;

    /* renamed from: g */
    public final String f85636g = "cert_config";

    /* renamed from: h */
    public final String f85637h = "cert_key";

    /* renamed from: i */
    public boolean f85638i = false;

    /* renamed from: j */
    public static final Pattern f85620j = Pattern.compile("^([a-zA-Z0-9-]+\\.)*chaoxing\\.com$", 2);

    /* renamed from: o */
    public static String f85625o = "";

    /* renamed from: p */
    public static String f85626p = "";

    /* renamed from: r */
    public static final Handler f85628r = new Handler(Looper.getMainLooper());

    /* renamed from: s */
    public static final AtomicBoolean f85629s = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$a */
    public class a implements Observer<CallData<SslResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f85639a;

        /* renamed from: b */
        public final /* synthetic */ String f85640b;

        /* renamed from: c */
        public final /* synthetic */ MediatorLiveData f85641c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$a$a, reason: collision with other inner class name */
        public class RunnableC42166a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42166a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23209f.this.m93055C(C23209f.f85626p, a.this.f85640b + a.this.f85639a + C23209f.f85627q);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$domain, final String val$scheme, final MediatorLiveData val$liveData) {
            this.f85639a = val$domain;
            this.f85640b = val$scheme;
            this.f85641c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CallData<SslResult> callData) {
            C23209f.f85629s.set(false);
            if (callData != null && callData.isSuccess()) {
                if (callData.getData().getRealStatus() == 1) {
                    C23209f.this.f85630a = callData.getData();
                    C23209f.this.f85630a.setCheckCount(C23209f.m93041j(C23209f.this));
                    C23209f.this.f85634e = System.currentTimeMillis();
                    C23209f c23209f = C23209f.this;
                    c23209f.f85631b = c23209f.f85632c.nextInt(10000) + 20000;
                } else {
                    if (C23209f.this.f85630a == null) {
                        C23209f.this.f85630a = callData.getData();
                    }
                    if (callData.getData().getRealStatus() == 3 && !C23209f.this.f85638i) {
                        C23209f.this.m93054B(this.f85639a, this.f85640b, callData.getData());
                    } else {
                        C23209f.f85628r.postDelayed(new RunnableC42166a(), C23470c.f86893b);
                        C23209f.this.f85630a.setRealStatus(callData.getData().getRealStatus());
                        C23209f.this.f85630a.setExtra(callData.getData().getExtra());
                    }
                }
                this.f85641c.postValue(C23209f.this.f85630a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$b */
    public class b implements InterfaceC40499d<SslResult> {
        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(SslResult sslResult) {
            if (sslResult == null || sslResult.getRealStatus() != 1) {
                return;
            }
            C23209f.this.f85630a = sslResult;
            C23209f.this.f85630a.setCheckCount(C23209f.m93041j(C23209f.this));
            C23209f.this.f85634e = System.currentTimeMillis();
            C23209f c23209f = C23209f.this;
            c23209f.f85631b = c23209f.f85632c.nextInt(10000) + 20000;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$c */
    public class c implements InterfaceC40498c<SslResult> {

        /* renamed from: a */
        public final /* synthetic */ String f85644a;

        /* renamed from: b */
        public final /* synthetic */ String f85645b;

        public c(final String val$signPublicKey, final String val$url) {
            this.f85644a = val$signPublicKey;
            this.f85645b = val$url;
        }

        /* renamed from: a */
        public SslResult m93063a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SslResult sslResultM93030a = C23207d.m93030a(this.f85644a, this.f85645b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sslResultM93030a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ SslResult doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SslResult sslResultM93063a = m93063a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sslResultM93063a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$d */
    public class d implements InterfaceC40499d<SslResult> {

        /* renamed from: a */
        public final /* synthetic */ String f85647a;

        /* renamed from: b */
        public final /* synthetic */ String f85648b;

        /* renamed from: c */
        public final /* synthetic */ SslResult f85649c;

        public d(final String val$scheme, final String val$domain, final SslResult val$finalSslResult) {
            this.f85647a = val$scheme;
            this.f85648b = val$domain;
            this.f85649c = val$finalSslResult;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f85649c.setRealStatus(C23209f.this.m93058w());
            this.f85649c.setExtra("证书更新接口异常-" + tr2.getMessage());
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(SslResult result) {
            if (result.getRealStatus() == 1) {
                C23209f.this.f85630a = result;
                SharedPreferencesC32779b.m133260k(C8104e.m30969l().m30979m(), "cert_config").edit().putString("cert_key_.chaoxing.com", C40262a.m163454g(result.getSecurityData())).apply();
                String unused = C23209f.f85625o = result.getSecurityData().getFirstLevelDomain();
                String unused2 = C23209f.f85626p = result.getSecurityData().getPublicKey();
            } else {
                if (C23209f.this.f85630a == null) {
                    C23209f.this.f85630a = new SslResult();
                }
                C23209f.this.f85630a.setRealStatus(result.getRealStatus());
                C23209f.this.f85630a.setExtra(result.getExtra());
            }
            if (C23209f.this.f85630a.getRealStatus() != 1 && !C23209f.this.f85638i) {
                C23209f.f85628r.removeCallbacksAndMessages(null);
                C23209f.this.m93057u(this.f85647a, this.f85648b, result);
            }
            C23209f.this.f85638i = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$e */
    public class e implements InterfaceC40498c<SslResult> {

        /* renamed from: a */
        public final /* synthetic */ String f85651a;

        /* renamed from: b */
        public final /* synthetic */ String f85652b;

        /* renamed from: c */
        public final /* synthetic */ SslResult f85653c;

        public e(final String val$scheme, final String val$domain, final SslResult val$finalSslResult) {
            this.f85651a = val$scheme;
            this.f85652b = val$domain;
            this.f85653c = val$finalSslResult;
        }

        /* renamed from: a */
        public SslResult m93065a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<DataModel<String>> c39533e0Execute = ((InterfaceC35144c) C35095f.m139223e(this.f85651a + this.f85652b).m140462o(InterfaceC35144c.class)).m139424k(this.f85652b, System.currentTimeMillis() + "", "", C5668m.m18904c(System.currentTimeMillis() + "&" + C23209f.f85623m)).execute();
                if (!c39533e0Execute.m160417g()) {
                    this.f85653c.setRealStatus(C23209f.this.m93058w());
                    this.f85653c.setExtra("4-3");
                } else if (c39533e0Execute.m160413a() == null || c39533e0Execute.m160413a().getResult() != 1) {
                    this.f85653c.setRealStatus(4);
                    this.f85653c.setExtra("4-2");
                } else {
                    DomainData domainData = (DomainData) C40262a.m163448a(C32999e.m134102a(C23209f.f85624n.getBytes()).mo134098a(Ciphertext.create_base64(c39533e0Execute.m160413a().getData(), 2)).getBytesString(), DomainData.class);
                    if (domainData == null || domainData.getList().isEmpty()) {
                        this.f85653c.setRealStatus(4);
                        this.f85653c.setExtra("4-1");
                    } else {
                        DomainData.SecurityData securityData = domainData.getList().get(0);
                        SslResult sslResultM93030a = C23207d.m93030a(securityData.getPublicKey(), this.f85651a + this.f85652b + C23209f.f85627q);
                        if (sslResultM93030a.getRealStatus() == 1) {
                            this.f85653c.setRealStatus(sslResultM93030a.getRealStatus());
                            this.f85653c.setExtra(sslResultM93030a.getExtra());
                            this.f85653c.setCheckCount(C23209f.m93041j(C23209f.this));
                        }
                        this.f85653c.setSecurityData(securityData);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f85653c.setRealStatus(C23209f.this.m93058w());
                this.f85653c.setExtra("4-4");
            }
            SslResult sslResult = this.f85653c;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sslResult;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ SslResult doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SslResult sslResultM93065a = m93065a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sslResultM93065a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.f$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$domain;
        final /* synthetic */ SslResult val$result;
        final /* synthetic */ String val$scheme;

        public f(final String val$scheme, final String val$domain, final SslResult val$result) {
            this.val$scheme = val$scheme;
            this.val$domain = val$domain;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23209f.this.m93053A(this.val$scheme, this.val$domain, this.val$result);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ int m93041j(C23209f c23209f) {
        int i11 = c23209f.f85635f + 1;
        c23209f.f85635f = i11;
        return i11;
    }

    /* renamed from: v */
    public static C23209f m93051v() {
        if (f85622l == null) {
            synchronized (C23209f.class) {
                try {
                    if (f85622l == null) {
                        f85622l = new C23209f();
                    }
                } finally {
                }
            }
        }
        return f85622l;
    }

    /* renamed from: A */
    public final void m93053A(String scheme, String domain, SslResult sslResult) {
        if (sslResult == null) {
            sslResult = new SslResult();
        }
        C40496a.m164886b().mo31222a(new e(scheme, domain, sslResult)).mo31205b(new d(scheme, domain, sslResult));
    }

    /* renamed from: t */
    public LiveData<SslResult> m93056t(Fragment fragment, String url) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final String host = Uri.parse(url).getHost();
        if (m93059y()) {
            AtomicBoolean atomicBoolean = f85629s;
            if (atomicBoolean.compareAndSet(false, true)) {
                atomicBoolean.set(true);
                final String str = "https://";
                mediatorLiveData.addSource(C40729a.m165576b(new InterfaceC40731c() { // from class: com.chaoxing.mobile.webapp.jsprotocal.security.e
                    @Override // p1015vd.InterfaceC40731c
                    public final Object doInBackground() {
                        return C23207d.m93030a(C23209f.f85626p, str + host + C23209f.f85627q);
                    }
                }).execute(), new a(host, "https://", mediatorLiveData));
                return mediatorLiveData;
            }
        }
        if (this.f85630a == null) {
            SslResult sslResult = new SslResult();
            this.f85630a = sslResult;
            sslResult.setRealStatus(5);
            this.f85630a.setExtra("5--1");
        }
        mediatorLiveData.postValue(this.f85630a);
        return mediatorLiveData;
    }

    /* renamed from: u */
    public final void m93057u(String scheme, String domain, SslResult result) {
        f85628r.postDelayed(new f(scheme, domain, result), 10000L);
    }

    /* renamed from: w */
    public final int m93058w() {
        SslResult sslResult = this.f85630a;
        if (sslResult == null) {
            return -1;
        }
        return sslResult.getRealStatus();
    }

    /* renamed from: y */
    public final boolean m93059y() {
        return this.f85631b == -1 || System.currentTimeMillis() - this.f85634e > ((long) this.f85631b);
    }

    /* renamed from: z */
    public void m93060z() {
        f85626p = "";
        f85625o = "";
        this.f85631b = -1;
        this.f85634e = 0L;
        this.f85630a = null;
        f85629s.set(false);
        f85622l = null;
        this.f85638i = false;
        this.f85635f = 0;
        C6335d.m22919d().m23008u().mo22909i("WebSignHelper", " release");
    }

    public C23209f() {
        String string = SharedPreferencesC32779b.m133260k(C8104e.m30969l().m30979m(), "cert_config").getString("cert_key_.chaoxing.com", "");
        if (!C0117a.m583e(string) && !"null".equals(string)) {
            DomainData.SecurityData securityData = (DomainData.SecurityData) C40262a.m163448a(string, DomainData.SecurityData.class);
            if (securityData != null) {
                f85625o = securityData.getFirstLevelDomain();
                f85626p = securityData.getPublicKey();
                return;
            }
            return;
        }
        f85626p = f85621k;
        f85625o = ".chaoxing.com";
        DomainData.SecurityData securityData2 = new DomainData.SecurityData();
        securityData2.setFirstLevelDomain(f85625o);
        securityData2.setPublicKey(f85626p);
        SharedPreferencesC32779b.m133260k(C8104e.m30969l().m30979m(), "cert_config").edit().putString("cert_key_.chaoxing.com", C40262a.m163454g(securityData2)).apply();
    }

    /* renamed from: x */
    public static boolean m93052x(String urlString) {
        String host = Uri.parse(urlString).getHost();
        return f85620j.matcher(host.substring(host.lastIndexOf(46, host.lastIndexOf(46) - 1) + 1)).matches();
    }

    /* renamed from: B */
    public final void m93054B(String domain, String scheme, SslResult data) {
        m93053A(scheme, domain, data);
    }

    /* renamed from: C */
    public final void m93055C(String signPublicKey, String url) {
        C40496a.m164886b().mo31222a(new c(signPublicKey, url)).mo31205b(new b());
    }
}
