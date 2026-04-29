package com.chaoxing.mobile.note.util;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.note.p238ui.CreateNoteCommentDialog;
import com.chaoxing.mobile.notify.InterfaceC19063c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.settings.log.LogUploadActivity;
import com.fanzhou.util.C26119y;
import java.lang.reflect.InvocationTargetException;
import p678j9.C35095f;
import p678j9.C35109t;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18585c {

    /* renamed from: d */
    public static final String f67376d = "CommentAppHelper";

    /* renamed from: e */
    public static final String f67377e = "note_comment_time";

    /* renamed from: f */
    public static final int f67378f = 10;

    /* renamed from: g */
    public static final long f67379g = -1627869184;

    /* renamed from: a */
    public CreateNoteCommentDialog f67380a;

    /* renamed from: b */
    public Activity f67381b;

    /* renamed from: c */
    public int f67382c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.c$a */
    public class a implements CreateNoteCommentDialog.InterfaceC17552a {

        /* renamed from: a */
        public final /* synthetic */ String f67383a;

        public a(final String val$type) {
            this.f67383a = val$type;
        }

        @Override // com.chaoxing.mobile.note.p238ui.CreateNoteCommentDialog.InterfaceC17552a
        /* renamed from: a */
        public void mo68500a() {
            C18585c.this.m73058g();
        }

        @Override // com.chaoxing.mobile.note.p238ui.CreateNoteCommentDialog.InterfaceC17552a
        /* renamed from: b */
        public void mo68501b() {
            C18585c.this.m73057f(this.f67383a);
            C18585c.this.m73056e();
        }

        @Override // com.chaoxing.mobile.note.p238ui.CreateNoteCommentDialog.InterfaceC17552a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.c$b */
    public class b implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ long f67385a;

        public b(final long val$currentTime) {
            this.f67385a = val$currentTime;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (C26119y.m106919e0(C18585c.this.f67381b)) {
                return;
            }
            C22775j0.m91370i(C18585c.this.f67381b, "note_comment_time_" + AccountManager.m97946E().m97969F().getPuid(), Long.valueOf(this.f67385a));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m73052a(C35109t c35109t) {
        try {
            if (c35109t.isSuccessful()) {
                C6335d.m22919d().m23008u().mo22909i(f67376d, "insertUserAppraise isSuccessful");
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(f67376d, " insertUserAppraise " + c35109t);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f67376d, " insertUserAppraise e ", e11);
        }
    }

    /* renamed from: e */
    public void m73056e() {
        if (C26119y.m106919e0(this.f67381b)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=com.chaoxing.mobile"));
            this.f67381b.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(this.f67381b, "您手机还没安装任何应用市场").m23623s();
        }
    }

    /* renamed from: f */
    public final void m73057f(String type) {
        if (this.f67382c == 10) {
            ((InterfaceC19063c) C35095f.m139223e("https://appswh.chaoxing.com/").m140462o(InterfaceC19063c.class)).m74960e(AccountManager.m97946E().m97969F().getPuid(), type).observeForever(new Observer() { // from class: com.chaoxing.mobile.note.util.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C18585c.m73052a((C35109t) obj);
                }
            });
        }
    }

    /* renamed from: g */
    public final void m73058g() {
        if (C26119y.m106919e0(this.f67381b)) {
            return;
        }
        this.f67381b.startActivity(new Intent(this.f67381b, (Class<?>) LogUploadActivity.class));
    }

    /* renamed from: h */
    public void m73059h() {
        if (C26119y.m106919e0(this.f67381b) || C39327a.f143038p || this.f67382c != 1) {
            return;
        }
        CreateNoteCommentDialog createNoteCommentDialog = this.f67380a;
        if (createNoteCommentDialog == null || !createNoteCommentDialog.isShowing()) {
            String str = "note_comment_time_" + AccountManager.m97946E().m97969F().getPuid();
            long jM91365d = C22775j0.m91363b(this.f67381b, str) ? C22775j0.m91365d(this.f67381b, str, 0L) : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jM91365d >= f67379g) {
                m73060i(jCurrentTimeMillis);
            }
        }
    }

    /* renamed from: i */
    public void m73060i(long currentTime) {
        m73061j(currentTime, "");
    }

    /* renamed from: j */
    public void m73061j(long currentTime, String type) {
        CreateNoteCommentDialog createNoteCommentDialog = this.f67380a;
        if (createNoteCommentDialog == null || !createNoteCommentDialog.isShowing()) {
            CreateNoteCommentDialog createNoteCommentDialog2 = new CreateNoteCommentDialog(this.f67381b);
            this.f67380a = createNoteCommentDialog2;
            createNoteCommentDialog2.m68499c(new a(type));
            this.f67380a.setOnDismissListener(new b(currentTime));
            this.f67380a.show();
        }
    }

    public C18585c(Activity activity, int enterMarkType) {
        this.f67381b = activity;
        this.f67382c = enterMarkType;
    }
}
