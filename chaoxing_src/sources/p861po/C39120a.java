package p861po;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import bt.InterfaceC3016a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: po.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39120a implements InterfaceC3016a {

    /* renamed from: a */
    public static final int f142249a = -1;

    @Override // bt.InterfaceC3016a
    /* renamed from: f */
    public void mo4591f(Activity activity, JSONObject joContent, int requestCode) {
        if (joContent == null) {
            return;
        }
        Attachment attachment = (Attachment) C41243d.m166798a().m107935r(joContent.toString(), Attachment.class);
        if (attachment.getAttachmentType() == 50) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(50);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            C13449m.m51821K(activity, 1, sourceData, arrayList, requestCode);
            return;
        }
        if (attachment.getAttachmentType() == 18) {
            SourceData sourceData2 = new SourceData();
            sourceData2.setSourceType(18);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(attachment);
            C13449m.m51821K(activity, 1, sourceData2, arrayList2, requestCode);
            return;
        }
        if (attachment.getAttachmentType() == 38) {
            SourceData sourceData3 = new SourceData();
            sourceData3.setSourceType(38);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(attachment);
            C13449m.m51821K(activity, 1, sourceData3, arrayList3, requestCode);
        }
    }

    @Override // bt.InterfaceC3016a
    /* renamed from: c */
    public void mo4588c(Context context, JSONArray jaContent) {
    }

    @Override // bt.InterfaceC3016a
    /* renamed from: e */
    public void mo4590e(Context context, JSONObject joContent) {
    }

    @Override // bt.InterfaceC3016a
    /* renamed from: a */
    public void mo4586a(Fragment fragment, JSONObject joContent, int requestCode) {
    }

    @Override // bt.InterfaceC3016a
    /* renamed from: b */
    public void mo4587b(Fragment fragment, JSONArray jaContent, int requestCode) {
    }

    @Override // bt.InterfaceC3016a
    /* renamed from: d */
    public void mo4589d(Activity activity, JSONArray jaContent, int requestCode) {
    }
}
