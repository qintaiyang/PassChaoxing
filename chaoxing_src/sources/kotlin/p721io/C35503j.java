package kotlin.p721io;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFilePathComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1563#2:150\n1634#2,3:151\n*S KotlinDebug\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n*L\n134#1:150\n134#1:151,3\n*E\n"})
/* renamed from: kotlin.io.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35503j {
    @NotNull
    /* renamed from: a */
    public static final File m143816a(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        return new File(m143818c(file));
    }

    /* renamed from: b */
    public static final int m143817b(String str) {
        int iM150104I3;
        char c11 = File.separatorChar;
        int iM150104I32 = C36680l0.m150104I3(str, c11, 0, false, 4, null);
        if (iM150104I32 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c11 || (iM150104I3 = C36680l0.m150104I3(str, c11, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iM150104I33 = C36680l0.m150104I3(str, c11, iM150104I3 + 1, false, 4, null);
            return iM150104I33 >= 0 ? iM150104I33 + 1 : str.length();
        }
        if (iM150104I32 > 0 && str.charAt(iM150104I32 - 1) == ':') {
            return iM150104I32 + 1;
        }
        if (iM150104I32 == -1 && C36680l0.m150229s3(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    @NotNull
    /* renamed from: c */
    public static final String m143818c(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        String path = file.getPath();
        C35645f0.m144275o(path, "getPath(...)");
        String path2 = file.getPath();
        C35645f0.m144275o(path2, "getPath(...)");
        String strSubstring = path.substring(0, m143817b(path2));
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: d */
    public static final boolean m143819d(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        String path = file.getPath();
        C35645f0.m144275o(path, "getPath(...)");
        return m143817b(path) > 0;
    }

    @NotNull
    /* renamed from: e */
    public static final File m143820e(@NotNull File file, int i11, int i12) {
        C35645f0.m144276p(file, "<this>");
        return m143821f(file).m143801j(i11, i12);
    }

    @NotNull
    /* renamed from: f */
    public static final C35500g m143821f(@NotNull File file) {
        List listM142535J;
        C35645f0.m144276p(file, "<this>");
        String path = file.getPath();
        C35645f0.m144273m(path);
        int iM143817b = m143817b(path);
        String strSubstring = path.substring(0, iM143817b);
        C35645f0.m144275o(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iM143817b);
        C35645f0.m144275o(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            listM142535J = C35381h0.m142535J();
        } else {
            List listM150211n5 = C36680l0.m150211n5(strSubstring2, new char[]{File.separatorChar}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM150211n5, 10));
            Iterator it = listM150211n5.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            listM142535J = arrayList;
        }
        return new C35500g(new File(strSubstring), listM142535J);
    }
}
