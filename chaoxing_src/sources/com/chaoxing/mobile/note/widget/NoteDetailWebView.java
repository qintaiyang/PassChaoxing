package com.chaoxing.mobile.note.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.p238ui.C18548p;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailWebView extends WebView implements C7988k0.w {

    /* renamed from: a */
    public float f68775a;

    /* renamed from: b */
    public float f68776b;

    /* renamed from: c */
    public C18548p f68777c;

    /* renamed from: d */
    public int f68778d;

    /* renamed from: e */
    public InterfaceC18856b f68779e;

    /* renamed from: f */
    public ActionMode f68780f;

    /* renamed from: g */
    public boolean f68781g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailWebView$a */
    public class MenuItemOnMenuItemClickListenerC18855a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC18855a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) {
            NBSActionInstrumentation.onMenuItemClickEnter(item);
            C6518a.m23605j(NoteDetailWebView.this.getContext(), C8207R.string.copy_success_tip).m23623s();
            NBSActionInstrumentation.onMenuItemClickExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailWebView$b */
    public interface InterfaceC18856b {
        /* renamed from: E0 */
        void mo59833E0();

        /* renamed from: M0 */
        boolean mo59851M0();

        /* renamed from: W0 */
        boolean mo59873W0();

        /* renamed from: k1 */
        void mo59892k1();
    }

    public NoteDetailWebView(Context context) {
        this(context, null);
    }

    public NoteDetailWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68775a = 0.0f;
        this.f68776b = 0.0f;
        this.f68780f = null;
        this.f68781g = false;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m74384a(NoteDetailWebView noteDetailWebView, ActionMode actionMode, MenuItem menuItem) {
        noteDetailWebView.f68779e.mo59892k1();
        actionMode.finish();
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m74385b(NoteDetailWebView noteDetailWebView, ActionMode actionMode, MenuItem menuItem) {
        noteDetailWebView.f68779e.mo59833E0();
        actionMode.finish();
        return true;
    }

    /* renamed from: c */
    public final void m74386c(final ActionMode actionMode) {
        if (actionMode == null || actionMode.getMenu() == null) {
            return;
        }
        Menu menu = actionMode.getMenu();
        m74389f(actionMode);
        InterfaceC18856b interfaceC18856b = this.f68779e;
        if (interfaceC18856b != null) {
            if (interfaceC18856b.mo59851M0()) {
                menu.add(C8207R.string.add_daiban).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.chaoxing.mobile.note.widget.c0
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return NoteDetailWebView.m74385b(this.f69436a, actionMode, menuItem);
                    }
                });
            }
            if (this.f68779e.mo59873W0()) {
                menu.add(getContext().getString(C8207R.string.topic_Report)).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.chaoxing.mobile.note.widget.d0
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return NoteDetailWebView.m74384a(this.f69439a, actionMode, menuItem);
                    }
                });
            }
            actionMode.invalidate();
        }
    }

    /* renamed from: e */
    public boolean m74388e() {
        C18548p c18548p = this.f68777c;
        if (c18548p != null) {
            return c18548p.m72819i();
        }
        return false;
    }

    /* renamed from: g */
    public boolean m74390g() {
        return this.f68781g;
    }

    public float getDistance_X() {
        return this.f68776b;
    }

    public float getDistance_Y() {
        return this.f68775a;
    }

    /* renamed from: h */
    public void m74391h() {
        if (this.f68780f == null || !m74388e()) {
            return;
        }
        m74387d(this.f68780f);
        m74389f(this.f68780f);
    }

    public void setDragTouchHelper(C18548p dragTouchHelper) {
        this.f68777c = dragTouchHelper;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.C7988k0.w
    public void setHorizontalScrollState(int scrollState) {
        this.f68778d = scrollState;
        if (scrollState > 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public void setOnOperationCallback(InterfaceC18856b onOperationCallback) {
        this.f68779e = onOperationCallback;
    }

    /* renamed from: d */
    public final void m74387d(ActionMode actionMode) {
        try {
            C6335d.m22919d().mo22909i("NoteDetailWebView", "compatMIUI...");
            Menu menu = actionMode.getMenu();
            for (int i11 = 0; i11 < menu.size(); i11++) {
                MenuItem item = menu.getItem(i11);
                if (item != null && item.getTitle() != null && item.getTitle().toString().equals(getContext().getString(R.string.copy))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC18855a());
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        C6335d.m22919d().mo22909i("NoteDetailWebView", "---destroy--");
        super.destroy();
        this.f68781g = true;
    }

    /* renamed from: f */
    public void m74389f(ActionMode actionMode) {
        int groupId;
        try {
            C6335d.m22919d().mo22909i("NoteDetailWebView", "compatMIUI...");
            Menu menu = actionMode.getMenu();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 < menu.size()) {
                    MenuItem item = menu.getItem(i12);
                    if (item != null && item.getTitle() != null && item.getTitle().toString().equals(getContext().getString(R.string.copy))) {
                        groupId = item.getGroupId();
                        break;
                    }
                    i12++;
                } else {
                    groupId = -1;
                    break;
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
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 0) {
            this.f68775a = event.getY();
            this.f68776b = event.getX();
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (event.getAction() == 2) {
            int i11 = this.f68778d;
            if (i11 > 0) {
                if (i11 != 2 && Math.abs(event.getX() - this.f68776b) * 1.5d <= Math.abs(event.getY() - this.f68775a) && Math.abs(event.getY() - this.f68775a) >= C6514d.m23592a(getContext(), 5.0f)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    super.onTouchEvent(event);
                    return true;
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (event.getAction() == 1 || event.getAction() == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f68778d = 0;
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int type) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ActionMode actionModeStartActionMode = super.startActionMode(callback, type);
        this.f68780f = actionModeStartActionMode;
        if (actionModeStartActionMode != null && actionModeStartActionMode.getMenu() != null) {
            m74386c(this.f68780f);
            m74387d(this.f68780f);
        }
        C18548p c18548p = this.f68777c;
        if (c18548p != null) {
            c18548p.mo72776a();
        }
        return this.f68780f;
    }
}
