package com.efs.sdk.memleaksdk.monitor.internal;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.al */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25583al extends AbstractC25604bf {

    /* renamed from: a */
    @NotNull
    public static final a f97561a = new a(0);
    private static final long serialVersionUID = 524928276700576863L;

    /* renamed from: c */
    @NotNull
    private final List<C25605bg> f97562c;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.al$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25583al(@NotNull List<C25605bg> leakTraces) {
        super((byte) 0);
        C35645f0.m144276p(leakTraces, "leakTraces");
        this.f97562c = leakTraces;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    /* renamed from: c */
    public List<C25605bg> mo104551c() {
        return this.f97562c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof C25583al) && C35645f0.m144267g(mo104551c(), ((C25583al) obj).mo104551c());
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    /* renamed from: a */
    public String mo104549a() {
        return ((C25605bg) C35411r0.m143185G2(mo104551c())).m104732c();
    }

    @NotNull
    /* renamed from: b */
    public String m104550b() {
        C25605bg c25605bg = (C25605bg) C35411r0.m143185G2(mo104551c());
        C25609bk c25609bk = (C25609bk) SequencesKt___SequencesKt.m149436i1(c25605bg.m104731b());
        if (c25609bk != null) {
            String str = c25609bk.f97836a.m104739a() + C3734b.f7400h + c25609bk.m104746c();
            if (str != null) {
                return str;
            }
        }
        return c25605bg.f97801c.f97819b;
    }

    public int hashCode() {
        List<C25605bg> listMo104551c = mo104551c();
        if (listMo104551c != null) {
            return listMo104551c.hashCode();
        }
        return 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25604bf
    @NotNull
    public String toString() {
        return super.toString();
    }
}
