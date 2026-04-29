package kotlin.p721io;

import j50.InterfaceC35063f;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ConsoleKt")
/* renamed from: kotlin.io.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35494c {
    @InterfaceC35063f
    /* renamed from: a */
    public static final void m143719a(byte b11) {
        System.out.print(Byte.valueOf(b11));
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final void m143720b(char c11) {
        System.out.print(c11);
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final void m143721c(double d11) {
        System.out.print(d11);
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final void m143722d(float f11) {
        System.out.print(f11);
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final void m143723e(int i11) {
        System.out.print(i11);
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final void m143724f(long j11) {
        System.out.print(j11);
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final void m143725g(Object obj) {
        System.out.print(obj);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final void m143726h(short s11) {
        System.out.print(Short.valueOf(s11));
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final void m143727i(boolean z11) {
        System.out.print(z11);
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final void m143728j(char[] message) {
        C35645f0.m144276p(message, "message");
        System.out.print(message);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final void m143729k() {
        System.out.println();
    }

    @InterfaceC35063f
    /* renamed from: l */
    public static final void m143730l(byte b11) {
        System.out.println(Byte.valueOf(b11));
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final void m143731m(char c11) {
        System.out.println(c11);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final void m143732n(double d11) {
        System.out.println(d11);
    }

    @InterfaceC35063f
    /* renamed from: o */
    public static final void m143733o(float f11) {
        System.out.println(f11);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final void m143734p(int i11) {
        System.out.println(i11);
    }

    @InterfaceC35063f
    /* renamed from: q */
    public static final void m143735q(long j11) {
        System.out.println(j11);
    }

    @InterfaceC35063f
    /* renamed from: r */
    public static final void m143736r(Object obj) {
        System.out.println(obj);
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final void m143737s(short s11) {
        System.out.println(Short.valueOf(s11));
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final void m143738t(boolean z11) {
        System.out.println(z11);
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final void m143739u(char[] message) {
        C35645f0.m144276p(message, "message");
        System.out.println(message);
    }

    @Nullable
    /* renamed from: v */
    public static final String m143740v() {
        C35509p c35509p = C35509p.f133573a;
        InputStream in2 = System.in;
        C35645f0.m144275o(in2, "in");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        C35645f0.m144275o(charsetDefaultCharset, "defaultCharset(...)");
        return c35509p.m143894d(in2, charsetDefaultCharset);
    }

    @InterfaceC35332b1(version = "1.6")
    @NotNull
    /* renamed from: w */
    public static final String m143741w() {
        String strM143742x = m143742x();
        if (strM143742x != null) {
            return strM143742x;
        }
        throw new ReadAfterEOFException("EOF has already been reached");
    }

    @InterfaceC35332b1(version = "1.6")
    @Nullable
    /* renamed from: x */
    public static final String m143742x() {
        return m143740v();
    }
}
