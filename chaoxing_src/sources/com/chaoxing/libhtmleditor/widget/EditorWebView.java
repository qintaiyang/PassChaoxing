package com.chaoxing.libhtmleditor.widget;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.WebView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import md.InterfaceC37733c;
import p918rd.C39506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorWebView extends WebView {

    /* renamed from: l */
    public static final int f26298l = 16908322;

    /* renamed from: m */
    public static final int f26299m = 16908337;

    /* renamed from: a */
    public boolean f26300a;

    /* renamed from: b */
    public ActionMode.Callback f26301b;

    /* renamed from: c */
    public ActionMode f26302c;

    /* renamed from: d */
    public boolean f26303d;

    /* renamed from: e */
    public InterfaceC37733c f26304e;

    /* renamed from: f */
    public int f26305f;

    /* renamed from: g */
    public boolean f26306g;

    /* renamed from: h */
    public InputConnection f26307h;

    /* renamed from: i */
    public boolean f26308i;

    /* renamed from: j */
    public InterfaceC8091d f26309j;

    /* renamed from: k */
    public boolean f26310k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.EditorWebView$a */
    public class MenuItemOnMenuItemClickListenerC8088a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC8088a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            EditorWebView.this.f26303d = true;
            if (EditorWebView.this.f26302c != null) {
                EditorWebView.this.f26301b.onActionItemClicked(EditorWebView.this.f26302c, menuItem);
            }
            EditorWebView.this.m30948j();
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.EditorWebView$b */
    public class MenuItemOnMenuItemClickListenerC8089b implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC8089b() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            EditorWebView.this.f26303d = false;
            if (EditorWebView.this.f26302c != null) {
                EditorWebView.this.f26301b.onActionItemClicked(EditorWebView.this.f26302c, menuItem);
            }
            EditorWebView.this.m30948j();
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.EditorWebView$c */
    public class MenuItemOnMenuItemClickListenerC8090c implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC8090c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            C6518a.m23605j(EditorWebView.this.getContext(), C7662R.string.copy_success_tip).m23623s();
            if (EditorWebView.this.f26302c != null) {
                EditorWebView.this.f26301b.onActionItemClicked(EditorWebView.this.f26302c, menuItem);
            }
            EditorWebView.this.m30948j();
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.widget.EditorWebView$d */
    public interface InterfaceC8091d {
        /* renamed from: a */
        void mo30053a();
    }

    public EditorWebView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public final void m30944f(Menu menu, ActionMode actionMode) {
        int groupId;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            try {
                if (i12 >= menu.size()) {
                    groupId = -1;
                    break;
                }
                MenuItem item = menu.getItem(i12);
                if (item != null && item.getTitle() != null && item.getTitle().toString().equals(getContext().getString(R.string.copy))) {
                    groupId = item.getGroupId();
                    break;
                }
                i12++;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (groupId != -1) {
            while (i11 < menu.size()) {
                MenuItem item2 = menu.getItem(i11);
                if (item2 != null && item2.getGroupId() != groupId) {
                    menu.removeItem(item2.getItemId());
                    i11--;
                }
                i11++;
            }
        }
        if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        this.f26301b = callback;
        return m30949k(super.startActionMode(callback));
    }

    public EditorWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26300a = false;
        this.f26303d = false;
        this.f26308i = false;
        this.f26310k = false;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m30939a(EditorWebView editorWebView, ActionMode actionMode, MenuItem menuItem) {
        editorWebView.f26309j.mo30053a();
        actionMode.finish();
        return true;
    }

    /* renamed from: e */
    public final void m30943e(final ActionMode actionMode) {
        if (actionMode == null || actionMode.getMenu() == null) {
            return;
        }
        Menu menu = actionMode.getMenu();
        if (this.f26309j == null || !this.f26308i) {
            return;
        }
        menu.add(C7662R.string.clip_clear_css).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: rd.f
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return EditorWebView.m30939a(this.f143326a, actionMode, menuItem);
            }
        });
        actionMode.invalidate();
    }

    /* renamed from: g */
    public final void m30945g(Menu menu, ActionMode actionMode) {
        if (menu == null) {
            return;
        }
        int i11 = 0;
        while (i11 < menu.size()) {
            try {
                MenuItem item = menu.getItem(i11);
                if (item != null) {
                    String string = item.getTitle().toString();
                    String string2 = getContext().getString(C7662R.string.paste_as_plain_text);
                    String string3 = getContext().getString(C7662R.string.paste);
                    String string4 = getContext().getString(C7662R.string.clip_board);
                    if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string2)) {
                        menu.removeItem(item.getItemId());
                    } else if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string3)) {
                        menu.removeItem(item.getItemId());
                    } else if (!TextUtils.isEmpty(string) && TextUtils.equals(string, string4)) {
                        menu.removeItem(item.getItemId());
                    }
                    i11--;
                }
                i11++;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    public InputConnection getInputConnection() {
        return this.f26307h;
    }

    /* renamed from: h */
    public boolean m30946h() {
        return this.f26310k;
    }

    /* renamed from: i */
    public boolean m30947i() {
        return this.f26303d;
    }

    /* renamed from: j */
    public void m30948j() {
        ActionMode actionMode = this.f26302c;
        if (actionMode != null) {
            actionMode.finish();
            this.f26302c = null;
        }
    }

    /* renamed from: k */
    public ActionMode m30949k(ActionMode actionMode) {
        InterfaceC37733c interfaceC37733c = this.f26304e;
        if (interfaceC37733c != null) {
            interfaceC37733c.mo72776a();
        }
        if (actionMode != null) {
            this.f26302c = actionMode;
            Menu menu = actionMode.getMenu();
            for (int i11 = 0; i11 < menu.size(); i11++) {
                MenuItem item = menu.getItem(i11);
                if (TextUtils.equals(item.getTitle().toString(), getContext().getString(C7662R.string.paste))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC8088a());
                } else if (TextUtils.equals(item.getTitle().toString(), getContext().getString(C7662R.string.paste_as_plain_text))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC8089b());
                } else if (TextUtils.equals(item.getTitle().toString(), getContext().getString(R.string.copy))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC8090c());
                }
            }
        }
        return actionMode;
    }

    /* renamed from: l */
    public void m30950l() {
        InterfaceC37733c interfaceC37733c = this.f26304e;
        if (interfaceC37733c == null || !(interfaceC37733c instanceof C39506e)) {
            return;
        }
        ((C39506e) interfaceC37733c).m160331l();
    }

    public void setCooperateEditor(boolean z11) {
        this.f26308i = z11;
    }

    public void setDragTouchHelperLisenter(InterfaceC37733c interfaceC37733c) {
        this.f26304e = interfaceC37733c;
    }

    public void setOnOperationCallback(InterfaceC8091d interfaceC8091d) {
        this.f26309j = interfaceC8091d;
    }

    public void setProhibitTopicPasting(int i11) {
        this.f26305f = i11;
    }

    public void setUserRole(boolean z11) {
        this.f26306g = z11;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.f26310k = true;
    }

    @Override // android.webkit.WebView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f26307h = inputConnectionOnCreateInputConnection;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC37733c interfaceC37733c;
        if (motionEvent.getAction() == 0 && (interfaceC37733c = this.f26304e) != null) {
            interfaceC37733c.mo72776a();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i11) {
        this.f26301b = callback;
        ActionMode actionModeStartActionMode = super.startActionMode(callback, i11);
        if (actionModeStartActionMode != null && actionModeStartActionMode.getMenu() != null) {
            Menu menu = actionModeStartActionMode.getMenu();
            if (this.f26305f == 1 && this.f26306g) {
                m30945g(menu, actionModeStartActionMode);
            } else {
                m30944f(menu, actionModeStartActionMode);
            }
            m30943e(actionModeStartActionMode);
        }
        return m30949k(actionModeStartActionMode);
    }
}
