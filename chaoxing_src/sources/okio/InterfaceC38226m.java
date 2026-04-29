package okio;

import com.iflytek.cloud.SpeechEvent;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC38226m extends InterfaceC38192e1, WritableByteChannel {
    @NotNull
    /* renamed from: A */
    InterfaceC38226m mo157229A(@NotNull ByteString byteString, int i11, int i12) throws IOException;

    @NotNull
    /* renamed from: C */
    InterfaceC38226m mo157230C(int i11) throws IOException;

    @NotNull
    /* renamed from: E */
    InterfaceC38226m mo157231E(int i11) throws IOException;

    @NotNull
    /* renamed from: H */
    InterfaceC38226m mo157232H(long j11) throws IOException;

    @NotNull
    /* renamed from: J */
    InterfaceC38226m mo157233J(@NotNull InterfaceC38198g1 interfaceC38198g1, long j11) throws IOException;

    @NotNull
    /* renamed from: M */
    InterfaceC38226m mo157234M(@NotNull ByteString byteString) throws IOException;

    @NotNull
    /* renamed from: P */
    InterfaceC38226m mo157235P() throws IOException;

    @NotNull
    /* renamed from: Q */
    InterfaceC38226m mo157236Q(int i11) throws IOException;

    @NotNull
    /* renamed from: T */
    InterfaceC38226m mo157237T() throws IOException;

    @NotNull
    /* renamed from: V */
    InterfaceC38226m mo157238V(@NotNull String str) throws IOException;

    /* renamed from: X */
    long mo157239X(@NotNull InterfaceC38198g1 interfaceC38198g1) throws IOException;

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    /* renamed from: g0 */
    InterfaceC38226m mo157240g0(@NotNull String str, @NotNull Charset charset) throws IOException;

    @NotNull
    C38223l getBuffer();

    @NotNull
    /* renamed from: j0 */
    OutputStream mo157241j0();

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @InterfaceC36765z0(expression = SpeechEvent.KEY_EVENT_TTS_BUFFER, imports = {}))
    @NotNull
    /* renamed from: k */
    C38223l mo157242k();

    @NotNull
    /* renamed from: l */
    InterfaceC38226m mo157243l(long j11) throws IOException;

    @NotNull
    /* renamed from: o */
    InterfaceC38226m mo157244o(@NotNull String str, int i11, int i12) throws IOException;

    @NotNull
    /* renamed from: t */
    InterfaceC38226m mo157245t(@NotNull String str, int i11, int i12, @NotNull Charset charset) throws IOException;

    @NotNull
    /* renamed from: w */
    InterfaceC38226m mo157246w(long j11) throws IOException;

    @NotNull
    InterfaceC38226m write(@NotNull byte[] bArr) throws IOException;

    @NotNull
    InterfaceC38226m write(@NotNull byte[] bArr, int i11, int i12) throws IOException;

    @NotNull
    InterfaceC38226m writeByte(int i11) throws IOException;

    @NotNull
    InterfaceC38226m writeInt(int i11) throws IOException;

    @NotNull
    InterfaceC38226m writeLong(long j11) throws IOException;

    @NotNull
    InterfaceC38226m writeShort(int i11) throws IOException;
}
