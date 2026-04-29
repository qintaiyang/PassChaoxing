package com.toofifi.mobile.p456ui.activity;

import android.view.View;
import android.widget.PopupWindow;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.utils.C30686b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC30668v implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ RemoteControlActivity f117285a;

    public ViewOnClickListenerC30668v(RemoteControlActivity remoteControlActivity) {
        this.f117285a = remoteControlActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        String str;
        PopupWindow popupWindow;
        NBSActionInstrumentation.onClickEventEnter(view);
        int i11 = this.f117285a.f117034H;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        str = "custom_btn4";
                    }
                    popupWindow = this.f117285a.f117066e1;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    this.f117285a.m124296K5();
                    NBSActionInstrumentation.onClickEventExit();
                }
                str = "custom_btn3";
            } else {
                str = "custom_btn2";
            }
        } else {
            str = "custom_btn1";
        }
        C30686b.m124459h(str, "");
        popupWindow = this.f117285a.f117066e1;
        if (popupWindow != null) {
        }
        this.f117285a.m124296K5();
        NBSActionInstrumentation.onClickEventExit();
    }
}
