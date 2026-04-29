package e80;

import b80.AbstractC2912h;
import b80.C2910f;
import b80.C2915k;
import b80.C2917m;
import d80.C32456j;
import d80.C32464r;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e80.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32758i0 {
    /* renamed from: a */
    public static void m133207a(C32456j c32456j, File file) throws IOException {
        try {
            Path path = file.toPath();
            C32750e0.m133154D(path, c32456j.m132189P());
            C32750e0.m133155E(path, c32456j.m132132m());
        } catch (NoSuchMethodError unused) {
            C32750e0.m133156F(file, c32456j.m132132m());
        }
    }

    /* renamed from: b */
    public static AbstractC2912h m133208b(C32464r c32464r) throws IOException {
        if (c32464r.m132265m().getName().endsWith(C32752f0.f126361y)) {
            return new C2910f(c32464r.m132265m());
        }
        return new C2917m(c32464r.m132265m(), c32464r.m132267o(), c32464r.m132259e().m132165d());
    }

    /* renamed from: c */
    public static C2915k m133209c(C32464r c32464r, C32456j c32456j, char[] cArr) throws IOException {
        AbstractC2912h abstractC2912hM133208b;
        try {
            abstractC2912hM133208b = m133208b(c32464r);
        } catch (IOException e11) {
            e = e11;
            abstractC2912hM133208b = null;
        }
        try {
            abstractC2912hM133208b.mo4056a(c32456j);
            C2915k c2915k = new C2915k(abstractC2912hM133208b, cArr);
            if (c2915k.m4064D(c32456j, false) != null) {
                return c2915k;
            }
            throw new ZipException("Could not locate local file header for corresponding file header");
        } catch (IOException e12) {
            e = e12;
            if (abstractC2912hM133208b != null) {
                abstractC2912hM133208b.close();
            }
            throw e;
        }
    }
}
