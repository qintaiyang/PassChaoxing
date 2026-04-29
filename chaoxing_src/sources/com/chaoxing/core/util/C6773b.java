package com.chaoxing.core.util;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C6773b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.b$b */
    public class b implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        public final /* synthetic */ e f20993a;

        public b(final e val$listener) {
            this.f20993a = val$listener;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dlg) {
            this.f20993a.m24671a(dlg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.b$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ e f20994a;

        public c(final e val$listener) {
            this.f20994a = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            this.f20994a.m24671a(dlg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.b$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ e f20995a;

        public d(final e val$listener) {
            this.f20995a = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            this.f20995a.m24672b(dlg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.b$e */
    public static abstract class e {
        /* renamed from: b */
        public abstract void m24672b(DialogInterface dlg);

        /* renamed from: a */
        public void m24671a(DialogInterface dlg) {
            if (dlg != null) {
                dlg.cancel();
            }
        }
    }

    /* renamed from: b */
    public static void m24663b(Context context, CharSequence msg) {
        m24664c(context, null, msg);
    }

    /* renamed from: e */
    public static void m24666e(Context context, CharSequence msg, e listener) {
        m24667f(context, null, msg, listener);
    }

    /* renamed from: h */
    public static AlertDialog.Builder m24669h(Context context, AlertDialog.Builder builder) {
        builder.setCancelable(false).setPositiveButton(R.string.yes, new a());
        return builder;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.b$a */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dlg, int which) {
            dlg.cancel();
        }
    }

    /* renamed from: a */
    public static void m24662a(Context context, int tilteId, int msgId) {
        m24670i(m24669h(context, new AlertDialog.Builder(context)).setTitle(tilteId).setMessage(msgId).create());
    }

    /* renamed from: c */
    public static void m24664c(Context context, CharSequence tilte, CharSequence msg) {
        m24670i(m24669h(context, new AlertDialog.Builder(context)).setTitle(tilte).setMessage(msg).create());
    }

    /* renamed from: d */
    public static void m24665d(Context context, int tilteId, int msgId, e listener) {
        m24670i(m24668g(context, new AlertDialog.Builder(context), listener).setTitle(tilteId).setMessage(msgId).create());
    }

    /* renamed from: f */
    public static void m24667f(Context context, CharSequence tilte, CharSequence msg, e listener) {
        m24670i(m24668g(context, new AlertDialog.Builder(context), listener).setTitle(tilte).setMessage(msg).create());
    }

    /* renamed from: g */
    public static AlertDialog.Builder m24668g(Context context, AlertDialog.Builder builder, final e listener) {
        builder.setPositiveButton(R.string.yes, new d(listener)).setNegativeButton(R.string.cancel, new c(listener)).setOnCancelListener(new b(listener));
        return builder;
    }

    /* renamed from: i */
    public static void m24670i(AlertDialog alertDialog) {
        alertDialog.getWindow().getAttributes().y = -100;
        alertDialog.show();
        C6778g.m24682d().m24683a(alertDialog);
    }
}
