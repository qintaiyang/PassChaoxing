package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29347c {

    /* renamed from: a */
    private AlertDialog f110884a;

    /* renamed from: b */
    private Context f110885b;

    public C29347c(Context context) {
        this.f110885b = context;
    }

    /* renamed from: a */
    public boolean m118129a(Activity activity) {
        AbstractC29353i abstractC29353iM118124a = C29346b.m118124a(activity);
        Intent intentMo118123b = abstractC29353iM118124a.mo118123b();
        if (abstractC29353iM118124a.mo118122a()) {
            return true;
        }
        try {
            m118127a(activity, intentMo118123b);
            return false;
        } catch (Exception unused) {
            this.f110884a = null;
            return false;
        }
    }

    /* renamed from: a */
    private void m118127a(Activity activity, final Intent intent) {
        AlertDialog alertDialog = this.f110884a;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setTitle("Tingyun SDK提示").setMessage("使用点选功能，您需要开启当前应用的悬浮窗权限").setPositiveButton(intent == null ? "自行设置" : "去设置", new DialogInterface.OnClickListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.a.c.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i11) {
                    if (intent != null) {
                        C29347c.this.f110885b.startActivity(intent);
                    }
                    if (C29347c.this.f110884a != null) {
                        C29347c.this.f110884a.dismiss();
                    }
                    C29347c.this.f110884a = null;
                }
            }).setCancelable(false).create();
            this.f110884a = alertDialogCreate;
            alertDialogCreate.show();
        }
    }
}
