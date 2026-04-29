package k60;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k60.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35273d implements InterfaceC35272c {

    /* renamed from: a */
    @NotNull
    public final ProtoBuf.StringTable f133248a;

    /* renamed from: b */
    @NotNull
    public final ProtoBuf.QualifiedNameTable f133249b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k60.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133250a;

        static {
            int[] iArr = new int[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.values().length];
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133250a = iArr;
        }
    }

    public C35273d(@NotNull ProtoBuf.StringTable strings, @NotNull ProtoBuf.QualifiedNameTable qualifiedNames) {
        C35645f0.m144276p(strings, "strings");
        C35645f0.m144276p(qualifiedNames, "qualifiedNames");
        this.f133248a = strings;
        this.f133249b = qualifiedNames;
    }

    /* renamed from: c */
    public final Triple<List<String>, List<String>, Boolean> m140396c(int i11) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z11 = false;
        while (i11 != -1) {
            ProtoBuf.QualifiedNameTable.QualifiedName qualifiedName = this.f133249b.getQualifiedName(i11);
            String string = this.f133248a.getString(qualifiedName.getShortName());
            ProtoBuf.QualifiedNameTable.QualifiedName.Kind kind = qualifiedName.getKind();
            C35645f0.m144273m(kind);
            int i12 = a.f133250a[kind.ordinal()];
            if (i12 == 1) {
                linkedList2.addFirst(string);
            } else if (i12 == 2) {
                linkedList.addFirst(string);
            } else if (i12 == 3) {
                linkedList2.addFirst(string);
                z11 = true;
            }
            i11 = qualifiedName.getParentQualifiedName();
        }
        return new Triple<>(linkedList, linkedList2, Boolean.valueOf(z11));
    }

    @Override // k60.InterfaceC35272c
    @NotNull
    public String getString(int i11) {
        String string = this.f133248a.getString(i11);
        C35645f0.m144275o(string, "strings.getString(index)");
        return string;
    }

    @Override // k60.InterfaceC35272c
    @NotNull
    /* renamed from: a */
    public String mo140394a(int i11) {
        Triple<List<String>, List<String>, Boolean> tripleM140396c = m140396c(i11);
        List<String> listComponent1 = tripleM140396c.component1();
        String strM143370r3 = C35411r0.m143370r3(tripleM140396c.component2(), C3734b.f7400h, null, null, 0, null, null, 62, null);
        if (listComponent1.isEmpty()) {
            return strM143370r3;
        }
        return C35411r0.m143370r3(listComponent1, "/", null, null, 0, null, null, 62, null) + '/' + strM143370r3;
    }

    @Override // k60.InterfaceC35272c
    /* renamed from: b */
    public boolean mo140395b(int i11) {
        return m140396c(i11).getThird().booleanValue();
    }
}
