package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.chaoxing.mobile.notify.p239ui.C19622l;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class KeyboardView extends GridView {

    /* renamed from: a */
    public C19622l f72125a;

    /* renamed from: b */
    public InterfaceC19665b f72126b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.KeyboardView$a */
    public class C19664a implements AdapterView.OnItemClickListener {
        public C19664a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String string = parent.getItemAtPosition(position).toString();
            if ("".equals(string)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if ("del".equals(string)) {
                if (KeyboardView.this.f72126b != null) {
                    KeyboardView.this.f72126b.mo37164a();
                }
            } else if (KeyboardView.this.f72126b != null) {
                KeyboardView.this.f72126b.mo37165b(string);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.KeyboardView$b */
    public interface InterfaceC19665b {
        /* renamed from: a */
        void mo37164a();

        /* renamed from: b */
        void mo37165b(String inputWord);
    }

    public KeyboardView(Context context) {
        super(context);
    }

    public KeyboardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77511b();
    }

    /* renamed from: b */
    public final void m77511b() {
        C19622l c19622l = new C19622l();
        this.f72125a = c19622l;
        setAdapter((ListAdapter) c19622l);
        setOnItemClickListener(new C19664a());
    }

    public void setOnInputChanged(InterfaceC19665b onInputChanged) {
        this.f72126b = onInputChanged;
    }
}
