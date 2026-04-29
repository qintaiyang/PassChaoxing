package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.bean.OneKeyOptCreateGroupItem;
import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.OneKeyOperationItem;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.loader.DataParser;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import p1063wv.C41243d;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ONEKEYOPERATION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23140h extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85362k = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.h$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ OneKeyOperationItem f85363a;

        public a(final OneKeyOperationItem val$item) {
            this.f85363a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23140h.this.m92699H(this.f85363a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.h$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ OneKeyOperationItem f85365a;

        public b(final OneKeyOperationItem val$item) {
            this.f85365a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23140h.this.m92699H(this.f85365a);
        }
    }

    /* renamed from: H */
    public final void m92699H(OneKeyOperationItem item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("oneKeyOperationItem", item);
        OneKeyOperationActivity.m58954G5(m91910k(), bundle, 0);
    }

    /* renamed from: I */
    public final void m92700I(final OneKeyOperationItem item) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C("是否确认创建群聊?");
        customerDialog.m24869N("确认", new b(item)).m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.show();
    }

    /* renamed from: J */
    public final void m92701J(final OneKeyOperationItem item) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C("是否确认创建小组?");
        customerDialog.m24869N("确认", new a(item)).m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.show();
    }

    public C23140h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 0 && data != null && resultCode == -1 && (extras = data.getExtras()) != null) {
            String string = extras.getString("msg");
            if (!C26117w.m106867s(string)) {
                m91917r("CLIENT_OPEN_ONEKEYOPERATION", "{\"type\":\"groupchat\",\"msg\":" + string + C37850f.f139769d);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        OneKeyOperationItem oneKeyOperationItem;
        if (!C26117w.m106865q(value) && (oneKeyOperationItem = (OneKeyOperationItem) C41243d.m166798a().m107936s(value, DataParser.type(OneKeyOperationItem.class, OneKeyOptCreateGroupItem.class))) != null) {
            m92699H(oneKeyOperationItem);
        }
    }
}
