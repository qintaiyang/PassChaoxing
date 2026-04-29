package m60;

import java.util.List;
import java.util.Set;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmNameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolver.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* renamed from: m60.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37675f extends C37676g {

    /* renamed from: h */
    @NotNull
    public final JvmProtoBuf.StringTableTypes f138760h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C37675f(@NotNull JvmProtoBuf.StringTableTypes types, @NotNull String[] strings) {
        Set setM143313f6;
        C35645f0.m144276p(types, "types");
        C35645f0.m144276p(strings, "strings");
        List<Integer> _init_$lambda$0 = types.getLocalNameList();
        if (_init_$lambda$0.isEmpty()) {
            setM143313f6 = C35424v1.m143436k();
        } else {
            C35645f0.m144275o(_init_$lambda$0, "_init_$lambda$0");
            setM143313f6 = C35411r0.m143313f6(_init_$lambda$0);
        }
        List<JvmProtoBuf.StringTableTypes.Record> recordList = types.getRecordList();
        C35645f0.m144275o(recordList, "types.recordList");
        super(strings, setM143313f6, C37677h.m154773a(recordList));
        this.f138760h = types;
    }
}
