package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38245v0;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class JsonReader implements Closeable {

    /* renamed from: g */
    public static final String[] f7186g = new String[128];

    /* renamed from: a */
    public int f7187a;

    /* renamed from: b */
    public int[] f7188b = new int[32];

    /* renamed from: c */
    public String[] f7189c = new String[32];

    /* renamed from: d */
    public int[] f7190d = new int[32];

    /* renamed from: e */
    public boolean f7191e;

    /* renamed from: f */
    public boolean f7192f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    /* renamed from: D */
    public abstract int mo9529D() throws IOException;

    /* renamed from: c0 */
    public abstract String mo9530c0() throws IOException;

    /* renamed from: f0 */
    public abstract String mo9531f0() throws IOException;

    /* renamed from: g */
    public abstract void mo9532g() throws IOException;

    /* renamed from: h */
    public abstract void mo9533h() throws IOException;

    /* renamed from: i */
    public abstract void mo9534i() throws IOException;

    /* renamed from: j */
    public abstract void mo9535j() throws IOException;

    /* renamed from: l0 */
    public abstract Token mo9536l0() throws IOException;

    /* renamed from: n0 */
    public abstract int mo9538n0(C3693a c3693a) throws IOException;

    /* renamed from: o0 */
    public abstract void mo9539o0() throws IOException;

    /* renamed from: p */
    public abstract boolean mo9540p() throws IOException;

    /* renamed from: p0 */
    public abstract void mo9541p0() throws IOException;

    /* renamed from: q */
    public abstract boolean mo9542q() throws IOException;

    /* renamed from: v */
    public abstract double mo9544v() throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.JsonReader$a */
    public static final class C3693a {

        /* renamed from: a */
        public final String[] f7193a;

        /* renamed from: b */
        public final C38245v0 f7194b;

        /* renamed from: a */
        public static C3693a m9545a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                C38223l c38223l = new C38223l();
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    JsonReader.m9528q0(c38223l, strArr[i11]);
                    c38223l.readByte();
                    byteStringArr[i11] = c38223l.mo157139I();
                }
                return new C3693a((String[]) strArr.clone(), C38245v0.m157841n(byteStringArr));
            } catch (IOException e11) {
                throw new AssertionError(e11);
            }
        }

        public C3693a(String[] strArr, C38245v0 c38245v0) {
            this.f7193a = strArr;
            this.f7194b = c38245v0;
        }
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f7186g[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f7186g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* renamed from: i0 */
    public static JsonReader m9527i0(BufferedSource bufferedSource) {
        return new C3702b(bufferedSource);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9528q0(InterfaceC38226m interfaceC38226m, String str) throws IOException {
        String str2;
        String[] strArr = f7186g;
        interfaceC38226m.writeByte(34);
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i12) {
                        interfaceC38226m.mo157244o(str, i11, i12);
                    }
                    interfaceC38226m.mo157238V(str2);
                    i11 = i12 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i12) {
                }
                interfaceC38226m.mo157238V(str2);
                i11 = i12 + 1;
            }
        }
        if (i11 < length) {
            interfaceC38226m.mo157244o(str, i11, length);
        }
        interfaceC38226m.writeByte(34);
    }

    public final String getPath() {
        return C3701a.m9556a(this.f7187a, this.f7188b, this.f7189c, this.f7190d);
    }

    /* renamed from: m0 */
    public final void m9537m0(int i11) {
        int i12 = this.f7187a;
        int[] iArr = this.f7188b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f7188b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f7189c;
            this.f7189c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f7190d;
            this.f7190d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f7188b;
        int i13 = this.f7187a;
        this.f7187a = i13 + 1;
        iArr3[i13] = i11;
    }

    /* renamed from: r0 */
    public final JsonEncodingException m9543r0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }
}
