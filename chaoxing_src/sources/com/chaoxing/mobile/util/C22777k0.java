package com.chaoxing.mobile.util;

import android.content.Context;
import android.graphics.Color;
import android.widget.Button;
import com.chaoxing.library.widget.ActionView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22777k0 {
    /* renamed from: a */
    public static void m91377a(Context context, Button btnSubmit, int selCount) {
        if (btnSubmit != null) {
            if (selCount == 0) {
                btnSubmit.setTextColor(Color.parseColor("#999999"));
                btnSubmit.setText(context.getString(C25727R.string.comment_done));
                btnSubmit.setClickable(false);
                return;
            }
            btnSubmit.setTextColor(Color.parseColor("#0099ff"));
            btnSubmit.setText(context.getString(C25727R.string.comment_done) + "(" + selCount + ")");
            btnSubmit.setClickable(true);
        }
    }

    /* renamed from: b */
    public static void m91378b(Context context, ActionView btnSubmit, int selCount) {
        if (btnSubmit != null) {
            if (selCount == 0) {
                btnSubmit.setTextColor(Color.parseColor("#999999"));
                btnSubmit.setText(context.getString(C25727R.string.comment_done));
                btnSubmit.setClickable(false);
                return;
            }
            btnSubmit.setTextColor(Color.parseColor("#0099ff"));
            btnSubmit.setText(context.getString(C25727R.string.comment_done) + "(" + selCount + ")");
            btnSubmit.setClickable(true);
        }
    }
}
