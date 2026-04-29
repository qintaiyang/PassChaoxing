package cn.com.chinatelecom.account.sdk.p025b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import cn.com.chinatelecom.account.sdk.p026ui.PrivacyWebviewActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2673a extends ClickableSpan {

    /* renamed from: a */
    private String f2563a;

    /* renamed from: b */
    private String f2564b;

    /* renamed from: c */
    private String f2565c;

    /* renamed from: d */
    private int f2566d;

    /* renamed from: e */
    private Context f2567e;

    /* renamed from: a */
    private void m2497a(String str, String str2) {
        try {
            Intent intent = new Intent(this.f2567e, (Class<?>) PrivacyWebviewActivity.class);
            intent.putExtra("privacyProtocolUrl", str);
            intent.putExtra("privacyProtocolTitle", str2);
            this.f2567e.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int color = this.f2566d;
        if (color != 0) {
            textPaint.setColor(color);
        } else if (!TextUtils.isEmpty(this.f2565c)) {
            color = Color.parseColor(this.f2565c);
            textPaint.setColor(color);
        }
        textPaint.setUnderlineText(false);
    }

    public C2673a(Context context, String str, String str2, int i2, String str3) {
        this.f2567e = context;
        this.f2563a = str;
        this.f2564b = str2;
        this.f2566d = i2;
        this.f2565c = str3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        m2497a(this.f2563a, this.f2564b);
        NBSActionInstrumentation.onClickEventExit();
    }
}
