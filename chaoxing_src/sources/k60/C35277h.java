package k60;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k60.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35277h {

    /* renamed from: b */
    @NotNull
    public static final a f133252b = new a(null);

    /* renamed from: c */
    @NotNull
    public static final C35277h f133253c = new C35277h(C35381h0.m142535J());

    /* renamed from: a */
    @NotNull
    public final List<ProtoBuf.VersionRequirement> f133254a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k60.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C35277h m140421a(@NotNull ProtoBuf.VersionRequirementTable table) {
            C35645f0.m144276p(table, "table");
            if (table.getRequirementCount() == 0) {
                return m140422b();
            }
            List<ProtoBuf.VersionRequirement> requirementList = table.getRequirementList();
            C35645f0.m144275o(requirementList, "table.requirementList");
            return new C35277h(requirementList, null);
        }

        @NotNull
        /* renamed from: b */
        public final C35277h m140422b() {
            return C35277h.f133253c;
        }
    }

    public /* synthetic */ C35277h(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public C35277h(List<ProtoBuf.VersionRequirement> list) {
        this.f133254a = list;
    }
}
