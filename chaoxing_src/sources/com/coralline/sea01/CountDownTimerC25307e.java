package com.coralline.sea01;

import android.app.AlertDialog;
import android.os.CountDownTimer;
import android.widget.TextView;
import com.bangcle.everisk.core.ActivityC5393c;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CountDownTimerC25307e extends CountDownTimer {

    /* renamed from: a */
    public int f96344a;

    /* renamed from: b */
    public final /* synthetic */ ActivityC5393c f96345b;

    @Override // android.os.CountDownTimer
    public void onTick(long j11) {
        int iCeil = (int) Math.ceil(j11 / 1000.0d);
        if (iCeil != this.f96344a) {
            this.f96344a = iCeil;
            TextView textView = this.f96345b.f15535k;
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "将在 %d 秒后自动退出", Integer.valueOf(iCeil)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC25307e(ActivityC5393c activityC5393c, long j11, long j12) {
        super(j11, j12);
        this.f96345b = activityC5393c;
        this.f96344a = -1;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ActivityC5393c activityC5393c = this.f96345b;
        if (activityC5393c.f15533i) {
            return;
        }
        TextView textView = activityC5393c.f15535k;
        if (textView != null) {
            textView.setText("正在退出...");
        }
        AlertDialog alertDialog = this.f96345b.f15525a;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f96345b.f15525a.dismiss();
        }
        ActivityC5393c activityC5393c2 = this.f96345b;
        activityC5393c2.m17188a(activityC5393c2.getApplicationContext());
    }
}
