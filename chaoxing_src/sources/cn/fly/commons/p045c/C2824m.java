package cn.fly.commons.p045c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2870m;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.C2947c;
import cn.fly.tools.utils.C2963DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2824m extends AbstractC2819h {

    /* renamed from: c */
    protected String f3225c;

    /* renamed from: d */
    private String f3226d;

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C2870m.m3590a("017e)fmfhfn5jhPgeDkflSfnfmPlhg]fkfe"), C2870m.m3590a("033eSfmfhfn0jhHge+kfl<fnfmRlhgCfkfefnggfe6hgkTfkghgegn1h4flfffkJeh")));
        intent.setAction(C2870m.m3590a("040fek_fkfmUgYfn3e!fmfhfn%jh?ge1kflXfnfmNlhg9fkfefnijinikgifjgghnfjgnikilimgggfik"));
        return intent;
    }

    public C2824m(Context context) {
        super(context);
        this.f3225c = C2870m.m3590a("025eNfmfhfnHjhAgeJkfl4fnfm9lhg;fkfefnggij]lhg5gghn");
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3340a(iBinder, C2870m.m3590a("004$ijgmgghn"));
        return bVar;
    }

    /* renamed from: a */
    private final String m3340a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.f3226d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C2963DH.requester(FlySDK.getContext()).getMpfo(this.f3211b, 64).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.c.m.1
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object objPoll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] signatureArrM4609b = !(objPoll instanceof Boolean) ? C2947c.m4609b(objPoll, this.f3211b) : null;
                if (signatureArrM4609b != null && signatureArrM4609b.length > 0) {
                    byte[] byteArray = signatureArrM4609b[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(C2870m.m3590a("004;gnhmhfjh"));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        this.f3226d = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return m3324a(str, iBinder, this.f3225c, 1, this.f3211b, this.f3226d, str);
    }
}
