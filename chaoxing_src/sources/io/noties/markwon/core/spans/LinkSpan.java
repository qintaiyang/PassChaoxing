package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.InterfaceC34194c;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LinkSpan extends URLSpan {
    private final String link;
    private final InterfaceC34194c resolver;
    private final C41116a theme;

    @NonNull
    public String getLink() {
        return this.link;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        this.theme.m166227g(textPaint);
    }

    public LinkSpan(@NonNull C41116a c41116a, @NonNull String str, @NonNull InterfaceC34194c interfaceC34194c) {
        super(str);
        this.theme = c41116a;
        this.link = str;
        this.resolver = interfaceC34194c;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        this.resolver.mo135040a(view, this.link);
        NBSActionInstrumentation.onClickEventExit();
    }
}
