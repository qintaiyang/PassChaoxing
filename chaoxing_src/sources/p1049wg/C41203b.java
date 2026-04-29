package p1049wg;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.library.app.C8104e;
import java.io.File;
import p878q9.C39258a;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41203b extends AbstractC40513g {

    /* renamed from: c */
    public static final int f149610c = 1;

    public C41203b(@NonNull Context context) {
        super(context, 1);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        try {
            m166581d(new File(C39258a.m159704f(C8104e.m30969l().m30979m()).getDirectory().getParent(), "cx-dev#cxstudy"));
            helper.m164909f(m164904b(), 1);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public final void m166581d(File voiceDir) {
        File[] fileArrListFiles;
        if (voiceDir.exists() && (fileArrListFiles = voiceDir.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().startsWith("audio")) {
                    file.delete();
                } else if (file.isDirectory()) {
                    m166581d(file);
                }
            }
        }
    }
}
