package m60;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.InterfaceC35272c;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmNameResolverBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1208#2,2:107\n1238#2,4:109\n*S KotlinDebug\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n*L\n101#1:107,2\n101#1:109,4\n*E\n"})
/* renamed from: m60.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37676g implements InterfaceC35272c {

    /* renamed from: d */
    @NotNull
    public static final a f138761d = new a(null);

    /* renamed from: e */
    @NotNull
    public static final String f138762e;

    /* renamed from: f */
    @NotNull
    public static final List<String> f138763f;

    /* renamed from: g */
    @NotNull
    public static final Map<String, Integer> f138764g;

    /* renamed from: a */
    @NotNull
    public final String[] f138765a;

    /* renamed from: b */
    @NotNull
    public final Set<Integer> f138766b;

    /* renamed from: c */
    @NotNull
    public final List<JvmProtoBuf.StringTableTypes.Record> f138767c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m60.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m60.g$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f138768a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f138768a = iArr;
        }
    }

    static {
        String strM143370r3 = C35411r0.m143370r3(C35381h0.m142542Q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f138762e = strM143370r3;
        List<String> listM142542Q = C35381h0.m142542Q(strM143370r3 + "/Any", strM143370r3 + "/Nothing", strM143370r3 + "/Unit", strM143370r3 + "/Throwable", strM143370r3 + "/Number", strM143370r3 + "/Byte", strM143370r3 + "/Double", strM143370r3 + "/Float", strM143370r3 + "/Int", strM143370r3 + "/Long", strM143370r3 + "/Short", strM143370r3 + "/Boolean", strM143370r3 + "/Char", strM143370r3 + "/CharSequence", strM143370r3 + "/String", strM143370r3 + "/Comparable", strM143370r3 + "/Enum", strM143370r3 + "/Array", strM143370r3 + "/ByteArray", strM143370r3 + "/DoubleArray", strM143370r3 + "/FloatArray", strM143370r3 + "/IntArray", strM143370r3 + "/LongArray", strM143370r3 + "/ShortArray", strM143370r3 + "/BooleanArray", strM143370r3 + "/CharArray", strM143370r3 + "/Cloneable", strM143370r3 + "/Annotation", strM143370r3 + "/collections/Iterable", strM143370r3 + "/collections/MutableIterable", strM143370r3 + "/collections/Collection", strM143370r3 + "/collections/MutableCollection", strM143370r3 + "/collections/List", strM143370r3 + "/collections/MutableList", strM143370r3 + "/collections/Set", strM143370r3 + "/collections/MutableSet", strM143370r3 + "/collections/Map", strM143370r3 + "/collections/MutableMap", strM143370r3 + "/collections/Map.Entry", strM143370r3 + "/collections/MutableMap.MutableEntry", strM143370r3 + "/collections/Iterator", strM143370r3 + "/collections/MutableIterator", strM143370r3 + "/collections/ListIterator", strM143370r3 + "/collections/MutableListIterator");
        f138763f = listM142542Q;
        Iterable<C35435z0> iterableM143348m6 = C35411r0.m143348m6(listM142542Q);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterableM143348m6, 10)), 16));
        for (C35435z0 c35435z0 : iterableM143348m6) {
            linkedHashMap.put((String) c35435z0.m143477f(), Integer.valueOf(c35435z0.m143476e()));
        }
        f138764g = linkedHashMap;
    }

    public C37676g(@NotNull String[] strings, @NotNull Set<Integer> localNameIndices, @NotNull List<JvmProtoBuf.StringTableTypes.Record> records) {
        C35645f0.m144276p(strings, "strings");
        C35645f0.m144276p(localNameIndices, "localNameIndices");
        C35645f0.m144276p(records, "records");
        this.f138765a = strings;
        this.f138766b = localNameIndices;
        this.f138767c = records;
    }

    @Override // k60.InterfaceC35272c
    /* renamed from: b */
    public boolean mo140395b(int i11) {
        return this.f138766b.contains(Integer.valueOf(i11));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    @Override // k60.InterfaceC35272c
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getString(int i11) {
        String string;
        JvmProtoBuf.StringTableTypes.Record record = this.f138767c.get(i11);
        if (record.hasString()) {
            string = record.getString();
        } else if (record.hasPredefinedIndex()) {
            List<String> list = f138763f;
            int size = list.size();
            int predefinedIndex = record.getPredefinedIndex();
            string = (predefinedIndex < 0 || predefinedIndex >= size) ? this.f138765a[i11] : list.get(record.getPredefinedIndex());
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            C35645f0.m144275o(substringIndexList, "substringIndexList");
            Integer begin = substringIndexList.get(0);
            Integer end = substringIndexList.get(1);
            C35645f0.m144275o(begin, "begin");
            if (begin.intValue() >= 0) {
                int iIntValue = begin.intValue();
                C35645f0.m144275o(end, "end");
                if (iIntValue <= end.intValue() && end.intValue() <= string.length()) {
                    C35645f0.m144275o(string, "string");
                    string = string.substring(begin.intValue(), end.intValue());
                    C35645f0.m144275o(string, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        String string2 = string;
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            C35645f0.m144275o(replaceCharList, "replaceCharList");
            Integer num = replaceCharList.get(0);
            Integer num2 = replaceCharList.get(1);
            C35645f0.m144275o(string2, "string");
            string2 = C36670g0.m149946y2(string2, (char) num.intValue(), (char) num2.intValue(), false, 4, null);
        }
        String string3 = string2;
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i12 = b.f138768a[operation.ordinal()];
        if (i12 == 2) {
            C35645f0.m144275o(string3, "string");
            string3 = C36670g0.m149946y2(string3, '$', '.', false, 4, null);
        } else if (i12 == 3) {
            if (string3.length() >= 2) {
                C35645f0.m144275o(string3, "string");
                string3 = string3.substring(1, string3.length() - 1);
                C35645f0.m144275o(string3, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String string4 = string3;
            C35645f0.m144275o(string4, "string");
            string3 = C36670g0.m149946y2(string4, '$', '.', false, 4, null);
        }
        C35645f0.m144275o(string3, "string");
        return string3;
    }

    @Override // k60.InterfaceC35272c
    @NotNull
    /* renamed from: a */
    public String mo140394a(int i11) {
        return getString(i11);
    }
}
