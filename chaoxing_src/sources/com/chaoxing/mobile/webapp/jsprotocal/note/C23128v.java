package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.greenrobot.eventbus.EventBus;
import p810od.C38136c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RICHEIDTOR_EDIT_MENU")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23128v extends AbstractC22898a {
    public C23128v(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        EventBus.getDefault().post(new C38136c(this.f84530a, value));
    }
}
