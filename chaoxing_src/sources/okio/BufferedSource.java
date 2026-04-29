package okio;

import com.iflytek.cloud.SpeechEvent;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface BufferedSource extends InterfaceC38198g1, ReadableByteChannel {
    @NotNull
    /* renamed from: B */
    byte[] mo157136B() throws IOException;

    @NotNull
    /* renamed from: F */
    String mo157137F(@NotNull Charset charset) throws IOException;

    /* renamed from: G */
    int mo157138G() throws IOException;

    @NotNull
    /* renamed from: I */
    ByteString mo157139I() throws IOException;

    @NotNull
    /* renamed from: K */
    String mo157140K() throws IOException;

    @NotNull
    /* renamed from: L */
    String mo157141L(long j11, @NotNull Charset charset) throws IOException;

    /* renamed from: N */
    long mo157142N(@NotNull InterfaceC38192e1 interfaceC38192e1) throws IOException;

    /* renamed from: O */
    long mo157143O() throws IOException;

    /* renamed from: R */
    void mo157144R(@NotNull C38223l c38223l, long j11) throws IOException;

    /* renamed from: S */
    long mo157145S(byte b11, long j11, long j12) throws IOException;

    @NotNull
    /* renamed from: U */
    String mo157146U(long j11) throws IOException;

    @NotNull
    /* renamed from: Y */
    String mo157147Y() throws IOException;

    /* renamed from: Z */
    boolean mo157148Z(long j11, @NotNull ByteString byteString, int i11, int i12) throws IOException;

    @NotNull
    /* renamed from: a0 */
    byte[] mo157149a0(long j11) throws IOException;

    /* renamed from: b0 */
    void mo157150b0(long j11) throws IOException;

    /* renamed from: c */
    long mo157151c(@NotNull ByteString byteString, long j11) throws IOException;

    /* renamed from: d */
    long mo157152d(@NotNull ByteString byteString) throws IOException;

    /* renamed from: d0 */
    boolean mo157153d0() throws IOException;

    /* renamed from: e */
    long mo157154e(byte b11, long j11) throws IOException;

    /* renamed from: e0 */
    long mo157155e0() throws IOException;

    /* renamed from: f */
    long mo157156f(@NotNull ByteString byteString) throws IOException;

    @NotNull
    C38223l getBuffer();

    /* renamed from: h0 */
    int mo157157h0() throws IOException;

    @NotNull
    InputStream inputStream();

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @InterfaceC36765z0(expression = SpeechEvent.KEY_EVENT_TTS_BUFFER, imports = {}))
    @NotNull
    /* renamed from: k */
    C38223l mo157158k();

    /* renamed from: k0 */
    int mo157159k0(@NotNull C38245v0 c38245v0) throws IOException;

    @Nullable
    /* renamed from: m */
    String mo157160m() throws IOException;

    /* renamed from: n */
    boolean mo157161n(long j11, @NotNull ByteString byteString) throws IOException;

    @NotNull
    BufferedSource peek();

    /* renamed from: r */
    short mo157162r() throws IOException;

    int read(@NotNull byte[] bArr) throws IOException;

    int read(@NotNull byte[] bArr, int i11, int i12) throws IOException;

    byte readByte() throws IOException;

    void readFully(@NotNull byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j11) throws IOException;

    /* renamed from: s */
    long mo157163s() throws IOException;

    void skip(long j11) throws IOException;

    /* renamed from: u */
    long mo157164u(@NotNull ByteString byteString, long j11) throws IOException;

    /* renamed from: x */
    long mo157165x(byte b11) throws IOException;

    @NotNull
    /* renamed from: y */
    String mo157166y(long j11) throws IOException;

    @NotNull
    /* renamed from: z */
    ByteString mo157167z(long j11) throws IOException;
}
