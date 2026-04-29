package tv;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import p1000uv.C40573a;
import p1000uv.C40575c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40360c extends MyAsyncTask<String, Map<String, C40573a>, Void> {

    /* renamed from: m */
    public static final String f147126m = "dir";

    /* renamed from: n */
    public static final String f147127n = "data";

    /* renamed from: o */
    public static final String f147128o = "login";

    /* renamed from: p */
    public static final String f147129p = "logout";

    /* renamed from: q */
    public static final String f147130q = "register";

    /* renamed from: h */
    public Context f147131h;

    /* renamed from: i */
    public InterfaceC26057a f147132i;

    /* renamed from: j */
    public String[] f147133j = {"新功能：在线网页文集汇编", "授权书目", "合作伙伴", "注册会员获取更多书籍"};

    /* renamed from: k */
    public final String f147134k = C40360c.class.getSimpleName();

    /* renamed from: l */
    public C40575c f147135l;

    /* renamed from: w */
    public final String m163973w(C40573a data) {
        if (data == null || data.m165060f() == null) {
            return null;
        }
        if (data.m165062h().equals("退出我的书库")) {
            return "logout";
        }
        if (data.m165062h().trim().equals("免费注册")) {
            return "register";
        }
        if (data.m165062h().equals(this.f147131h.getString(C25727R.string.opds_login_title))) {
            return "login";
        }
        for (int i11 = 0; i11 < this.f147133j.length; i11++) {
            if (data.m165062h().equals(this.f147133j[i11])) {
                return null;
            }
        }
        return data.m165060f().getLinktype().contains("application/atom+xml") ? "dir" : "data";
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147132i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147132i = asyncTaskListener;
    }

    /* renamed from: v */
    public C40575c m163972v() {
        return this.f147135l;
    }

    /* renamed from: z */
    public void m163976z(C40575c iReader) {
        this.f147135l = iReader;
    }

    public C40360c(Context context) {
        this.f147131h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) throws ParserConfigurationException, SAXException, IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM163971u = m163971u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM163971u;
    }

    /* renamed from: u */
    public Void m163971u(String... params) throws ParserConfigurationException, SAXException, IOException {
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        ArrayList<Map> arrayList = new ArrayList();
        new ArrayList();
        C40575c c40575c = this.f147135l;
        if (c40575c == null) {
            C6335d.m22919d().mo22909i(this.f147134k, "do in background get a null ireader!");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        c40575c.m165083k(str);
        InputStream inputStreamM165093r = this.f147135l.m165093r(str);
        if (inputStreamM165093r == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        C40575c c40575c2 = this.f147135l;
        if (c40575c2.m165076d() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        c40575c2.m165080h(inputStreamM165093r, z11);
        List<C40573a> listM165073a = this.f147135l.m165073a();
        int size = listM165073a.size();
        if (listM165073a.isEmpty()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        for (int i11 = 0; i11 < size; i11++) {
            String strM163973w = m163973w(listM165073a.get(i11));
            if (strM163973w != null) {
                HashMap map = new HashMap();
                map.put(strM163973w, listM165073a.get(i11));
                arrayList.add(map);
            } else {
                size--;
            }
        }
        if (arrayList.size() > 0) {
            for (Map map2 : arrayList) {
                if (!m106460k()) {
                    m106464s(map2);
                }
            }
        }
        C6335d.m22919d().mo22909i(this.f147134k, " 当前目录有 " + size + " 本书！");
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147132i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(null);
        }
        this.f147131h = null;
        this.f147132i = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo889q(Map<String, C40573a>... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147132i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
