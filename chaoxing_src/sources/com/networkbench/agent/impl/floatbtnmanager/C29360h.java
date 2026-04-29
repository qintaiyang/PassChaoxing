package com.networkbench.agent.impl.floatbtnmanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29360h {

    /* renamed from: a */
    public static final InterfaceC29242e f110928a = C29243f.m117462a();

    /* renamed from: b */
    private static final String[] f110929b = {ConfigurationName.WINDOW_PNG, ConfigurationName.WINDOW_CLICK_PNG, ConfigurationName.PAGE_PNG, ConfigurationName.HAND_PNG, ConfigurationName.EXIT_PNG, ConfigurationName.HANDLE_ENABLE_NEW_PNG};

    /* renamed from: c */
    private String f110930c;

    /* renamed from: d */
    private Context f110931d;

    /* renamed from: e */
    private List<String> f110932e = new ArrayList();

    /* renamed from: f */
    private List<String> f110933f = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.floatbtnmanager.h$a */
    public class a implements Runnable {

        /* renamed from: b */
        private String f110935b;

        /* renamed from: c */
        private String f110936c;

        public a(String str, String str2) {
            this.f110935b = str;
            this.f110936c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C29357e.m118166a(this.f110936c, C29709t.m120054f(this.f110935b));
                m118180a(this.f110936c);
            } catch (Throwable th2) {
                C29245h.m117490q(" FloatingBmpManager run  has an error : " + th2.getMessage());
            }
        }

        /* renamed from: a */
        private void m118180a(String str) {
            C29363k c29363kM118157c = C29355c.m118140a().m118157c();
            if (c29363kM118157c != null) {
                for (final FloatingViewItem floatingViewItem : c29363kM118157c.m118183b()) {
                    if (floatingViewItem.getViewImageBmpPath() != null && floatingViewItem.getViewImageBmpPath().equals(str)) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.h.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    floatingViewItem.setViewImage();
                                } catch (Throwable th2) {
                                    C29245h.m117490q(" updateFloatingViewItem run  has an error : " + th2.getMessage());
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m118177a(String str) {
        return new File(str).exists();
    }

    /* renamed from: b */
    private void m118178b() {
        String strM118161a = C29357e.m118161a(this.f110931d);
        for (String str : f110929b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM118161a);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            if (!m118177a(sb2.toString())) {
                this.f110932e.add(strM118161a + str2 + str);
                this.f110933f.add(this.f110930c + str2 + str);
            }
        }
    }

    public C29360h(String str, Context context) {
        this.f110930c = str;
        this.f110931d = context;
    }

    /* renamed from: a */
    public void m118179a() {
        m118178b();
        for (int i11 = 0; i11 < this.f110932e.size(); i11++) {
            C29688c.m119730a().m119733a(new a(this.f110933f.get(i11), this.f110932e.get(i11)));
        }
    }
}
