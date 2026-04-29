package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36223a implements InterfaceC36236n {
    protected int memoizedHashCode = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a */
    public static abstract class a<BuilderType extends a> implements InterfaceC36236n.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a$a, reason: collision with other inner class name */
        public static final class C42262a extends FilterInputStream {

            /* renamed from: a */
            public int f135435a;

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f135435a <= 0) {
                    return -1;
                }
                int i11 = super.read();
                if (i11 >= 0) {
                    this.f135435a--;
                }
                return i11;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j11) throws IOException {
                long jSkip = super.skip(Math.min(j11, this.f135435a));
                if (jSkip >= 0) {
                    this.f135435a = (int) (this.f135435a - jSkip);
                }
                return jSkip;
            }

            public C42262a(InputStream inputStream, int i11) {
                super(inputStream);
                this.f135435a = i11;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f135435a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i11, int i12) throws IOException {
                int i13 = this.f135435a;
                if (i13 <= 0) {
                    return -1;
                }
                int i14 = super.read(bArr, i11, Math.min(i12, i13));
                if (i14 >= 0) {
                    this.f135435a -= i14;
                }
                return i14;
            }
        }

        @Override // 
        /* renamed from: a */
        public abstract BuilderType mo146800m();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n.a
        /* renamed from: b */
        public abstract BuilderType mo146713h(C36227e c36227e, C36228f c36228f) throws IOException;

        /* renamed from: c */
        public static UninitializedMessageException m147482c(InterfaceC36236n interfaceC36236n) {
            return new UninitializedMessageException(interfaceC36236n);
        }
    }

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamM147388J = CodedOutputStream.m147388J(outputStream, CodedOutputStream.m147409u(CodedOutputStream.m147410v(serializedSize) + serializedSize));
        codedOutputStreamM147388J.m147446o0(serializedSize);
        writeTo(codedOutputStreamM147388J);
        codedOutputStreamM147388J.m147415I();
    }
}
