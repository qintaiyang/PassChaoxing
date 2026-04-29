package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36224b<MessageType extends InterfaceC36236n> implements InterfaceC36238p<MessageType> {

    /* renamed from: a */
    public static final C36228f f135436a = C36228f.m147572c();

    /* renamed from: e */
    public final MessageType m147486e(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m147487f(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    /* renamed from: f */
    public final UninitializedMessageException m147487f(MessageType messagetype) {
        return messagetype instanceof AbstractC36223a ? ((AbstractC36223a) messagetype).newUninitializedMessageException() : new UninitializedMessageException(messagetype);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType mo147483a(InputStream inputStream, C36228f c36228f) throws InvalidProtocolBufferException {
        return (MessageType) m147486e(m147491j(inputStream, c36228f));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType mo147484b(InputStream inputStream, C36228f c36228f) throws InvalidProtocolBufferException {
        return (MessageType) m147486e(m147492k(inputStream, c36228f));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType mo147485c(AbstractC36226d abstractC36226d, C36228f c36228f) throws InvalidProtocolBufferException {
        return (MessageType) m147486e(m147493l(abstractC36226d, c36228f));
    }

    /* renamed from: j */
    public MessageType m147491j(InputStream inputStream, C36228f c36228f) throws IOException {
        try {
            int i11 = inputStream.read();
            if (i11 == -1) {
                return null;
            }
            return (MessageType) m147492k(new AbstractC36223a.a.C42262a(inputStream, C36227e.m147525B(i11, inputStream)), c36228f);
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11.getMessage());
        }
    }

    /* renamed from: k */
    public MessageType m147492k(InputStream inputStream, C36228f c36228f) throws InvalidProtocolBufferException {
        C36227e c36227eM147528g = C36227e.m147528g(inputStream);
        MessageType messagetypeMo146696d = mo146696d(c36227eM147528g, c36228f);
        try {
            c36227eM147528g.m147549a(0);
            return messagetypeMo146696d;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.setUnfinishedMessage(messagetypeMo146696d);
        }
    }

    /* renamed from: l */
    public MessageType m147493l(AbstractC36226d abstractC36226d, C36228f c36228f) throws InvalidProtocolBufferException {
        C36227e c36227eMo147513r = abstractC36226d.mo147513r();
        MessageType messagetypeMo146696d = mo146696d(c36227eMo147513r, c36228f);
        try {
            c36227eMo147513r.m147549a(0);
            return messagetypeMo146696d;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.setUnfinishedMessage(messagetypeMo146696d);
        }
    }
}
