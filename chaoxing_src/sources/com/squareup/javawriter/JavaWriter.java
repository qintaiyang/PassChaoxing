package com.squareup.javawriter;

import com.alibaba.android.arouter.utils.C3734b;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.lang.model.element.Modifier;
import kotlin.text.C36700v0;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class JavaWriter implements Closeable {

    /* renamed from: e */
    public static final Pattern f114559e = Pattern.compile("(?:[\\w$]+\\.)*([\\w\\.*$]+)");

    /* renamed from: f */
    public static final String f114560f = "  ";

    /* renamed from: b */
    public String f114562b;

    /* renamed from: d */
    public final Writer f114564d;

    /* renamed from: a */
    public final Map<String, String> f114561a = new LinkedHashMap();

    /* renamed from: c */
    public final List<Scope> f114563c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Scope {
        TYPE_DECLARATION,
        ABSTRACT_METHOD,
        NON_ABSTRACT_METHOD,
        CONTROL_FLOW,
        ANNOTATION_ATTRIBUTE,
        ANNOTATION_ARRAY_VALUE,
        INITIALIZER
    }

    /* renamed from: a1 */
    public static String m121917a1(Class<?> cls, String... strArr) {
        if (strArr.length == 0) {
            return cls.getCanonicalName();
        }
        if (cls.getTypeParameters().length != strArr.length) {
            throw new IllegalArgumentException();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cls.getCanonicalName());
        sb2.append("<");
        sb2.append(strArr[0]);
        for (int i11 = 1; i11 < strArr.length; i11++) {
            sb2.append(", ");
            sb2.append(strArr[i11]);
        }
        sb2.append(">");
        return sb2.toString();
    }

    /* renamed from: K0 */
    public JavaWriter m121929K0() throws IOException {
        return m121930L0(null);
    }

    /* renamed from: c0 */
    public JavaWriter m121944c0(String str, String str2, Set<Modifier> set) throws IOException {
        return m121945f0(str, str2, set, null, new String[0]);
    }

    /* renamed from: m0 */
    public JavaWriter m121952m0(Class<? extends Annotation> cls) throws IOException {
        return m121959r0(m121917a1(cls, new String[0]), Collections.EMPTY_MAP);
    }

    /* renamed from: n0 */
    public JavaWriter m121953n0(Class<? extends Annotation> cls, Object obj) throws IOException {
        return m121958q0(m121917a1(cls, new String[0]), obj);
    }

    /* renamed from: o0 */
    public JavaWriter m121954o0(Class<? extends Annotation> cls, Map<String, ?> map) throws IOException {
        return m121959r0(m121917a1(cls, new String[0]), map);
    }

    /* renamed from: y0 */
    public JavaWriter m121967y0(String str, String str2, Set<Modifier> set) throws IOException {
        return m121968z0(str, str2, set, null);
    }

    /* renamed from: T0 */
    public static EnumSet<Modifier> m121915T0(int i11) {
        EnumSet<Modifier> enumSetNoneOf = EnumSet.noneOf(Modifier.class);
        if ((i11 & 1) != 0) {
            enumSetNoneOf.add(Modifier.PUBLIC);
        }
        if ((i11 & 2) != 0) {
            enumSetNoneOf.add(Modifier.PRIVATE);
        }
        if ((i11 & 4) != 0) {
            enumSetNoneOf.add(Modifier.PROTECTED);
        }
        if ((i11 & 8) != 0) {
            enumSetNoneOf.add(Modifier.STATIC);
        }
        if ((i11 & 16) != 0) {
            enumSetNoneOf.add(Modifier.FINAL);
        }
        if ((i11 & 1024) != 0) {
            enumSetNoneOf.add(Modifier.ABSTRACT);
        }
        if ((i11 & 32) != 0) {
            enumSetNoneOf.add(Modifier.SYNCHRONIZED);
        }
        if ((i11 & 128) != 0) {
            enumSetNoneOf.add(Modifier.TRANSIENT);
        }
        if ((i11 & 64) != 0) {
            enumSetNoneOf.add(Modifier.VOLATILE);
        }
        return enumSetNoneOf;
    }

    /* renamed from: Z0 */
    public static String m121916Z0(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C36700v0.f136558b);
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\f') {
                sb2.append("\\f");
            } else if (cCharAt == '\r') {
                sb2.append("\\r");
            } else if (cCharAt == '\"') {
                sb2.append("\\\"");
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        sb2.append("\\b");
                        break;
                    case '\t':
                        sb2.append("\\t");
                        break;
                    case '\n':
                        sb2.append("\\n");
                        break;
                    default:
                        if (Character.isISOControl(cCharAt)) {
                            sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            break;
                        } else {
                            sb2.append(cCharAt);
                            break;
                        }
                }
            } else {
                sb2.append("\\\\");
            }
        }
        sb2.append(C36700v0.f136558b);
        return sb2.toString();
    }

    /* renamed from: A0 */
    public JavaWriter m121918A0(Collection<String> collection) throws IOException {
        Iterator it = new TreeSet(collection).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Matcher matcher = f114559e.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException(str);
            }
            if (this.f114561a.put(str, matcher.group(1)) != null) {
                throw new IllegalArgumentException(str);
            }
            this.f114564d.write("import ");
            this.f114564d.write(str);
            this.f114564d.write(";\n");
        }
        return this;
    }

    /* renamed from: D0 */
    public final void m121922D0(Set<Modifier> set) throws IOException {
        if (!(set instanceof EnumSet)) {
            set = EnumSet.copyOf((Collection) set);
        }
        Iterator<Modifier> it = set.iterator();
        while (it.hasNext()) {
            this.f114564d.append((CharSequence) it.next().toString()).append(C34207e.f129636e);
        }
    }

    /* renamed from: E0 */
    public JavaWriter m121923E0(String str) throws IOException {
        if (this.f114562b != null) {
            throw new IllegalStateException();
        }
        if (str.isEmpty()) {
            this.f114562b = "";
            return this;
        }
        this.f114564d.write("package ");
        this.f114564d.write(str);
        this.f114564d.write(";\n\n");
        this.f114562b = str + C3734b.f7400h;
        return this;
    }

    /* renamed from: H0 */
    public JavaWriter m121926H0(Collection<String> collection) throws IOException {
        Iterator it = new TreeSet(collection).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Matcher matcher = f114559e.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException(str);
            }
            if (this.f114561a.put(str, matcher.group(1)) != null) {
                throw new IllegalArgumentException(str);
            }
            this.f114564d.write("import static ");
            this.f114564d.write(str);
            this.f114564d.write(";\n");
        }
        return this;
    }

    /* renamed from: J0 */
    public final JavaWriter m121928J0(String str) throws IOException {
        this.f114564d.write(m121951l0(str));
        return this;
    }

    /* renamed from: L0 */
    public JavaWriter m121930L0(String str) throws IOException {
        m121941X0(Scope.CONTROL_FLOW);
        m121935Q0();
        if (str == null) {
            this.f114564d.write("}\n");
            return this;
        }
        this.f114564d.write("} ");
        this.f114564d.write(str);
        this.f114564d.write(";\n");
        return this;
    }

    /* renamed from: M0 */
    public JavaWriter m121931M0() throws IOException {
        m121941X0(Scope.INITIALIZER);
        m121935Q0();
        this.f114564d.write("}\n");
        return this;
    }

    /* renamed from: O0 */
    public JavaWriter m121933O0() throws IOException {
        m121941X0(Scope.TYPE_DECLARATION);
        m121935Q0();
        this.f114564d.write("}\n");
        return this;
    }

    /* renamed from: P0 */
    public final void m121934P0() throws IOException {
        int size = this.f114563c.size() + 2;
        for (int i11 = 0; i11 < size; i11++) {
            this.f114564d.write("  ");
        }
    }

    /* renamed from: Q0 */
    public final void m121935Q0() throws IOException {
        int size = this.f114563c.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f114564d.write("  ");
        }
    }

    /* renamed from: R0 */
    public final boolean m121936R0(String str) {
        return this.f114561a.values().contains(str);
    }

    /* renamed from: S0 */
    public final boolean m121937S0(String str) {
        if (!str.startsWith(this.f114562b)) {
            return false;
        }
        if (str.indexOf(46, this.f114562b.length()) == -1) {
            return true;
        }
        int iIndexOf = str.indexOf(46);
        return str.substring(iIndexOf + 1, iIndexOf + 2).matches("[A-Z]");
    }

    /* renamed from: U0 */
    public JavaWriter m121938U0(String str) throws IOException {
        Scope scope = Scope.CONTROL_FLOW;
        m121941X0(scope);
        m121935Q0();
        m121942Y0(scope);
        this.f114564d.write("} ");
        this.f114564d.write(str);
        this.f114564d.write(" {\n");
        return this;
    }

    /* renamed from: V0 */
    public final Scope m121939V0() {
        return this.f114563c.get(r0.size() - 1);
    }

    /* renamed from: W0 */
    public final Scope m121940W0() {
        return this.f114563c.remove(r0.size() - 1);
    }

    /* renamed from: X0 */
    public final void m121941X0(Scope scope) {
        if (this.f114563c.remove(r0.size() - 1) != scope) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: Y0 */
    public final void m121942Y0(Scope scope) {
        this.f114563c.add(scope);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f114564d.close();
    }

    /* renamed from: l0 */
    public String m121951l0(String str) {
        StringBuilder sb2 = new StringBuilder();
        if (this.f114562b == null) {
            throw new IllegalStateException();
        }
        Matcher matcher = f114559e.matcher(str);
        int iEnd = 0;
        while (true) {
            boolean zFind = matcher.find(iEnd);
            sb2.append((CharSequence) str, iEnd, zFind ? matcher.start() : str.length());
            if (!zFind) {
                return sb2.toString();
            }
            String strGroup = matcher.group(0);
            String str2 = this.f114561a.get(strGroup);
            if (str2 != null) {
                sb2.append(str2);
            } else if (m121937S0(strGroup)) {
                String strSubstring = strGroup.substring(this.f114562b.length());
                if (m121936R0(strSubstring)) {
                    sb2.append(strGroup);
                } else {
                    sb2.append(strSubstring);
                }
            } else if (strGroup.startsWith("java.lang.")) {
                sb2.append(strGroup.substring(10));
            } else {
                sb2.append(strGroup);
            }
            iEnd = matcher.end();
        }
    }

    /* renamed from: p0 */
    public JavaWriter m121956p0(String str) throws IOException {
        return m121959r0(str, Collections.EMPTY_MAP);
    }

    /* renamed from: q */
    public JavaWriter m121957q(String str, String str2) throws IOException {
        return m121945f0(str, str2, EnumSet.noneOf(Modifier.class), null, new String[0]);
    }

    /* renamed from: s0 */
    public final JavaWriter m121960s0(Object obj) throws IOException {
        if (!(obj instanceof Object[])) {
            this.f114564d.write(obj.toString());
            return this;
        }
        this.f114564d.write("{");
        m121942Y0(Scope.ANNOTATION_ARRAY_VALUE);
        boolean z11 = true;
        for (Object obj2 : (Object[]) obj) {
            if (z11) {
                this.f114564d.write("\n");
                z11 = false;
            } else {
                this.f114564d.write(",\n");
            }
            m121935Q0();
            this.f114564d.write(obj2.toString());
        }
        m121941X0(Scope.ANNOTATION_ARRAY_VALUE);
        this.f114564d.write("\n");
        m121935Q0();
        this.f114564d.write(C37850f.f139769d);
        return this;
    }

    /* renamed from: t0 */
    public JavaWriter m121961t0() throws IOException {
        this.f114564d.write("\n");
        return this;
    }

    /* renamed from: v0 */
    public JavaWriter m121964v0(String str, String str2) throws IOException {
        return m121968z0(str, str2, EnumSet.noneOf(Modifier.class), null);
    }

    public JavaWriter(Writer writer) {
        this.f114564d = writer;
    }

    /* renamed from: B0 */
    public JavaWriter m121919B0(String... strArr) throws IOException {
        return m121918A0(Arrays.asList(strArr));
    }

    /* renamed from: C0 */
    public JavaWriter m121920C0(String str, Object... objArr) throws IOException {
        String str2 = String.format(str, objArr);
        m121935Q0();
        this.f114564d.write("/**\n");
        for (String str3 : str2.split("\n")) {
            m121935Q0();
            this.f114564d.write(" * ");
            this.f114564d.write(str3);
            this.f114564d.write("\n");
        }
        m121935Q0();
        this.f114564d.write(" */\n");
        return this;
    }

    @Deprecated
    /* renamed from: D */
    public JavaWriter m121921D(String str, String str2, int i11, String str3, String... strArr) throws IOException {
        return m121945f0(str, str2, m121915T0(i11), str3, strArr);
    }

    /* renamed from: F0 */
    public JavaWriter m121924F0(String str, Object... objArr) throws IOException {
        m121935Q0();
        this.f114564d.write("// ");
        this.f114564d.write(String.format(str, objArr));
        this.f114564d.write("\n");
        return this;
    }

    /* renamed from: G0 */
    public JavaWriter m121925G0(String str, Object... objArr) throws IOException {
        m121949i0();
        String[] strArrSplit = String.format(str, objArr).split("\n", -1);
        m121935Q0();
        this.f114564d.write(strArrSplit[0]);
        for (int i11 = 1; i11 < strArrSplit.length; i11++) {
            this.f114564d.write("\n");
            m121934P0();
            this.f114564d.write(strArrSplit[i11]);
        }
        this.f114564d.write(";\n");
        return this;
    }

    /* renamed from: I0 */
    public JavaWriter m121927I0(String... strArr) throws IOException {
        return m121926H0(Arrays.asList(strArr));
    }

    /* renamed from: N0 */
    public JavaWriter m121932N0() throws IOException {
        Scope scopeM121940W0 = m121940W0();
        if (scopeM121940W0 == Scope.NON_ABSTRACT_METHOD) {
            m121935Q0();
            this.f114564d.write("}\n");
            return this;
        }
        if (scopeM121940W0 == Scope.ABSTRACT_METHOD) {
            return this;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public JavaWriter m121943b(String str) throws IOException {
        m121949i0();
        m121935Q0();
        this.f114564d.write(str);
        this.f114564d.write(" {\n");
        m121942Y0(Scope.CONTROL_FLOW);
        return this;
    }

    /* renamed from: f0 */
    public JavaWriter m121945f0(String str, String str2, Set<Modifier> set, String str3, String... strArr) throws IOException {
        m121935Q0();
        m121922D0(set);
        this.f114564d.write(str2);
        this.f114564d.write(" ");
        m121928J0(str);
        if (str3 != null) {
            this.f114564d.write(" extends ");
            m121928J0(str3);
        }
        if (strArr.length > 0) {
            this.f114564d.write("\n");
            m121935Q0();
            this.f114564d.write("    implements ");
            for (int i11 = 0; i11 < strArr.length; i11++) {
                if (i11 != 0) {
                    this.f114564d.write(", ");
                }
                m121928J0(strArr[i11]);
            }
        }
        this.f114564d.write(" {\n");
        m121942Y0(Scope.TYPE_DECLARATION);
        return this;
    }

    /* renamed from: g */
    public JavaWriter m121946g(boolean z11) throws IOException {
        m121935Q0();
        if (z11) {
            this.f114564d.write("static");
            this.f114564d.write(" {\n");
        } else {
            this.f114564d.write("{\n");
        }
        m121942Y0(Scope.INITIALIZER);
        return this;
    }

    @Deprecated
    /* renamed from: h */
    public JavaWriter m121947h(String str, String str2, int i11, List<String> list, List<String> list2) throws IOException {
        return m121950j(str, str2, m121915T0(i11), list, list2);
    }

    @Deprecated
    /* renamed from: i */
    public JavaWriter m121948i(String str, String str2, int i11, String... strArr) throws IOException {
        return m121950j(str, str2, m121915T0(i11), Arrays.asList(strArr), null);
    }

    /* renamed from: i0 */
    public final void m121949i0() {
        Scope scopeM121939V0 = m121939V0();
        if (scopeM121939V0 != Scope.NON_ABSTRACT_METHOD && scopeM121939V0 != Scope.CONTROL_FLOW && scopeM121939V0 != Scope.INITIALIZER) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: j */
    public JavaWriter m121950j(String str, String str2, Set<Modifier> set, List<String> list, List<String> list2) throws IOException {
        m121935Q0();
        m121922D0(set);
        if (str != null) {
            m121928J0(str);
            this.f114564d.write(" ");
            this.f114564d.write(str2);
        } else {
            m121928J0(str2);
        }
        this.f114564d.write("(");
        if (list != null) {
            int i11 = 0;
            while (i11 < list.size()) {
                if (i11 != 0) {
                    this.f114564d.write(", ");
                }
                int i12 = i11 + 1;
                m121928J0(list.get(i11));
                this.f114564d.write(" ");
                i11 += 2;
                m121928J0(list.get(i12));
            }
        }
        this.f114564d.write(")");
        if (list2 != null && list2.size() > 0) {
            this.f114564d.write("\n");
            m121935Q0();
            this.f114564d.write("    throws ");
            for (int i13 = 0; i13 < list2.size(); i13++) {
                if (i13 != 0) {
                    this.f114564d.write(", ");
                }
                m121928J0(list2.get(i13));
            }
        }
        if (set.contains(Modifier.ABSTRACT)) {
            this.f114564d.write(";\n");
            m121942Y0(Scope.ABSTRACT_METHOD);
            return this;
        }
        this.f114564d.write(" {\n");
        m121942Y0(Scope.NON_ABSTRACT_METHOD);
        return this;
    }

    /* renamed from: p */
    public JavaWriter m121955p(String str, String str2, Set<Modifier> set, String... strArr) throws IOException {
        return m121950j(str, str2, set, Arrays.asList(strArr), null);
    }

    /* renamed from: q0 */
    public JavaWriter m121958q0(String str, Object obj) throws IOException {
        m121935Q0();
        this.f114564d.write("@");
        m121928J0(str);
        this.f114564d.write("(");
        m121960s0(obj);
        this.f114564d.write(")");
        this.f114564d.write("\n");
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JavaWriter m121959r0(String str, Map<String, ?> map) throws IOException {
        m121935Q0();
        this.f114564d.write("@");
        m121928J0(str);
        int size = map.size();
        if (size != 0) {
            boolean z11 = true;
            if (size == 1) {
                Map.Entry<String, ?> next = map.entrySet().iterator().next();
                if ("value".equals(next.getKey())) {
                    this.f114564d.write("(");
                    m121960s0(next.getValue());
                    this.f114564d.write(")");
                }
            } else {
                this.f114564d.write("(");
                m121942Y0(Scope.ANNOTATION_ATTRIBUTE);
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    if (z11) {
                        this.f114564d.write("\n");
                        z11 = false;
                    } else {
                        this.f114564d.write(",\n");
                    }
                    m121935Q0();
                    this.f114564d.write(entry.getKey());
                    this.f114564d.write(" = ");
                    m121960s0(entry.getValue());
                }
                m121941X0(Scope.ANNOTATION_ATTRIBUTE);
                this.f114564d.write("\n");
                m121935Q0();
                this.f114564d.write(")");
            }
        }
        this.f114564d.write("\n");
        return this;
    }

    /* renamed from: u0 */
    public JavaWriter m121962u0(String str) throws IOException {
        m121935Q0();
        this.f114564d.write(str);
        this.f114564d.write(",\n");
        return this;
    }

    @Deprecated
    /* renamed from: v */
    public JavaWriter m121963v(String str, String str2, int i11) throws IOException {
        return m121945f0(str, str2, m121915T0(i11), null, new String[0]);
    }

    @Deprecated
    /* renamed from: w0 */
    public JavaWriter m121965w0(String str, String str2, int i11) throws IOException {
        return m121968z0(str, str2, m121915T0(i11), null);
    }

    @Deprecated
    /* renamed from: x0 */
    public JavaWriter m121966x0(String str, String str2, int i11, String str3) throws IOException {
        return m121968z0(str, str2, m121915T0(i11), str3);
    }

    /* renamed from: z0 */
    public JavaWriter m121968z0(String str, String str2, Set<Modifier> set, String str3) throws IOException {
        m121935Q0();
        m121922D0(set);
        m121928J0(str);
        this.f114564d.write(" ");
        this.f114564d.write(str2);
        if (str3 != null) {
            this.f114564d.write(" = ");
            this.f114564d.write(str3);
        }
        this.f114564d.write(";\n");
        return this;
    }
}
