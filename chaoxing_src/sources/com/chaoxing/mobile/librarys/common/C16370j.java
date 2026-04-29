package com.chaoxing.mobile.librarys.common;

import android.app.Dialog;
import android.content.Context;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.C21121d;
import com.chaoxing.mobile.resource.flower.RatioData;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.study.account.model.Account;
import p990uj.InterfaceC40527j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16370j implements InterfaceC40527j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.j$a */
    public class a implements C21120c.c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40527j.b f58472a;

        public a(final InterfaceC40527j.b val$listener) {
            this.f58472a = val$listener;
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: a */
        public void mo53090a(int loadResult) {
            InterfaceC40527j.b bVar = this.f58472a;
            if (bVar != null) {
                bVar.mo99449a(loadResult);
            }
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: b */
        public void mo53091b() {
            InterfaceC40527j.b bVar = this.f58472a;
            if (bVar != null) {
                bVar.mo99450b();
            }
        }
    }

    @Override // p990uj.InterfaceC40527j
    /* renamed from: a */
    public Dialog mo63283a(Context context) {
        UserFlowerDetailDialog userFlowerDetailDialog = new UserFlowerDetailDialog(context);
        userFlowerDetailDialog.setCanceledOnTouchOutside(true);
        return userFlowerDetailDialog;
    }

    @Override // p990uj.InterfaceC40527j
    /* renamed from: d */
    public void mo63286d(Dialog dialog, String title, UserFlowerData userStatisData, Account user, int friendStatus) {
        if (dialog == null || !(dialog instanceof UserFlowerDetailDialog)) {
            return;
        }
        if (user == null) {
            user = new Account();
        }
        UserFlowerDetailDialog userFlowerDetailDialog = (UserFlowerDetailDialog) dialog;
        if (friendStatus == -1) {
            userFlowerDetailDialog.m83372I(title, userStatisData, user);
        } else {
            userFlowerDetailDialog.m83373J(title, userStatisData, user, friendStatus);
        }
        if (!dialog.isShowing()) {
            dialog.show();
        }
        C6778g.m24682d().m24683a(dialog);
    }

    @Override // p990uj.InterfaceC40527j
    /* renamed from: b */
    public void mo63284b(Context mContext, InterfaceC40527j.b listener) {
        C21120c c21120cM83426a = C21120c.m83426a();
        if (!c21120cM83426a.m83427b(mContext)) {
            c21120cM83426a.m83428c(mContext, new a(listener));
        }
    }

    @Override // p990uj.InterfaceC40527j
    /* renamed from: c */
    public void mo63285c() {
        C21121d.m83436d().m83439c();
    }

    @Override // p990uj.InterfaceC40527j
    /* renamed from: e */
    public RatioData[] mo63287e(Context context, UserFlowerData flowerData) {
        return C21121d.m83436d().m83443h(context, flowerData);
    }
}
