package com.chaoxing.mobile.notify.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.AutoCompleteTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.notify.p239ui.ContactsCompletionAdapter;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContactsCompletionInputView extends AutoCompleteTextView implements ContactsCompletionAdapter.InterfaceC19081c {

    /* renamed from: a */
    public Handler f72098a;

    /* renamed from: b */
    public ContactsCompletionAdapter f72099b;

    /* renamed from: c */
    public InterfaceC19662b f72100c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ContactsCompletionInputView$a */
    public class RunnableC19661a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$count;

        public RunnableC19661a(final int val$count) {
            this.val$count = val$count;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ContactsCompletionInputView.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ContactsCompletionInputView.this.f72099b.notifyDataSetChanged();
            if (this.val$count > 0) {
                if (ContactsCompletionInputView.this.f72100c != null) {
                    ContactsCompletionInputView.this.f72100c.mo77498a(true);
                }
                if (!ContactsCompletionInputView.this.isPopupShowing()) {
                    ContactsCompletionInputView.this.showDropDown();
                }
            } else {
                if (ContactsCompletionInputView.this.f72100c != null) {
                    ContactsCompletionInputView.this.f72100c.mo77498a(false);
                }
                if (ContactsCompletionInputView.this.isPopupShowing()) {
                    ContactsCompletionInputView.this.dismissDropDown();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ContactsCompletionInputView$b */
    public interface InterfaceC19662b {
        /* renamed from: a */
        void mo77498a(boolean isShow);
    }

    public ContactsCompletionInputView(Context context) {
        super(context);
        this.f72098a = new Handler();
        m77497d(context);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.ContactsCompletionAdapter.InterfaceC19081c
    /* renamed from: a */
    public void mo75221a(int count) {
        this.f72098a.postDelayed(new RunnableC19661a(count), 50L);
    }

    /* renamed from: d */
    public final void m77497d(Context context) {
        this.f72099b = new ContactsCompletionAdapter((Activity) context);
        setMinWidth((int) C6514d.m23592a(context, 1.0f));
        setTextSize(16.0f);
        setAdapter(this.f72099b);
        setInputType(getInputType() & (-589825));
        setThreshold(1);
        setDropDownVerticalOffset((int) C6514d.m23592a(getContext(), 15.0f));
        setDropDownWidth(C6515e.m23596a((Activity) getContext()).getWidth());
        setMaxLines(1);
        setSingleLine();
        setBackgroundColor(0);
        this.f72099b.m75208H(this);
    }

    public void setOnPopStateChangeListener(InterfaceC19662b onPopStateChangeListener) {
        this.f72100c = onPopStateChangeListener;
    }

    public ContactsCompletionInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72098a = new Handler();
        m77497d(context);
    }
}
