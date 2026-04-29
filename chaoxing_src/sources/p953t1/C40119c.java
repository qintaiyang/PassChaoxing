package p953t1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3873i;
import java.lang.reflect.Type;
import org.springframework.core.GenericTypeResolver;
import org.springframework.core.MethodParameter;
import org.springframework.lang.Nullable;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeTypeUtils;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40119c extends AbstractMessageConverter {

    /* renamed from: a */
    public C37292a f146227a;

    /* renamed from: f */
    public boolean m163101f(Class<?> cls) {
        return true;
    }

    public C40119c() {
        super(MimeTypeUtils.APPLICATION_JSON);
        this.f146227a = new C37292a();
    }

    /* renamed from: d */
    public static Type m163097d(Class<?> cls, @Nullable Object obj) {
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
    public Object m163099b(Object obj, MessageHeaders messageHeaders, Object obj2) {
        if (byte[].class == getSerializedPayloadClass()) {
            boolean z11 = obj instanceof String;
            return (z11 && this.f146227a.m153277h()) ? C3873i.m10559b((String) obj) : (!z11 || this.f146227a.m153277h()) ? this.f146227a.m153277h() ? C3873i.m10547E(obj, this.f146227a.m153274e(), this.f146227a.m153276g(), this.f146227a.m153275f()) : C3853d.m10454V0(obj, this.f146227a.m153271b(), this.f146227a.m153276g(), this.f146227a.m153275f()) : ((String) obj).getBytes(this.f146227a.m153270a());
        }
        if (String.class == getSerializedPayloadClass()) {
            return ((obj instanceof String) && C3853d.m10487i((String) obj)) ? obj : C3853d.m10471c1(obj, this.f146227a.m153271b(), this.f146227a.m153276g(), this.f146227a.m153275f());
        }
        return null;
    }

    /* renamed from: c */
    public C37292a m163100c() {
        return this.f146227a;
    }

    /* renamed from: e */
    public void mo163095e(C37292a c37292a) {
        this.f146227a = c37292a;
    }

    /* renamed from: a */
    public Object m163098a(Message<?> message, Class<?> cls, Object obj) {
        Type typeM163097d = m163097d(cls, obj);
        Object payload = message.getPayload();
        boolean z11 = payload instanceof byte[];
        if (z11 && this.f146227a.m153277h()) {
            return C3873i.m10579v((byte[]) payload, typeM163097d, this.f146227a.m153274e(), this.f146227a.m153273d(), this.f146227a.m153272c());
        }
        if (z11 && !this.f146227a.m153277h()) {
            return C3853d.m10416C0((byte[]) payload, typeM163097d, this.f146227a.m153271b(), this.f146227a.m153273d(), this.f146227a.m153272c());
        }
        if (payload instanceof String) {
            String str = (String) payload;
            if (C3853d.m10487i(str)) {
                return C3853d.m10500n0(str, typeM163097d, this.f146227a.m153271b(), this.f146227a.m153273d(), this.f146227a.m153272c());
            }
            return null;
        }
        return null;
    }
}
