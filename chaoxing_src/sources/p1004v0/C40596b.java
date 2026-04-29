package p1004v0;

import com.alibaba.fastjson.AbstractC3746g;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.http.HttpHeaders;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.view.AbstractView;
import p869q0.C39157a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40596b extends AbstractView {

    /* renamed from: a */
    public Set<String> f148104a;

    /* renamed from: c */
    public boolean f148106c;

    /* renamed from: b */
    public boolean f148105b = true;

    /* renamed from: d */
    public C39157a f148107d = new C39157a();

    /* renamed from: a */
    public Object m165195a(Map<String, Object> map) {
        HashMap map2 = new HashMap(map.size());
        Set<String> setKeySet = !CollectionUtils.isEmpty(this.f148104a) ? this.f148104a : map.keySet();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!(entry.getValue() instanceof BindingResult) && setKeySet.contains(entry.getKey())) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (this.f148106c && map2.size() == 1) {
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                return ((Map.Entry) it.next()).getValue();
            }
        }
        return map2;
    }

    /* renamed from: b */
    public C39157a m165196b() {
        return this.f148107d;
    }

    /* renamed from: c */
    public boolean m165197c() {
        return this.f148106c;
    }

    /* renamed from: f */
    public void m165200f(boolean z11) {
        this.f148105b = z11;
    }

    /* renamed from: g */
    public void m165201g(boolean z11) {
        this.f148106c = z11;
    }

    /* renamed from: h */
    public void m165202h(C39157a c39157a) {
        this.f148107d = c39157a;
    }

    /* renamed from: i */
    public void m165203i(Set<String> set) {
        this.f148104a = set;
    }

    /* renamed from: k */
    public void m165205k(boolean z11) {
        this.f148107d.m159505t(z11);
    }

    public C40596b() {
        setContentType("application/json;charset=UTF-8");
        setExposePathVariables(false);
    }

    /* renamed from: d */
    public void m165198d(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        m165204j(httpServletRequest, httpServletResponse);
        httpServletResponse.setCharacterEncoding(this.f148107d.m159486a().name());
        if (this.f148105b) {
            httpServletResponse.addHeader(HttpHeaders.PRAGMA, "no-cache");
            httpServletResponse.addHeader("Cache-Control", "no-cache, no-store, max-age=0");
            httpServletResponse.addDateHeader(HttpHeaders.EXPIRES, 1L);
        }
    }

    /* renamed from: e */
    public void m165199e(Map<String, Object> map, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception {
        Object objM165195a = m165195a(map);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iWriteJSONString = AbstractC3746g.writeJSONString(byteArrayOutputStream, objM165195a, this.f148107d.m159493h(), this.f148107d.m159494i());
        if (this.f148107d.m159495j()) {
            httpServletResponse.setContentLength(iWriteJSONString);
        }
        ServletOutputStream outputStream = httpServletResponse.getOutputStream();
        byteArrayOutputStream.writeTo(outputStream);
        byteArrayOutputStream.close();
        outputStream.flush();
    }

    /* renamed from: j */
    public void m165204j(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        super.setResponseContentType(httpServletRequest, httpServletResponse);
    }
}
