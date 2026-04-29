package cx;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC32311c {
    public abstract int getCachedSize();

    public abstract int getSerializedSize();

    public abstract AbstractC32311c mergeFrom(C32310b c32310b) throws IOException;

    public AbstractC32311c mergeFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return mergeFrom(bArr, 0, bArr.length);
    }

    public byte[] toByteArray() {
        int serializedSize = getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(bArr, 0, serializedSize);
        return bArr;
    }

    public abstract void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException;

    public AbstractC32311c mergeFrom(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferMicroException {
        try {
            C32310b c32310bM131691h = C32310b.m131691h(bArr, i11, i12);
            mergeFrom(c32310bM131691h);
            c32310bM131691h.m131709a(0);
            return this;
        } catch (InvalidProtocolBufferMicroException e11) {
            throw e11;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public boolean parseUnknownField(C32310b c32310b, int i11) throws IOException {
        return c32310b.m131706P(i11);
    }

    public void toByteArray(byte[] bArr, int i11, int i12) {
        try {
            CodedOutputStreamMicro codedOutputStreamMicroM108305W = CodedOutputStreamMicro.m108305W(bArr, i11, i12);
            writeTo(codedOutputStreamMicroM108305W);
            codedOutputStreamMicroM108305W.m108355a();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }
}
