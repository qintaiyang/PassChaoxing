package cn.fly.commons.p078c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3386m;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.C3463c;
import cn.fly.tools.utils.C3479DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3340m extends AbstractC3335h {

    /* renamed from: c */
    protected String f4932c;

    /* renamed from: d */
    private String f4933d;

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C3386m.m6881a("017e)fmfhfn5jhPgeDkflSfnfmPlhg]fkfe"), C3386m.m6881a("033eSfmfhfn0jhHge+kfl<fnfmRlhgCfkfefnggfe6hgkTfkghgegn1h4flfffkJeh")));
        intent.setAction(C3386m.m6881a("040fek_fkfmUgYfn3e!fmfhfn%jh?ge1kflXfnfmNlhg9fkfefnijinikgifjgghnfjgnikilimgggfik"));
        return intent;
    }

    public C3340m(Context context) {
        super(context);
        this.f4932c = C3386m.m6881a("025eNfmfhfnHjhAgeJkfl4fnfm9lhg;fkfefnggij]lhg5gghn");
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6631a(iBinder, C3386m.m6881a("004$ijgmgghn"));
        return bVar;
    }

    /* renamed from: a */
    private final String m6631a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.f4933d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C3479DH.requester(FlySDK.getContext()).getMpfo(this.f4918b, 64).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.c.m.1
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object objPoll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] signatureArrM7900b = !(objPoll instanceof Boolean) ? C3463c.m7900b(objPoll, this.f4918b) : null;
                if (signatureArrM7900b != null && signatureArrM7900b.length > 0) {
                    byte[] byteArray = signatureArrM7900b[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(C3386m.m6881a("004;gnhmhfjh"));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b11 : bArrDigest) {
                            sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
                        }
                        this.f4933d = sb2.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return m6615a(str, iBinder, this.f4932c, 1, this.f4918b, this.f4933d, str);
    }
}
