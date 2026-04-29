package com.chaoxing.mobile.webapp.jsprotocal.work;

import android.app.Activity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_WIFIPUNCHCLOCK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.work.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23277f extends AbstractC22898a {

    /* renamed from: k */
    public final Activity f85846k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C20077a2.m79223K(this.f85846k, null);
    }

    public C23277f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85846k = activity;
    }
}
