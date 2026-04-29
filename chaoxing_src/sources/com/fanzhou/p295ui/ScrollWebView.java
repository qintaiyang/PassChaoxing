package com.fanzhou.p295ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.C26086b;
import com.fanzhou.p295ui.webapp.ActionMenu;
import com.fanzhou.refresh.PullToRefreshWebView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p697jw.InterfaceC35225c;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScrollWebView extends NestedScrollWebView {

    /* renamed from: h */
    public InterfaceC26087c f100112h;

    /* renamed from: i */
    public List<ActionMenu> f100113i;

    /* renamed from: j */
    public PullToRefreshWebView.InterfaceC25871d f100114j;

    /* renamed from: k */
    public InterfaceC35225c f100115k;

    /* renamed from: l */
    public boolean f100116l;

    /* renamed from: m */
    public boolean f100117m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.ScrollWebView$a */
    public class C26069a implements C26086b.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.ui.ScrollWebView$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$text;

            public a(final String val$text) {
                this.val$text = val$text;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ScrollWebView.this.f100112h != null) {
                    Context context = ScrollWebView.this.getContext();
                    if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    ScrollWebView.this.f100112h.mo106558a(this.val$text);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C26069a() {
        }

        @Override // com.fanzhou.p295ui.C26086b.a
        /* renamed from: a */
        public void mo106491a(String text) {
            ScrollWebView.this.post(new a(text));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.ScrollWebView$b */
    public class MenuItemOnMenuItemClickListenerC26070b implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ActionMenu f100119a;

        public MenuItemOnMenuItemClickListenerC26070b(final ActionMenu val$actionMenu) {
            this.f100119a = val$actionMenu;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(@NonNull MenuItem item) {
            NBSActionInstrumentation.onMenuItemClickEnter(item);
            ScrollWebView.this.evaluateJavascript("javascript:" + this.f100119a.getOption(), null);
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.ScrollWebView$c */
    public class MenuItemOnMenuItemClickListenerC26071c implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ActionMode f100121a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.ui.ScrollWebView$c$a */
        public class a implements ValueCallback<String> {
            public a() {
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String value) {
                MenuItemOnMenuItemClickListenerC26071c.this.f100121a.finish();
            }
        }

        public MenuItemOnMenuItemClickListenerC26071c(final ActionMode val$finalActionMode) {
            this.f100121a = val$finalActionMode;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) {
            NBSActionInstrumentation.onMenuItemClickEnter(item);
            try {
                ScrollWebView.this.m106490e(new a());
            } catch (Throwable th2) {
                th2.printStackTrace();
                this.f100121a.finish();
            }
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.ScrollWebView$d */
    public class MenuItemOnMenuItemClickListenerC26072d implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ActionMenu f100124a;

        public MenuItemOnMenuItemClickListenerC26072d(final ActionMenu val$actionMenu) {
            this.f100124a = val$actionMenu;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(@NonNull MenuItem item) {
            NBSActionInstrumentation.onMenuItemClickEnter(item);
            ScrollWebView.this.evaluateJavascript("javascript:" + this.f100124a.getOption(), null);
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.ScrollWebView$e */
    public interface InterfaceC26073e {
        /* renamed from: a */
        void m106493a(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent);
    }

    public ScrollWebView(Context context) {
        super(context);
        this.f100113i = new ArrayList();
        this.f100116l = false;
        this.f100117m = false;
        m106488f();
    }

    /* renamed from: d */
    public final void m106489d(Menu menu) {
        int groupId;
        int i11 = 0;
        while (true) {
            try {
                if (i11 >= menu.size()) {
                    groupId = -1;
                    break;
                }
                MenuItem item = menu.getItem(i11);
                if (item != null && item.getTitle() != null && item.getTitle().toString().equals(getContext().getString(R.string.copy))) {
                    groupId = item.getGroupId();
                    break;
                }
                i11++;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (groupId != -1) {
            for (int i12 = 0; i12 < menu.size(); i12++) {
                MenuItem item2 = menu.getItem(i12);
                if (item2 != null && item2.getGroupId() != groupId) {
                    menu.setGroupVisible(item2.getGroupId(), false);
                }
            }
        }
    }

    /* renamed from: f */
    private void m106488f() {
        addJavascriptInterface(new C26086b(getContext(), new C26069a()), "CJSBridge");
    }

    /* renamed from: e */
    public final void m106490e(ValueCallback<String> callback) {
        evaluateJavascript("javascript:(function getSelectedContent(){var text = null;var sel = window.getSelection();if (sel && sel.rangeCount>0){text = sel.getRangeAt(0).toString();}else{text = '';}CJSBridge.extractText(text);})()", callback);
    }

    public List<ActionMenu> getMenuList() {
        return this.f100113i;
    }

    @Override // android.view.View
    public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
        PullToRefreshWebView.InterfaceC25871d interfaceC25871d = this.f100114j;
        if (interfaceC25871d != null) {
            interfaceC25871d.m105687a(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
        }
        if (this.f100115k != null && this.f100117m && getScrollY() > 0) {
            this.f100115k.onScroll(deltaX, deltaY);
        }
        return super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
    }

    public void setExtractTextListener(InterfaceC26087c extractTextListener) {
        this.f100112h = extractTextListener;
    }

    public void setMenuList(List<ActionMenu> menuList) {
        this.f100113i.clear();
        this.f100113i.addAll(menuList);
    }

    public void setOnScrollListener(PullToRefreshWebView.InterfaceC25871d onScrollListener) {
        this.f100114j = onScrollListener;
    }

    public void setOnScrollListener2(InterfaceC35225c onScrollListener2) {
        this.f100115k = onScrollListener2;
    }

    @Override // android.view.View
    public float getScaleY() {
        return super.getScaleY();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int scrollX, int scrollY, boolean clampedX, boolean clampedY) {
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY);
        this.f100116l = clampedX;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // com.fanzhou.p295ui.NestedScrollWebView, android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getPointerCount() == 1) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                        }
                        getParent().getParent().requestDisallowInterceptTouchEvent(false);
                    } else {
                        getParent().getParent().requestDisallowInterceptTouchEvent(true ^ this.f100116l);
                    }
                } else {
                    this.f100117m = false;
                    InterfaceC35225c interfaceC35225c = this.f100115k;
                    if (interfaceC35225c != null) {
                        interfaceC35225c.onScrollCancel();
                    }
                    getParent().getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.f100117m = true;
                this.f100116l = false;
                getParent().getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else {
            getParent().getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int type) {
        if (!AccountManager.m97946E().m98012c0() && C39327a.f143003I) {
            int i11 = 0;
            if (this.f100112h != null) {
                try {
                    ActionMode actionModeStartActionMode = super.startActionMode(callback, type);
                    if (actionModeStartActionMode != null && actionModeStartActionMode.getMenu() != null) {
                        Menu menu = actionModeStartActionMode.getMenu();
                        m106489d(menu);
                        while (i11 < this.f100113i.size()) {
                            ActionMenu actionMenu = this.f100113i.get(i11);
                            menu.add(actionMenu.getMenu()).setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC26070b(actionMenu));
                            i11++;
                        }
                        if (this.f100113i.isEmpty()) {
                            menu.add(C25727R.string.web_view_extract).setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC26071c(actionModeStartActionMode));
                        }
                        actionModeStartActionMode.invalidate();
                    }
                    return actionModeStartActionMode;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return super.startActionMode(callback, type);
                }
            }
            if (!this.f100113i.isEmpty()) {
                try {
                    ActionMode actionModeStartActionMode2 = super.startActionMode(callback, type);
                    if (actionModeStartActionMode2 != null && actionModeStartActionMode2.getMenu() != null) {
                        Menu menu2 = actionModeStartActionMode2.getMenu();
                        m106489d(menu2);
                        while (i11 < this.f100113i.size()) {
                            ActionMenu actionMenu2 = this.f100113i.get(i11);
                            menu2.add(actionMenu2.getMenu()).setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC26072d(actionMenu2));
                            i11++;
                        }
                        actionModeStartActionMode2.invalidate();
                    }
                    return actionModeStartActionMode2;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return super.startActionMode(callback, type);
                }
            }
            return super.startActionMode(callback, type);
        }
        return super.startActionMode(callback, type);
    }

    public ScrollWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100113i = new ArrayList();
        this.f100116l = false;
        this.f100117m = false;
        m106488f();
    }

    public ScrollWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100113i = new ArrayList();
        this.f100116l = false;
        this.f100117m = false;
        m106488f();
    }

    @RequiresApi(api = 21)
    public ScrollWebView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f100113i = new ArrayList();
        this.f100116l = false;
        this.f100117m = false;
        m106488f();
    }

    public ScrollWebView(Context context, AttributeSet attrs, int defStyleAttr, boolean privateBrowsing) {
        super(context, attrs, defStyleAttr, privateBrowsing);
        this.f100113i = new ArrayList();
        this.f100116l = false;
        this.f100117m = false;
        m106488f();
    }
}
