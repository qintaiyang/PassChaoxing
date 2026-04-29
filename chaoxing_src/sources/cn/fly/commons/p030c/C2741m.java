package cn.fly.commons.p030c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2787m;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.C2848c;
import cn.fly.tools.utils.DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2741m extends AbstractC2736h {

    /* renamed from: c */
    protected String f2983c;

    /* renamed from: d */
    private String f2984d;

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C2787m.m3318a("017e)fmfhfn5jhPgeDkflSfnfmPlhg]fkfe"), C2787m.m3318a("033eSfmfhfn0jhHge+kfl<fnfmRlhgCfkfefnggfe6hgkTfkghgegn1h4flfffkJeh")));
        intent.setAction(C2787m.m3318a("040fek_fkfmUgYfn3e!fmfhfn%jh?ge1kflXfnfmNlhg9fkfefnijinikgifjgghnfjgnikilimgggfik"));
        return intent;
    }

    public C2741m(Context context) {
        super(context);
        this.f2983c = C2787m.m3318a("025eNfmfhfnHjhAgeJkfl4fnfm9lhg;fkfefnggij]lhg5gghn");
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3061a(iBinder, C2787m.m3318a("004$ijgmgghn"));
        return bVar;
    }

    /* renamed from: a */
    private final String m3061a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.f2984d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                DH.requester(FlySDK.getContext()).getMpfo(this.f2969b, 64).request(new DH.DHResponder() { // from class: cn.fly.commons.c.m.1
                    public void onResponse(DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object objPoll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] signatureArrM4011b = !(objPoll instanceof Boolean) ? C2848c.m4011b(objPoll, this.f2969b) : null;
                if (signatureArrM4011b != null && signatureArrM4011b.length > 0) {
                    byte[] byteArray = signatureArrM4011b[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(C2787m.m3318a("004;gnhmhfjh"));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        this.f2984d = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return m3045a(str, iBinder, this.f2983c, 1, this.f2969b, this.f2984d, str);
    }
}
