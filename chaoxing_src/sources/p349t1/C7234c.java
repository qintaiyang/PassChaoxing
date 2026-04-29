package p349t1;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3347i;
import java.lang.reflect.Type;
import org.springframework.core.GenericTypeResolver;
import org.springframework.core.MethodParameter;
import org.springframework.lang.Nullable;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeTypeUtils;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7234c extends AbstractMessageConverter {

    /* renamed from: a */
    public C6119a f22694a;

    /* renamed from: f */
    public boolean m24216f(Class<?> cls) {
        return true;
    }

    public C7234c() {
        super(MimeTypeUtils.APPLICATION_JSON);
        this.f22694a = new C6119a();
    }

    /* renamed from: d */
    public static Type m24212d(Class<?> cls, @Nullable Object obj) {
        if (!(obj instanceof MethodParameter)) {
            return cls;
        }
        MethodParameter methodParameterNestedIfOptional = ((MethodParameter) obj).nestedIfOptional();
        if (Message.class.isAssignableFrom(methodParameterNestedIfOptional.getParameterType())) {
            methodParameterNestedIfOptional = methodParameterNestedIfOptional.nested();
        }
        return GenericTypeResolver.resolveType(methodParameterNestedIfOptional.getNestedGenericParameterType(), methodParameterNestedIfOptional.getContainingClass());
    }

    /* renamed from: b */
    public Object m24214b(Object obj, MessageHeaders messageHeaders, Object obj2) {
        if (byte[].class == getSerializedPayloadClass()) {
            boolean z9 = obj instanceof String;
            return (z9 && this.f22694a.m20506h()) ? C3347i.m7277b((String) obj) : (!z9 || this.f22694a.m20506h()) ? this.f22694a.m20506h() ? C3347i.m7265E(obj, this.f22694a.m20503e(), this.f22694a.m20505g(), this.f22694a.m20504f()) : C3327d.m7172V0(obj, this.f22694a.m20500b(), this.f22694a.m20505g(), this.f22694a.m20504f()) : ((String) obj).getBytes(this.f22694a.m20499a());
        }
        if (String.class == getSerializedPayloadClass()) {
            return ((obj instanceof String) && C3327d.m7205i((String) obj)) ? obj : C3327d.m7189c1(obj, this.f22694a.m20500b(), this.f22694a.m20505g(), this.f22694a.m20504f());
        }
        return null;
    }

    /* renamed from: c */
    public C6119a m24215c() {
        return this.f22694a;
    }

    /* renamed from: e */
    public void mo24210e(C6119a c6119a) {
        this.f22694a = c6119a;
    }

    /* renamed from: a */
    public Object m24213a(Message<?> message, Class<?> cls, Object obj) {
        Type typeM24212d = m24212d(cls, obj);
        Object payload = message.getPayload();
        boolean z9 = payload instanceof byte[];
        if (z9 && this.f22694a.m20506h()) {
            return C3347i.m7297v((byte[]) payload, typeM24212d, this.f22694a.m20503e(), this.f22694a.m20502d(), this.f22694a.m20501c());
        }
        if (z9 && !this.f22694a.m20506h()) {
            return C3327d.m7134C0((byte[]) payload, typeM24212d, this.f22694a.m20500b(), this.f22694a.m20502d(), this.f22694a.m20501c());
        }
        if (payload instanceof String) {
            String str = (String) payload;
            if (C3327d.m7205i(str)) {
                return C3327d.m7218n0(str, typeM24212d, this.f22694a.m20500b(), this.f22694a.m20502d(), this.f22694a.m20501c());
            }
            return null;
        }
        return null;
    }
}
