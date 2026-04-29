package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6352u implements InterfaceC6347p {

    /* renamed from: c */
    public static final char f19549c = 9484;

    /* renamed from: d */
    public static final char f19550d = 9492;

    /* renamed from: e */
    public static final char f19551e = 9500;

    /* renamed from: f */
    public static final char f19552f = 9474;

    /* renamed from: g */
    public static final String f19553g = "──────────────────────────────────────────────────────────────────────────────";

    /* renamed from: h */
    public static final String f19554h = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: i */
    public static final String f19555i = "┌──────────────────────────────────────────────────────────────────────────────";

    /* renamed from: j */
    public static final String f19556j = "└──────────────────────────────────────────────────────────────────────────────";

    /* renamed from: k */
    public static final String f19557k = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: a */
    public int f19558a = -1;

    /* renamed from: b */
    public int f19559b = 2;

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: d */
    public void mo22905d(@NonNull String str, @Nullable String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" \n");
        sb2.append(f19555i);
        sb2.append("\n");
        sb2.append(f19552f);
        sb2.append(" Thread: ");
        sb2.append(Thread.currentThread().getName());
        sb2.append("\n");
        String strM23016c = C6350s.m23016c(this.f19558a, this.f19559b, false, null);
        if (strM23016c != null) {
            for (String str3 : strM23016c.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str3);
                sb2.append("\n");
            }
        }
        sb2.append(f19557k);
        sb2.append("\n");
        if (str2 == null) {
            sb2.append(f19552f);
            sb2.append(" ");
            sb2.append("\n");
        } else {
            for (String str4 : str2.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str4);
                sb2.append("\n");
            }
        }
        sb2.append(f19556j);
        android.util.Log.d(str, sb2.toString());
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: e */
    public void mo22907e(@NonNull String str, @Nullable String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" \n");
        sb2.append(f19555i);
        sb2.append("\n");
        sb2.append(f19552f);
        sb2.append(" Thread: ");
        sb2.append(Thread.currentThread().getName());
        sb2.append("\n");
        String strM23016c = C6350s.m23016c(this.f19558a, this.f19559b, false, null);
        if (strM23016c != null) {
            for (String str3 : strM23016c.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str3);
                sb2.append("\n");
            }
        }
        sb2.append(f19557k);
        sb2.append("\n");
        if (str2 == null) {
            sb2.append(f19552f);
            sb2.append(" ");
            sb2.append("\n");
        } else {
            for (String str4 : str2.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str4);
                sb2.append("\n");
            }
        }
        sb2.append(f19556j);
        android.util.Log.e(str, sb2.toString());
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22911w(@NonNull String str, @Nullable String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" \n");
        sb2.append(f19555i);
        sb2.append("\n");
        sb2.append(f19552f);
        sb2.append(" Thread: ");
        sb2.append(Thread.currentThread().getName());
        sb2.append("\n");
        String strM23016c = C6350s.m23016c(this.f19558a, this.f19559b, false, null);
        if (strM23016c != null) {
            for (String str3 : strM23016c.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str3);
                sb2.append("\n");
            }
        }
        sb2.append(f19557k);
        sb2.append("\n");
        if (str2 == null) {
            sb2.append(f19552f);
            sb2.append(" ");
            sb2.append("\n");
        } else {
            for (String str4 : str2.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str4);
                sb2.append("\n");
            }
        }
        sb2.append(f19556j);
        android.util.Log.w(str, sb2.toString());
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: a */
    public void mo22902a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        mo22910v(str, str2 + "\n" + C6355x.m23023e(th2));
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: b */
    public void mo22903b(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        mo22909i(str, str2 + "\n" + C6355x.m23023e(th2));
    }

    /* renamed from: c */
    public void m23018c(int i11) {
        this.f19558a = i11;
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: i */
    public void mo22909i(@NonNull String str, @Nullable String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" \n");
        sb2.append(f19555i);
        sb2.append("\n");
        sb2.append(f19552f);
        sb2.append(" Thread: ");
        sb2.append(Thread.currentThread().getName());
        sb2.append("\n");
        String strM23016c = C6350s.m23016c(this.f19558a, this.f19559b, false, null);
        if (strM23016c != null) {
            for (String str3 : strM23016c.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str3);
                sb2.append("\n");
            }
        }
        sb2.append(f19557k);
        sb2.append("\n");
        if (str2 == null) {
            sb2.append(f19552f);
            sb2.append(" ");
            sb2.append("\n");
        } else {
            for (String str4 : str2.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str4);
                sb2.append("\n");
            }
        }
        sb2.append(f19556j);
        android.util.Log.i(str, sb2.toString());
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: v */
    public void mo22910v(@NonNull String str, @Nullable String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" \n");
        sb2.append(f19555i);
        sb2.append("\n");
        sb2.append(f19552f);
        sb2.append(" Thread: ");
        sb2.append(Thread.currentThread().getName());
        sb2.append("\n");
        String strM23016c = C6350s.m23016c(this.f19558a, this.f19559b, false, null);
        if (strM23016c != null) {
            for (String str3 : strM23016c.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str3);
                sb2.append("\n");
            }
        }
        sb2.append(f19557k);
        sb2.append("\n");
        if (str2 == null) {
            sb2.append(f19552f);
            sb2.append(" ");
            sb2.append("\n");
        } else {
            for (String str4 : str2.split("\n")) {
                sb2.append(f19552f);
                sb2.append(" ");
                sb2.append(str4);
                sb2.append("\n");
            }
        }
        sb2.append(f19556j);
        android.util.Log.v(str, sb2.toString());
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: d */
    public void mo22906d(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        mo22905d(str, str2 + "\n" + C6355x.m23023e(th2));
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: e */
    public void mo22908e(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        mo22907e(str, str2 + "\n" + C6355x.m23023e(th2));
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22912w(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        mo22911w(str, str2 + "\n" + C6355x.m23023e(th2));
    }

    @Override // com.chaoxing.android.log.InterfaceC6347p
    /* renamed from: w */
    public void mo22913w(@NonNull String str, @Nullable Throwable th2) {
        mo22912w(str, "", th2);
    }
}
