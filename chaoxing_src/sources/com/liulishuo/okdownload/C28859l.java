package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28859l {

    /* renamed from: a */
    public static final int f108671a = 10;

    /* renamed from: b */
    public static final int f108672b = 307;

    /* renamed from: c */
    public static final int f108673c = 308;

    @NonNull
    /* renamed from: a */
    public static String m115346a(InterfaceC28831a.a aVar, int i11) throws IOException {
        String strMo115099c = aVar.mo115099c("Location");
        if (strMo115099c != null) {
            return strMo115099c;
        }
        throw new ProtocolException("Response code is " + i11 + " but can't find Location field");
    }

    /* renamed from: b */
    public static boolean m115347b(int i11) {
        return i11 == 301 || i11 == 302 || i11 == 303 || i11 == 300 || i11 == 307 || i11 == 308;
    }
}
