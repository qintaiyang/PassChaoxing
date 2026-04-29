package p378w0;

import com.alibaba.fastjson.AbstractC3221g;
import java.nio.charset.StandardCharsets;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeType;
import p317q0.C6666a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7457a extends AbstractMessageConverter {

    /* renamed from: a */
    public C6666a f23160a;

    /* renamed from: g */
    public boolean m24933g(Class<?> cls) {
        return true;
    }

    public C7457a() {
        super(new MimeType("application", "json", StandardCharsets.UTF_8));
        this.f23160a = new C6666a();
    }

    /* renamed from: d */
    public Object m24930d(Object obj, MessageHeaders messageHeaders, Object obj2) {
        if (byte[].class != getSerializedPayloadClass()) {
            return ((obj instanceof String) && AbstractC3221g.isValid((String) obj)) ? obj : AbstractC3221g.toJSONString(obj, this.f23160a.m22009h(), this.f23160a.m22010i());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (AbstractC3221g.isValid(str)) {
                return str.getBytes(this.f23160a.m22002a());
            }
        }
        return AbstractC3221g.toJSONBytes(obj, this.f23160a.m22009h(), this.f23160a.m22010i());
    }

    /* renamed from: e */
    public C6666a m24931e() {
        return this.f23160a;
    }

    /* renamed from: f */
    public void m24932f(C6666a c6666a) {
        this.f23160a = c6666a;
    }

    /* renamed from: a */
    public boolean m24927a(Message<?> message, Class<?> cls) {
        return m24933g(cls);
    }

    /* renamed from: b */
    public boolean m24928b(Object obj, MessageHeaders messageHeaders) {
        return m24933g(obj.getClass());
    }

    /* renamed from: c */
    public Object m24929c(Message<?> message, Class<?> cls, Object obj) {
        Object payload = message.getPayload();
        if (payload instanceof byte[]) {
            return AbstractC3221g.parseObject((byte[]) payload, cls, this.f23160a.m22005d());
        }
        if (payload instanceof String) {
            return AbstractC3221g.parseObject((String) payload, (Class) cls, this.f23160a.m22005d());
        }
        return null;
    }
}
