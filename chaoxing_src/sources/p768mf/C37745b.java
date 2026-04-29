package p768mf;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.clouddisk.C10362m;
import java.io.File;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37745b extends AbstractC40513g {

    /* renamed from: c */
    public static final int f139308c = 1;

    public C37745b(@NonNull Context context) {
        super(context, 1);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        try {
            m155277d(C10362m.m39538a(m164904b()).getDirectory());
            helper.m164909f(m164904b(), 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public final void m155277d(File cloudDir) {
        if (!cloudDir.exists()) {
            return;
        }
        cloudDir.listFiles();
    }
}
