package p368v0;

import anet.channel.util.HttpConstant;
import com.alibaba.fastjson.AbstractC3221g;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.view.AbstractView;
import p317q0.C6666a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7412b extends AbstractView {

    /* renamed from: a */
    public Set<String> f23074a;

    /* renamed from: c */
    public boolean f23076c;

    /* renamed from: b */
    public boolean f23075b = true;

    /* renamed from: d */
    public C6666a f23077d = new C6666a();

    /* renamed from: a */
    public Object m24817a(Map<String, Object> map) {
        HashMap map2 = new HashMap(map.size());
        Set<String> setKeySet = !CollectionUtils.isEmpty(this.f23074a) ? this.f23074a : map.keySet();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!(entry.getValue() instanceof BindingResult) && setKeySet.contains(entry.getKey())) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (this.f23076c && map2.size() == 1) {
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                return ((Map.Entry) it.next()).getValue();
            }
        }
        return map2;
    }

    /* renamed from: b */
    public C6666a m24818b() {
        return this.f23077d;
    }

    /* renamed from: c */
    public boolean m24819c() {
        return this.f23076c;
    }

    /* renamed from: f */
    public void m24822f(boolean z9) {
        this.f23075b = z9;
    }

    /* renamed from: g */
    public void m24823g(boolean z9) {
        this.f23076c = z9;
    }

    /* renamed from: h */
    public void m24824h(C6666a c6666a) {
        this.f23077d = c6666a;
    }

    /* renamed from: i */
    public void m24825i(Set<String> set) {
        this.f23074a = set;
    }

    /* renamed from: k */
    public void m24827k(boolean z9) {
        this.f23077d.m22021t(z9);
    }

    public C7412b() {
        setContentType("application/json;charset=UTF-8");
        setExposePathVariables(false);
    }

    /* renamed from: d */
    public void m24820d(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        m24826j(httpServletRequest, httpServletResponse);
        httpServletResponse.setCharacterEncoding(this.f23077d.m22002a().name());
        if (this.f23075b) {
            httpServletResponse.addHeader("Pragma", "no-cache");
            httpServletResponse.addHeader(HttpConstant.CACHE_CONTROL, "no-cache, no-store, max-age=0");
            httpServletResponse.addDateHeader("Expires", 1L);
        }
    }

    /* renamed from: e */
    public void m24821e(Map<String, Object> map, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception {
        Object objM24817a = m24817a(map);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iWriteJSONString = AbstractC3221g.writeJSONString(byteArrayOutputStream, objM24817a, this.f23077d.m22009h(), this.f23077d.m22010i());
        if (this.f23077d.m22011j()) {
            httpServletResponse.setContentLength(iWriteJSONString);
        }
        ServletOutputStream outputStream = httpServletResponse.getOutputStream();
        byteArrayOutputStream.writeTo(outputStream);
        byteArrayOutputStream.close();
        outputStream.flush();
    }

    /* renamed from: j */
    public void m24826j(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        super.setResponseContentType(httpServletRequest, httpServletResponse);
    }
}
