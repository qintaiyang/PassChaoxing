package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.collections.C35378g0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Jsr305Settings {

    /* renamed from: a */
    @NotNull
    public final ReportLevel f134562a;

    /* renamed from: b */
    @Nullable
    public final ReportLevel f134563b;

    /* renamed from: c */
    @NotNull
    public final Map<C36203c, ReportLevel> f134564c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35477f0 f134565d;

    /* renamed from: e */
    public final boolean f134566e;

    /* JADX WARN: Multi-variable type inference failed */
    public Jsr305Settings(@NotNull ReportLevel globalLevel, @Nullable ReportLevel reportLevel, @NotNull Map<C36203c, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        C35645f0.m144276p(globalLevel, "globalLevel");
        C35645f0.m144276p(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f134562a = globalLevel;
        this.f134563b = reportLevel;
        this.f134564c = userDefinedLevelForSpecificAnnotation;
        this.f134565d = C35485h0.m143661c(new InterfaceC39199a<String[]>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.Jsr305Settings$description$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final String[] invoke() {
                Jsr305Settings jsr305Settings = this.this$0;
                List listM142515j = C35378g0.m142515j();
                listM142515j.add(jsr305Settings.m145901a().getDescription());
                ReportLevel reportLevelM145902b = jsr305Settings.m145902b();
                if (reportLevelM145902b != null) {
                    listM142515j.add("under-migration:" + reportLevelM145902b.getDescription());
                }
                for (Map.Entry<C36203c, ReportLevel> entry : jsr305Settings.m145903c().entrySet()) {
                    listM142515j.add('@' + entry.getKey() + ':' + entry.getValue().getDescription());
                }
                return (String[]) C35378g0.m142507b(listM142515j).toArray(new String[0]);
            }
        });
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f134566e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f134562a == jsr305Settings.f134562a && this.f134563b == jsr305Settings.f134563b && C35645f0.m144267g(this.f134564c, jsr305Settings.f134564c);
    }

    @NotNull
    /* renamed from: a */
    public final ReportLevel m145901a() {
        return this.f134562a;
    }

    @Nullable
    /* renamed from: b */
    public final ReportLevel m145902b() {
        return this.f134563b;
    }

    @NotNull
    /* renamed from: c */
    public final Map<C36203c, ReportLevel> m145903c() {
        return this.f134564c;
    }

    /* renamed from: d */
    public final boolean m145904d() {
        return this.f134566e;
    }

    public int hashCode() {
        int iHashCode = this.f134562a.hashCode() * 31;
        ReportLevel reportLevel = this.f134563b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f134564c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f134562a + ", migrationLevel=" + this.f134563b + ", userDefinedLevelForSpecificAnnotation=" + this.f134564c + ')';
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i11 & 2) != 0 ? null : reportLevel2, (i11 & 4) != 0 ? C35391k1.m142667z() : map);
    }
}
