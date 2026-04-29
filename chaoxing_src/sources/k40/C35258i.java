package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35258i {

    /* renamed from: a */
    public final InterfaceC35254e f133164a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        List<f> mo140282a();

        @NonNull
        String name();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$b */
    public interface b {
        /* renamed from: d */
        int mo140320d();

        /* renamed from: e */
        boolean mo140321e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$c */
    public interface c {
        @Nullable
        /* renamed from: a */
        String mo140301a();

        /* renamed from: c */
        boolean mo140302c();

        @Nullable
        /* renamed from: d */
        a mo140303d();

        @NonNull
        /* renamed from: e */
        Pattern mo140304e();

        /* renamed from: f */
        boolean mo140305f();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$d */
    public interface d extends b {
        @Nullable
        /* renamed from: a */
        String mo140322a();

        @NonNull
        /* renamed from: b */
        List<? extends b> mo140323b();

        /* renamed from: c */
        boolean mo140324c();

        /* renamed from: g */
        boolean mo140325g();

        @NonNull
        /* renamed from: h */
        String mo140326h();

        @NonNull
        String type();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$e */
    public interface e extends b {
        @NonNull
        /* renamed from: f */
        String mo140327f();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$f */
    public interface f {
        @NonNull
        /* renamed from: a */
        List<c> mo140328a();

        @NonNull
        String name();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.i$g */
    public interface g {
        /* renamed from: a */
        void mo140266a(@NonNull List<? extends b> list);
    }

    @NonNull
    /* renamed from: b */
    public static a m140306b(@NonNull String str, @NonNull List<f> list) {
        return new C35253d(str, list);
    }

    @NonNull
    /* renamed from: c */
    public static a m140307c(@NonNull String str, f... fVarArr) {
        return new C35253d(str, AbstractC35251b.m140267a(fVarArr));
    }

    @NonNull
    /* renamed from: g */
    public static c m140310g(@NonNull Pattern pattern) {
        return new C35257h(pattern, false, false, null, null);
    }

    @NonNull
    /* renamed from: h */
    public static c m140311h(@NonNull Pattern pattern, boolean z11) {
        return new C35257h(pattern, z11, false, null, null);
    }

    @NonNull
    /* renamed from: i */
    public static c m140312i(@NonNull Pattern pattern, boolean z11, boolean z12) {
        return new C35257h(pattern, z11, z12, null, null);
    }

    @NonNull
    /* renamed from: j */
    public static c m140313j(@NonNull Pattern pattern, boolean z11, boolean z12, @Nullable String str) {
        return new C35257h(pattern, z11, z12, str, null);
    }

    @NonNull
    /* renamed from: k */
    public static c m140314k(@NonNull Pattern pattern, boolean z11, boolean z12, @Nullable String str, @Nullable a aVar) {
        return new C35257h(pattern, z11, z12, str, aVar);
    }

    @NonNull
    /* renamed from: l */
    public static f m140315l(@NonNull String str, @NonNull List<c> list) {
        return new C35262m(str, list);
    }

    @NonNull
    /* renamed from: m */
    public static f m140316m(@NonNull String str, c... cVarArr) {
        return new C35262m(str, AbstractC35251b.m140267a(cVarArr));
    }

    @Nullable
    /* renamed from: a */
    public a m140317a(@NonNull String str) {
        return this.f133164a.mo140284b(this, str);
    }

    /* renamed from: f */
    public final void m140318f(@NonNull String str, @NonNull List<b> list, @NonNull a aVar, int i11, int i12, boolean z11, @Nullable f fVar) {
        f next;
        int i13;
        f fVar2;
        String strSubstring;
        int i14;
        boolean z12;
        Matcher matcher;
        int i15;
        int length;
        Pattern pattern;
        int i16;
        int i17;
        List<b> listSingletonList;
        int i18;
        int length2 = str.length();
        Iterator<f> it = aVar.mo140282a().iterator();
        while (it.hasNext() && (next = it.next()) != fVar) {
            for (c cVar : next.mo140328a()) {
                boolean zMo140305f = cVar.mo140305f();
                boolean zMo140302c = cVar.mo140302c();
                Pattern patternMo140304e = cVar.mo140304e();
                int i19 = 0;
                int i21 = i11;
                int length3 = i12;
                int i22 = 0;
                while (i21 < list.size()) {
                    if (list.size() > length2) {
                        throw new RuntimeException("Prism4j internal error. Number of entry nodes is greater that the text length.\nNodes: " + list + "\nText: " + str);
                    }
                    b bVar = list.get(i21);
                    int i23 = i22;
                    if (m140309e(bVar)) {
                        pattern = patternMo140304e;
                        i13 = length2;
                        i22 = i23;
                    } else {
                        String strMo140327f = ((e) bVar).mo140327f();
                        if (!zMo140302c || i21 == list.size() - 1) {
                            fVar2 = next;
                            i13 = length2;
                            strSubstring = strMo140327f;
                            i14 = 0;
                            z12 = false;
                            matcher = patternMo140304e.matcher(strMo140327f);
                            i15 = 1;
                        } else {
                            matcher = patternMo140304e.matcher(str);
                            matcher.region(length3, length2);
                            if (!matcher.find()) {
                                break;
                            }
                            int iStart = matcher.start();
                            if (zMo140305f) {
                                iStart += matcher.group(1).length();
                            }
                            int iStart2 = matcher.start() + matcher.group(i19).length();
                            int size = list.size();
                            fVar2 = next;
                            i13 = length2;
                            int iMo140320d = length3;
                            int i24 = iMo140320d;
                            int i25 = i21;
                            while (i21 < size) {
                                if (iMo140320d >= iStart2) {
                                    if (m140309e(list.get(i21))) {
                                        break;
                                    }
                                    i18 = iStart2;
                                    if (m140308d(list.get(i21 - 1))) {
                                        break;
                                    }
                                } else {
                                    i18 = iStart2;
                                }
                                iMo140320d += list.get(i21).mo140320d();
                                if (iStart >= iMo140320d) {
                                    i25++;
                                    i24 = iMo140320d;
                                }
                                i21++;
                                iStart2 = i18;
                            }
                            if (m140309e(list.get(i25))) {
                                pattern = patternMo140304e;
                                i21 = i25;
                                length3 = i24;
                                i22 = i23;
                                next = fVar2;
                            } else {
                                i15 = i21 - i25;
                                i14 = -i24;
                                strSubstring = str.substring(i24, iMo140320d);
                                i21 = i25;
                                length3 = i24;
                                z12 = true;
                            }
                        }
                        if (z12 || matcher.find()) {
                            if (zMo140305f) {
                                String strGroup = matcher.group(1);
                                length = strGroup != null ? strGroup.length() : 0;
                            } else {
                                length = i23;
                            }
                            int iStart3 = matcher.start() + i14 + length;
                            String strSubstring2 = length > 0 ? matcher.group().substring(length) : matcher.group();
                            int length4 = strSubstring2.length() + iStart3;
                            pattern = patternMo140304e;
                            for (int i26 = 0; i26 < i15; i26++) {
                                list.remove(i21);
                            }
                            if (iStart3 != 0) {
                                String strSubstring3 = strSubstring.substring(0, iStart3);
                                length3 += strSubstring3.length();
                                list.add(i21, new C35260k(strSubstring3));
                                i16 = i21 + 1;
                                i21 = i16;
                            } else {
                                i16 = i21;
                            }
                            a aVarMo140303d = cVar.mo140303d();
                            boolean z13 = aVarMo140303d != null;
                            if (z13) {
                                i17 = i16;
                                listSingletonList = m140319n(strSubstring2, aVarMo140303d);
                            } else {
                                i17 = i16;
                                listSingletonList = Collections.singletonList(new C35260k(strSubstring2));
                            }
                            List<b> list2 = listSingletonList;
                            int i27 = i21 + 1;
                            list.add(i21, new C35259j(fVar2.name(), list2, cVar.mo140301a(), strSubstring2, zMo140302c, z13));
                            if (length4 < strSubstring.length()) {
                                list.add(i27, new C35260k(strSubstring.substring(length4)));
                            }
                            if (i15 != 1) {
                                next = fVar2;
                                m140318f(str, list, aVar, i17, length3, true, next);
                            } else {
                                next = fVar2;
                            }
                            if (z11) {
                                break;
                            }
                            i22 = length;
                            i21 = i17;
                            length3 += list.get(i21).mo140320d();
                            i21++;
                            length2 = i13;
                            patternMo140304e = pattern;
                            i19 = 0;
                        } else if (z11) {
                            next = fVar2;
                            break;
                        } else {
                            pattern = patternMo140304e;
                            i22 = i23;
                            next = fVar2;
                        }
                    }
                    length3 += list.get(i21).mo140320d();
                    i21++;
                    length2 = i13;
                    patternMo140304e = pattern;
                    i19 = 0;
                }
                i13 = length2;
                length2 = i13;
            }
        }
    }

    @NonNull
    /* renamed from: n */
    public List<b> m140319n(@NonNull String str, @NonNull a aVar) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new C35260k(str));
        m140318f(str, arrayList, aVar, 0, 0, false, null);
        return arrayList;
    }

    public C35258i(@NonNull InterfaceC35254e interfaceC35254e) {
        this.f133164a = interfaceC35254e;
    }

    /* renamed from: d */
    public static boolean m140308d(@NonNull b bVar) {
        if (bVar.mo140321e() && ((d) bVar).mo140324c()) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m140309e(@NonNull b bVar) {
        return bVar.mo140321e();
    }
}
