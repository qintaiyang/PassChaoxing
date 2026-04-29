package cn.com.chinatelecom.account.sdk.p073b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import cn.com.chinatelecom.account.sdk.p074ui.PrivacyWebviewActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3269a extends ClickableSpan {

    /* renamed from: a */
    private String f4506a;

    /* renamed from: b */
    private String f4507b;

    /* renamed from: c */
    private String f4508c;

    /* renamed from: d */
    private int f4509d;

    /* renamed from: e */
    private Context f4510e;

    /* renamed from: a */
    private void m6093a(String str, String str2) {
        try {
            Intent intent = new Intent(this.f4510e, (Class<?>) PrivacyWebviewActivity.class);
            intent.putExtra("privacyProtocolUrl", str);
            intent.putExtra("privacyProtocolTitle", str2);
            this.f4510e.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int color = this.f4509d;
        if (color != 0) {
            textPaint.setColor(color);
        } else if (!TextUtils.isEmpty(this.f4508c)) {
            color = Color.parseColor(this.f4508c);
            textPaint.setColor(color);
        }
        textPaint.setUnderlineText(false);
    }

    public C3269a(Context context, String str, String str2, int i11, String str3) {
        this.f4510e = context;
        this.f4506a = str;
        this.f4507b = str2;
        this.f4509d = i11;
        this.f4508c = str3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        m6093a(this.f4506a, this.f4507b);
        NBSActionInstrumentation.onClickEventExit();
    }
}
