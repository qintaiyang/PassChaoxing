package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2703a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: cn.bingoogolapple.swipebacklayout.a$a */
    public static class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ EditText val$editText;

        public a(EditText editText, Context context) {
            this.val$editText = editText;
            this.val$context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$editText.requestFocus();
            EditText editText = this.val$editText;
            editText.setSelection(editText.getText().toString().length());
            ((InputMethodManager) this.val$context.getSystemService("input_method")).showSoftInput(this.val$editText, 2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m2297a(Context context, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("content", str));
    }

    /* renamed from: d */
    public static void m2300d(boolean z9, View view, MotionEvent motionEvent, Object obj) {
        if (z9 && motionEvent.getAction() == 0 && view != null && (view instanceof EditText) && obj != null) {
            int[] iArr = {0, 0};
            view.getLocationInWindow(iArr);
            int i9 = iArr[0];
            int i10 = iArr[1];
            int height = view.getHeight() + i10;
            int width = view.getWidth() + i9;
            if (motionEvent.getX() <= i9 || motionEvent.getX() >= width || motionEvent.getY() <= i10 || motionEvent.getY() >= height) {
                if (obj instanceof Dialog) {
                    m2299c((Dialog) obj);
                } else if (obj instanceof Activity) {
                    m2298b((Activity) obj);
                }
            }
        }
    }

    /* renamed from: e */
    public static void m2301e(Context context, EditText editText) {
        new Handler().postDelayed(new a(editText, context), 300L);
    }

    /* renamed from: f */
    public static void m2302f(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    /* renamed from: b */
    public static void m2298b(Activity activity) {
        View viewPeekDecorView = activity.getWindow().peekDecorView();
        if (viewPeekDecorView != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
        }
    }

    /* renamed from: c */
    public static void m2299c(Dialog dialog) {
        View viewPeekDecorView = dialog.getWindow().peekDecorView();
        if (viewPeekDecorView != null) {
            ((InputMethodManager) dialog.getContext().getSystemService("input_method")).hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
        }
    }
}
