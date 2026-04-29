package m60;

import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import j50.C35072o;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37671b {

    /* renamed from: a */
    @NotNull
    public static final C37671b f138744a = new C37671b();

    /* renamed from: b */
    @NotNull
    public static final String f138745b = C35411r0.m143370r3(C35381h0.m142542Q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* renamed from: c */
    @NotNull
    public static final Map<String, String> f138746c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM142542Q = C35381h0.m142542Q("Boolean", "Z", "Char", "C", "Byte", NBSSpanMetricUnit.Byte, "Short", ExifInterface.LATITUDE_SOUTH, "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM139118c = C35072o.m139118c(0, listM142542Q.size() - 1, 2);
        if (iM139118c >= 0) {
            int i11 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f138745b;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listM142542Q.get(i11));
                int i12 = i11 + 1;
                linkedHashMap.put(sb2.toString(), listM142542Q.get(i12));
                linkedHashMap.put(str + '/' + ((String) listM142542Q.get(i11)) + "Array", '[' + ((String) listM142542Q.get(i12)));
                if (i11 == iM139118c) {
                    break;
                } else {
                    i11 += 2;
                }
            }
        }
        linkedHashMap.put(f138745b + "/Unit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        m154759a(linkedHashMap, "Any", "java/lang/Object");
        m154759a(linkedHashMap, "Nothing", "java/lang/Void");
        m154759a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : C35381h0.m142542Q("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m154759a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : C35381h0.m142542Q("Iterator", "Collection", "List", "Set", TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL, "ListIterator")) {
            m154759a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m154759a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m154759a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m154759a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m154759a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m154759a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i13 = 0; i13 < 23; i13++) {
            StringBuilder sb3 = new StringBuilder();
            String str4 = f138745b;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i13);
            m154759a(linkedHashMap, "Function" + i13, sb3.toString());
            m154759a(linkedHashMap, "reflect/KFunction" + i13, str4 + "/reflect/KFunction");
        }
        for (String str5 : C35381h0.m142542Q("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m154759a(linkedHashMap, str5 + ".Companion", f138745b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f138746c = linkedHashMap;
    }

    /* renamed from: a */
    public static final void m154759a(Map<String, String> map, String str, String str2) {
        map.put(f138745b + '/' + str, 'L' + str2 + ';');
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static final String m154760b(@NotNull String classId) {
        C35645f0.m144276p(classId, "classId");
        String str = f138746c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + C36670g0.m149946y2(classId, '.', '$', false, 4, null) + ';';
    }
}
