package com.umeng.message.proguard;

import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.k9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31152k9 extends AbstractC31101g2 {
    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final C31119h9 mo126730a() throws C31237s6 {
        C31119h9 c31119h9Mo126732a = AbstractC31104g5.m126733a(this.f119915b).mo126732a(this.f119914a);
        if (c31119h9Mo126732a == null) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("type:", this.f119915b, " request ad failed."));
            throw new C31237s6("request ad failed.");
        }
        if (c31119h9Mo126732a.f119947d == 0) {
            return c31119h9Mo126732a;
        }
        throw new C31237s6(c31119h9Mo126732a.f119946c);
    }

    public C31152k9(C31093f5 c31093f5) {
        super(c31093f5);
    }

    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final AbstractC31096f8 mo126729a(C31119h9 c31119h9) throws C31237s6 {
        Bitmap bitmapM126798a;
        if (c31119h9.f119944a != this.f119915b) {
            return null;
        }
        boolean z11 = this.f119914a.f119900c;
        Application applicationM126817a = AbstractC31236s5.m126817a();
        int iOptInt = c31119h9.f119945b.optInt("style", -1);
        int iM126749a = AbstractC31121i0.m126749a(iOptInt);
        if (iM126749a == 0) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("type:" + EnumC31232s1.f120226a + " style:" + iOptInt));
            return null;
        }
        if (iM126749a != 2) {
            bitmapM126798a = (iM126749a == 1 || iM126749a == 4) ? AbstractC31216q7.m126798a(applicationM126817a, c31119h9.f119945b.optString("image")) : null;
            if (bitmapM126798a == null) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("material download failed. sid:" + c31119h9.f119945b.optString("sid")));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2001));
                throw new C31237s6("material download failed.");
            }
        } else {
            bitmapM126798a = null;
        }
        if (iM126749a != 1 && (TextUtils.isEmpty(c31119h9.f119945b.optString("title")) || TextUtils.isEmpty(c31119h9.f119945b.optString("content")))) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("banner title or content not match."));
            return null;
        }
        return new C31151k8(this, c31119h9, z11, bitmapM126798a, Math.max(c31119h9.f119945b.optLong(IjkMediaPlayer.OnNativeInvokeListener.ARG_FD), 3000L), null);
    }
}
