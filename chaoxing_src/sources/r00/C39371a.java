package r00;

import java.io.File;
import kotlin.jvm.internal.C35645f0;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C39371a {

    /* renamed from: a */
    public static final C39371a f143113a = new C39371a();

    /* renamed from: a */
    public static final void m160140a(File dir, InterfaceC39210l block) {
        C35645f0.m144276p(dir, "dir");
        C35645f0.m144276p(block, "block");
        if (!dir.isDirectory()) {
            if (((Boolean) block.invoke(Long.valueOf(dir.lastModified()))).booleanValue()) {
                dir.delete();
                return;
            }
            return;
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                C35645f0.m144273m(file);
                m160140a(file, block);
            }
        }
    }
}
