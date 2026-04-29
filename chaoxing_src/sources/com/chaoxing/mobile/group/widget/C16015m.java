package com.chaoxing.mobile.group.widget;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.group.C14247s;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Response;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.HashMap;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16015m {

    /* renamed from: a */
    public String f57204a;

    /* renamed from: b */
    public Context f57205b;

    /* renamed from: c */
    public InterfaceC40497b<Response<Group>> f57206c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.m$a */
    public class a implements InterfaceC40498c<Response<Group>> {

        /* renamed from: a */
        public final /* synthetic */ String f57207a;

        /* renamed from: b */
        public final /* synthetic */ String f57208b;

        public a(final String val$url, final String val$file_p) {
            this.f57207a = val$url;
            this.f57208b = val$file_p;
        }

        /* renamed from: a */
        public Response<Group> m62010a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f57207a;
            C16015m.this.f57204a = this.f57208b;
            String strM135963k = null;
            try {
                if (C16015m.this.f57204a != null) {
                    File file = new File(C16015m.this.f57204a);
                    if (file.exists()) {
                        HashMap map = new HashMap();
                        map.put(file.getName(), file);
                        strM135963k = C33627c.m135963k(str, null, map);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Response<Group> responseM55024d = C14247s.m55024d(strM135963k);
            if (responseM55024d == null) {
                responseM55024d = new Response<>();
                responseM55024d.setResult(false);
                if (C33960f.m137136l(C16015m.this.f57205b)) {
                    responseM55024d.setMsg(C16015m.this.f57205b.getString(C25727R.string.exception_network_error));
                } else {
                    responseM55024d.setMsg(C16015m.this.f57205b.getString(C25727R.string.message_no_network));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return responseM55024d;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Response<Group> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Response<Group> responseM62010a = m62010a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return responseM62010a;
        }
    }

    public C16015m(Context context) {
        this.f57205b = context;
    }

    /* renamed from: d */
    public void m62009d(LifecycleOwner owner, String url, String file_p, InterfaceC40499d callback) {
        InterfaceC40497b<Response<Group>> interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new a(url, file_p));
        this.f57206c = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(owner, callback);
    }
}
