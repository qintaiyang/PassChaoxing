package p974u1;

import com.alibaba.fastjson2.C3853d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.http.HttpHeaders;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.view.AbstractView;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40410a extends AbstractView {

    /* renamed from: a */
    public Set<String> f147346a;

    /* renamed from: c */
    public boolean f147348c;

    /* renamed from: b */
    public boolean f147347b = true;

    /* renamed from: d */
    public C37292a f147349d = new C37292a();

    /* renamed from: a */
    public Object m164265a(Map<String, Object> map) {
        HashMap map2 = new HashMap(map.size());
        Set<String> setKeySet = !CollectionUtils.isEmpty(this.f147346a) ? this.f147346a : map.keySet();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!(entry.getValue() instanceof BindingResult) && setKeySet.contains(entry.getKey())) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (this.f147348c && map2.size() == 1) {
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                return ((Map.Entry) it.next()).getValue();
            }
        }
        return map2;
    }

    /* renamed from: b */
    public C37292a m164266b() {
        return this.f147349d;
    }

    /* renamed from: c */
    public boolean m164267c() {
        return this.f147348c;
    }

    /* renamed from: f */
    public void m164270f(boolean z11) {
        this.f147347b = z11;
    }

    /* renamed from: g */
    public void m164271g(boolean z11) {
        this.f147348c = z11;
    }

    /* renamed from: h */
    public void m164272h(C37292a c37292a) {
        this.f147349d = c37292a;
    }

    /* renamed from: i */
    public void m164273i(Set<String> set) {
        this.f147346a = set;
    }

    /* renamed from: k */
    public void m164275k(boolean z11) {
        this.f147349d.m153285p(z11);
    }

    public C40410a() {
        setContentType("application/json");
        setExposePathVariables(false);
    }

    /* renamed from: d */
    public void m164268d(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        m164274j(httpServletRequest, httpServletResponse);
        httpServletResponse.setCharacterEncoding(this.f147349d.m153270a().name());
        if (this.f147347b) {
            httpServletResponse.addHeader(HttpHeaders.PRAGMA, "no-cache");
            httpServletResponse.addHeader("Cache-Control", "no-cache, no-store, max-age=0");
            httpServletResponse.addDateHeader(HttpHeaders.EXPIRES, 1L);
        }
    }

    /* renamed from: e */
    public void m164269e(Map<String, Object> map, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception {
        int iM10486h1 = C3853d.m10486h1(httpServletResponse.getOutputStream(), m164265a(map), this.f147349d.m153271b(), this.f147349d.m153276g(), this.f147349d.m153275f());
        if (this.f147349d.m153278i()) {
            httpServletResponse.setContentLength(iM10486h1);
        }
    }

    /* renamed from: j */
    public void m164274j(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        super.setResponseContentType(httpServletRequest, httpServletResponse);
    }
}
