package ir;

import android.app.Activity;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ir.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC34952a {

    /* renamed from: e */
    public static final int f132283e = 1;

    /* renamed from: f */
    public static final int f132284f = 2;

    /* renamed from: g */
    public static final int f132285g = 6;

    /* renamed from: h */
    public static b f132286h = new a();

    /* renamed from: a */
    public Activity f132287a;

    /* renamed from: b */
    public View f132288b;

    /* renamed from: c */
    public int f132289c;

    /* renamed from: d */
    public b f132290d = f132286h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ir.a$b */
    public interface b {
        /* renamed from: a */
        void mo138825a(boolean visible);
    }

    /* renamed from: b */
    public abstract void mo138819b();

    /* renamed from: c */
    public abstract boolean mo138820c();

    /* renamed from: e */
    public abstract void mo138822e();

    /* renamed from: f */
    public abstract void mo138823f();

    /* renamed from: a */
    public static AbstractC34952a m138818a(Activity activity, View anchorView, int flags) {
        return new C34954c(activity, anchorView, flags);
    }

    /* renamed from: d */
    public void m138821d(b listener) {
        if (listener == null) {
            listener = f132286h;
        }
        this.f132290d = listener;
    }

    public AbstractC34952a(Activity activity, View anchorView, int flags) {
        this.f132287a = activity;
        this.f132288b = anchorView;
        this.f132289c = flags;
    }

    /* renamed from: g */
    public void m138824g() {
        if (mo138820c()) {
            mo138819b();
        } else {
            mo138823f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ir.a$a */
    public class a implements b {
        @Override // ir.AbstractC34952a.b
        /* renamed from: a */
        public void mo138825a(boolean visible) {
        }
    }
}
