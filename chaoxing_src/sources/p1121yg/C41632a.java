package p1121yg;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import ie.C33960f;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41632a extends AbstractC40513g {

    /* renamed from: c */
    public static final int f151117c = 1;

    public C41632a(@NonNull Context context) {
        super(context, 1);
    }

    /* renamed from: d */
    public final void m168601d(List<FileRelation> relationList) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        for (FileRelation fileRelation : relationList) {
            if (!C33960f.m137127c(fileRelation.localPath)) {
                String str = fileRelation.localPath;
                if (str.startsWith("file://") || str.startsWith(CommonUtility.PREFIX_URI)) {
                    fileRelation.setLocalUri(str);
                } else {
                    fileRelation.setLocalUri(Uri.fromFile(new File(str)).toString());
                }
                arrayList.add(fileRelation);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C17333e.m67158m(m164904b()).m67160h(arrayList);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        try {
            List<FileRelation> listM67161i = C17333e.m67158m(m164904b()).m67161i();
            if (listM67161i != null && !listM67161i.isEmpty()) {
                m168601d(listM67161i);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        helper.m164909f(m164904b(), 1);
    }
}
