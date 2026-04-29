package cn.com.chinatelecom.account.sdk.p040b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import cn.com.chinatelecom.account.sdk.p041ui.PrivacyWebviewActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2756a extends ClickableSpan {

    /* renamed from: a */
    private String f2805a;

    /* renamed from: b */
    private String f2806b;

    /* renamed from: c */
    private String f2807c;

    /* renamed from: d */
    private int f2808d;

    /* renamed from: e */
    private Context f2809e;

    /* renamed from: a */
    private void m2802a(String str, String str2) {
        try {
            Intent intent = new Intent(this.f2809e, (Class<?>) PrivacyWebviewActivity.class);
            intent.putExtra("privacyProtocolUrl", str);
            intent.putExtra("privacyProtocolTitle", str2);
            this.f2809e.startActivity(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int color = this.f2808d;
        if (color != 0) {
            textPaint.setColor(color);
        } else if (!TextUtils.isEmpty(this.f2807c)) {
            color = Color.parseColor(this.f2807c);
            textPaint.setColor(color);
        }
        textPaint.setUnderlineText(false);
    }

    public C2756a(Context context, String str, String str2, int i9, String str3) {
        this.f2809e = context;
        this.f2805a = str;
        this.f2806b = str2;
        this.f2808d = i9;
        this.f2807c = str3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        m2802a(this.f2805a, this.f2806b);
        NBSActionInstrumentation.onClickEventExit();
    }
}
