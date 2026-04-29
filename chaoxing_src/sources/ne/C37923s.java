package ne;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37923s {

    /* renamed from: a */
    public static final Handler f140003a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public static final List<PlayVoiceAttachment> f140004b = new ArrayList();

    /* renamed from: a */
    public static /* synthetic */ void m156061a(List list, int i11, Activity activity, int i12) {
        try {
            List<PlayVoiceAttachment> list2 = f140004b;
            list2.clear();
            list2.addAll(list);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PlayVoiceAttachment) it.next()).getAttachment());
            }
            Attachment attachment = (Attachment) arrayList.get(i11);
            if (!C37911g.m155910D(activity).m155936w(arrayList)) {
                m156064d(activity, arrayList, i11, i12);
                return;
            }
            if (!C37911g.m155910D(activity).m155933t(attachment)) {
                m156064d(activity, arrayList, i11, i12);
            } else if (C37911g.m155910D(activity).m155932q().m23292J().m23064M()) {
                C37911g.m155910D(activity).m155932q().m23292J().m23066O();
            } else {
                C37911g.m155910D(activity).m155932q().m23292J().m23067P();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static List<PlayVoiceAttachment> m156062b() {
        return f140004b;
    }

    @MainThread
    /* renamed from: c */
    public static void m156063c(final Activity activity, final List<PlayVoiceAttachment> playVoiceAttachmentList, final int playIndex, final int seekTo) {
        f140003a.post(new Runnable() { // from class: ne.r
            @Override // java.lang.Runnable
            public final void run() {
                C37923s.m156061a(playVoiceAttachmentList, playIndex, activity, seekTo);
            }
        });
    }

    /* renamed from: d */
    public static void m156064d(Activity activity, List<Attachment> playlist, int playIndex, int seekTo) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C37911g.m155910D(activity).m155938y(activity, playlist, playIndex, seekTo);
    }
}
