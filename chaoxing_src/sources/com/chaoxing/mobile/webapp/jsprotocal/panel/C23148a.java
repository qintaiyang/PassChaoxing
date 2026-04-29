package com.chaoxing.mobile.webapp.jsprotocal.panel;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7686c;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.greenrobot.eventbus.EventBus;
import p810od.C38134a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EDITOR_A_PANNEL_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23148a extends AbstractC22898a {
    public C23148a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        EditingItemStatus editingItemStatusCreateFromJsValue;
        C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "value====" + value);
        if (!C26117w.m106865q(value) && (editingItemStatusCreateFromJsValue = EditingItemStatus.createFromJsValue(value)) != null) {
            C7686c.m29146c(this.f84530a).m29153h(editingItemStatusCreateFromJsValue);
            EventBus.getDefault().post(new C38134a(this.f84530a, editingItemStatusCreateFromJsValue));
        }
    }
}
