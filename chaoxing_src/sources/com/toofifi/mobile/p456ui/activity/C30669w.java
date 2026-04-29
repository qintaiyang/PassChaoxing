package com.toofifi.mobile.p456ui.activity;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.bean.AppDataInfo;
import com.toofifi.mobile.utils.C30686b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30669w implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ RemoteControlActivity f117286a;

    public C30669w(RemoteControlActivity remoteControlActivity) {
        this.f117286a = remoteControlActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        TextView textView;
        NBSActionInstrumentation.onItemClickEnter(view, i11);
        AppDataInfo item = this.f117286a.f117047T.getItem(i11);
        int i12 = this.f117286a.f117034H;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 == 4) {
                        C30686b.m124459h("custom_btn4", item.appName + "|" + item.pkgName);
                        this.f117286a.f117033G.setText(item.appName);
                        textView = this.f117286a.f117033G;
                    }
                    this.f117286a.f117066e1.dismiss();
                    NBSActionInstrumentation.onItemClickExit();
                }
                C30686b.m124459h("custom_btn3", item.appName + "|" + item.pkgName);
                this.f117286a.f117032F.setText(item.appName);
                textView = this.f117286a.f117032F;
            } else {
                C30686b.m124459h("custom_btn2", item.appName + "|" + item.pkgName);
                this.f117286a.f117031E.setText(item.appName);
                textView = this.f117286a.f117031E;
            }
        } else {
            C30686b.m124459h("custom_btn1", item.appName + "|" + item.pkgName);
            this.f117286a.f117030D.setText(item.appName);
            textView = this.f117286a.f117030D;
        }
        textView.setTag(item);
        this.f117286a.f117066e1.dismiss();
        NBSActionInstrumentation.onItemClickExit();
    }
}
