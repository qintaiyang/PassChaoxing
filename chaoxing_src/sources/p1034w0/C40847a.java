package p1034w0;

import com.alibaba.fastjson.AbstractC3746g;
import java.nio.charset.StandardCharsets;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeType;
import p869q0.C39157a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40847a extends AbstractMessageConverter {

    /* renamed from: a */
    public C39157a f148666a;

    /* renamed from: g */
    public boolean m165895g(Class<?> cls) {
        return true;
    }

    public C40847a() {
        super(new MimeType("application", "json", StandardCharsets.UTF_8));
        this.f148666a = new C39157a();
    }

    /* renamed from: d */
    public Object m165892d(Object obj, MessageHeaders messageHeaders, Object obj2) {
        if (byte[].class != getSerializedPayloadClass()) {
            return ((obj instanceof String) && AbstractC3746g.isValid((String) obj)) ? obj : AbstractC3746g.toJSONString(obj, this.f148666a.m159493h(), this.f148666a.m159494i());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (AbstractC3746g.isValid(str)) {
                return str.getBytes(this.f148666a.m159486a());
            }
        }
        return AbstractC3746g.toJSONBytes(obj, this.f148666a.m159493h(), this.f148666a.m159494i());
    }

    /* renamed from: e */
    public C39157a m165893e() {
        return this.f148666a;
    }

    /* renamed from: f */
    public void m165894f(C39157a c39157a) {
        this.f148666a = c39157a;
    }

    /* renamed from: a */
    public boolean m165889a(Message<?> message, Class<?> cls) {
        return m165895g(cls);
    }

    /* renamed from: b */
    public boolean m165890b(Object obj, MessageHeaders messageHeaders) {
        return m165895g(obj.getClass());
    }

    /* renamed from: c */
    public Object m165891c(Message<?> message, Class<?> cls, Object obj) {
        Object payload = message.getPayload();
        if (payload instanceof byte[]) {
            return AbstractC3746g.parseObject((byte[]) payload, cls, this.f148666a.m159489d());
        }
        if (payload instanceof String) {
            return AbstractC3746g.parseObject((String) payload, (Class) cls, this.f148666a.m159489d());
        }
        return null;
    }
}
