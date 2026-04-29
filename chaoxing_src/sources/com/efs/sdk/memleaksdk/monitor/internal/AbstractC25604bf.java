package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25604bf implements Serializable {

    /* renamed from: b */
    @NotNull
    public static final a f97797b = new a(0);
    private static final long serialVersionUID = -2287572510360910916L;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bf$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    private AbstractC25604bf() {
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo104549a();

    @NotNull
    /* renamed from: c */
    public abstract List<C25605bg> mo104551c();

    public /* synthetic */ AbstractC25604bf(byte b11) {
        this();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (m104727d() != null) {
            str = m104727d() + " bytes retained by leaking objects\n";
        } else {
            str = "";
        }
        sb2.append(str);
        if (mo104551c().size() > 1) {
            str2 = "Displaying only 1 leak trace out of " + mo104551c().size() + " with the same signature\n";
        }
        sb2.append(str2);
        sb2.append("Signature: ");
        sb2.append(mo104549a());
        sb2.append('\n');
        sb2.append((C25605bg) C35411r0.m143185G2(mo104551c()));
        return sb2.toString();
    }

    @Nullable
    /* renamed from: d */
    public final Integer m104727d() {
        if (((C25605bg) C35411r0.m143185G2(mo104551c())).m104729a() == null) {
            return null;
        }
        Iterator<T> it = mo104551c().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer numM104729a = ((C25605bg) it.next()).m104729a();
            C35645f0.m144273m(numM104729a);
            iIntValue += numM104729a.intValue();
        }
        return Integer.valueOf(iIntValue);
    }
}
