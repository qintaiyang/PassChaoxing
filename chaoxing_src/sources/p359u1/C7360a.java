package p359u1;

import anet.channel.util.HttpConstant;
import com.alibaba.fastjson2.C3327d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.view.AbstractView;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7360a extends AbstractView {

    /* renamed from: a */
    public Set<String> f22918a;

    /* renamed from: c */
    public boolean f22920c;

    /* renamed from: b */
    public boolean f22919b = true;

    /* renamed from: d */
    public C6119a f22921d = new C6119a();

    /* renamed from: a */
    public Object m24561a(Map<String, Object> map) {
        HashMap map2 = new HashMap(map.size());
        Set<String> setKeySet = !CollectionUtils.isEmpty(this.f22918a) ? this.f22918a : map.keySet();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!(entry.getValue() instanceof BindingResult) && setKeySet.contains(entry.getKey())) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (this.f22920c && map2.size() == 1) {
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                return ((Map.Entry) it.next()).getValue();
            }
        }
        return map2;
    }

    /* renamed from: b */
    public C6119a m24562b() {
        return this.f22921d;
    }

    /* renamed from: c */
    public boolean m24563c() {
        return this.f22920c;
    }

    /* renamed from: f */
    public void m24566f(boolean z9) {
        this.f22919b = z9;
    }

    /* renamed from: g */
    public void m24567g(boolean z9) {
        this.f22920c = z9;
    }

    /* renamed from: h */
    public void m24568h(C6119a c6119a) {
        this.f22921d = c6119a;
    }

    /* renamed from: i */
    public void m24569i(Set<String> set) {
        this.f22918a = set;
    }

    /* renamed from: k */
    public void m24571k(boolean z9) {
        this.f22921d.m20514p(z9);
    }

    public C7360a() {
        setContentType("application/json");
        setExposePathVariables(false);
    }

    /* renamed from: d */
    public void m24564d(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        m24570j(httpServletRequest, httpServletResponse);
        httpServletResponse.setCharacterEncoding(this.f22921d.m20499a().name());
        if (this.f22919b) {
            httpServletResponse.addHeader("Pragma", "no-cache");
            httpServletResponse.addHeader(HttpConstant.CACHE_CONTROL, "no-cache, no-store, max-age=0");
            httpServletResponse.addDateHeader("Expires", 1L);
        }
    }

    /* renamed from: e */
    public void m24565e(Map<String, Object> map, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception {
        int iM7204h1 = C3327d.m7204h1(httpServletResponse.getOutputStream(), m24561a(map), this.f22921d.m20500b(), this.f22921d.m20505g(), this.f22921d.m20504f());
        if (this.f22921d.m20507i()) {
            httpServletResponse.setContentLength(iM7204h1);
        }
    }

    /* renamed from: j */
    public void m24570j(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        super.setResponseContentType(httpServletRequest, httpServletResponse);
    }
}
