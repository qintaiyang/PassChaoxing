package com.meizu.p353l;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p337d.C28907c;
import com.meizu.p342f0.C28928b;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p355m.C28973b;
import com.meizu.p355m.C28978g;
import com.meizu.p364q0.C29009a;
import com.meizu.p364q0.C29012d;
import com.meizu.p365r.C29015c;
import com.meizu.p373z.InterfaceC29057c;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28968a extends AbstractC28947a<C28978g> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 65536;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115781d(C28978g c28978g) {
        C29012d.m116169g(m115777c(), m115777c().getPackageName(), c28978g.m115991a().m115933b().m115979a(), c28978g.m115991a().m115933b().m115986d(), c28978g.m115991a().m115933b().m115984c(), c28978g.m115991a().m115933b().m115988e());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo115750b(Intent intent) {
        int iM115923a;
        DebugLogger.m115485i("AbstractMessageHandler", "start LogUploadMessageHandler match");
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        if (!TextUtils.isEmpty(stringExtra)) {
            C28973b c28973bM115929a = C28973b.m115929a(stringExtra);
            iM115923a = c28973bM115929a.m115930a() != null ? c28973bM115929a.m115930a().m115923a() : 0;
        }
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "2".equals(String.valueOf(iM115923a));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C28978g mo115786f(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        String stringExtra2 = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
        return new C28978g(intent.getStringExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE), stringExtra, intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), stringExtra2);
    }

    public C28968a(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(C28978g c28978g, InterfaceC29057c interfaceC29057c) {
        File file;
        String str;
        DebugLogger.flush();
        String strM115986d = c28978g.m115991a().m115933b().m115986d();
        String strM115979a = c28978g.m115991a().m115933b().m115979a();
        String strM115554b = C28907c.m115554b(m115777c());
        String documentsPath = MzSystemUtils.getDocumentsPath(m115777c());
        String str2 = documentsPath + "/pushSdktmp/" + strM115986d + "_" + strM115979a + ".zip";
        String str3 = null;
        try {
            new C28969b(str2).m115888a(documentsPath, c28978g.m115992b());
            file = new File(str2);
        } catch (Exception e11) {
            String message = e11.getMessage();
            DebugLogger.m115483e("AbstractMessageHandler", "zip error message " + message);
            file = null;
            str3 = message;
        }
        if (file != null && file.length() / 1024 > c28978g.m115993c()) {
            str3 = "the upload file exceeds the max size";
        } else if (c28978g.m115994d() && !C29009a.m116106b(m115777c())) {
            str3 = "current network not allowed upload log file";
        }
        C29015c<String> c29015cM115644a = C28928b.m115643a(m115777c()).m115644a(c28978g.m115991a().m115933b().m115986d(), strM115979a, strM115554b, str3, file);
        if (c29015cM115644a == null || !c29015cM115644a.m116264c()) {
            if (c29015cM115644a != null) {
                str = "upload error code " + c29015cM115644a.m116261a() + c29015cM115644a.m116263b();
            } else {
                str = "upload error";
            }
            DebugLogger.m115485i("AbstractMessageHandler", str);
            return;
        }
        if (file != null) {
            file.delete();
        }
        DebugLogger.m115483e("AbstractMessageHandler", "upload success " + c29015cM115644a.m116263b());
    }
}
