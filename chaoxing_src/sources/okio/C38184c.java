package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(message = "changed in Okio 2.x")
/* renamed from: okio.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38184c {

    /* renamed from: a */
    @NotNull
    public static final C38184c f140971a = new C38184c();

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "file.appendingSink()", imports = {"okio.appendingSink"}))
    @NotNull
    /* renamed from: a */
    public final InterfaceC38192e1 m157253a(@NotNull File file) {
        C35645f0.m144276p(file, "file");
        return C38239s0.m157766a(file);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "sink.buffer()", imports = {"okio.buffer"}))
    @NotNull
    /* renamed from: c */
    public final InterfaceC38226m m157255c(@NotNull InterfaceC38192e1 sink) {
        C35645f0.m144276p(sink, "sink");
        return C38239s0.m157769d(sink);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "source.buffer()", imports = {"okio.buffer"}))
    @NotNull
    /* renamed from: d */
    public final BufferedSource m157256d(@NotNull InterfaceC38198g1 source) {
        C35645f0.m144276p(source, "source");
        return C38239s0.m157770e(source);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "file.sink()", imports = {"okio.sink"}))
    @NotNull
    /* renamed from: e */
    public final InterfaceC38192e1 m157257e(@NotNull File file) {
        C35645f0.m144276p(file, "file");
        return C38241t0.m157832q(file, false, 1, null);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "outputStream.sink()", imports = {"okio.sink"}))
    @NotNull
    /* renamed from: f */
    public final InterfaceC38192e1 m157258f(@NotNull OutputStream outputStream) {
        C35645f0.m144276p(outputStream, "outputStream");
        return C38239s0.m157781p(outputStream);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "socket.sink()", imports = {"okio.sink"}))
    @NotNull
    /* renamed from: g */
    public final InterfaceC38192e1 m157259g(@NotNull Socket socket) {
        C35645f0.m144276p(socket, "socket");
        return C38239s0.m157782q(socket);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "path.sink(*options)", imports = {"okio.sink"}))
    @NotNull
    /* renamed from: h */
    public final InterfaceC38192e1 m157260h(@NotNull Path path, @NotNull OpenOption... options) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(options, "options");
        return C38239s0.m157783r(path, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "file.source()", imports = {"okio.source"}))
    @NotNull
    /* renamed from: i */
    public final InterfaceC38198g1 m157261i(@NotNull File file) {
        C35645f0.m144276p(file, "file");
        return C38239s0.m157785t(file);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "inputStream.source()", imports = {"okio.source"}))
    @NotNull
    /* renamed from: j */
    public final InterfaceC38198g1 m157262j(@NotNull InputStream inputStream) {
        C35645f0.m144276p(inputStream, "inputStream");
        return C38239s0.m157786u(inputStream);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "socket.source()", imports = {"okio.source"}))
    @NotNull
    /* renamed from: k */
    public final InterfaceC38198g1 m157263k(@NotNull Socket socket) {
        C35645f0.m144276p(socket, "socket");
        return C38239s0.m157787v(socket);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "path.source(*options)", imports = {"okio.source"}))
    @NotNull
    /* renamed from: l */
    public final InterfaceC38198g1 m157264l(@NotNull Path path, @NotNull OpenOption... options) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(options, "options");
        return C38239s0.m157788w(path, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "blackholeSink()", imports = {"okio.blackholeSink"}))
    @NotNull
    /* renamed from: b */
    public final InterfaceC38192e1 m157254b() {
        return C38239s0.m157768c();
    }
}
