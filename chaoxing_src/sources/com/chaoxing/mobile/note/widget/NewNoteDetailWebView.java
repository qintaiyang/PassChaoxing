package com.chaoxing.mobile.note.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.p215ui.C8019u1;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.p238ui.C18529k0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewNoteDetailWebView extends WebView implements C8019u1.q0 {

    /* renamed from: a */
    public float f68495a;

    /* renamed from: b */
    public float f68496b;

    /* renamed from: c */
    public C18529k0 f68497c;

    /* renamed from: d */
    public int f68498d;

    /* renamed from: e */
    public InterfaceC18792b f68499e;

    /* renamed from: f */
    public ActionMode f68500f;

    /* renamed from: g */
    public boolean f68501g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteDetailWebView$a */
    public class MenuItemOnMenuItemClickListenerC18791a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC18791a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) {
            NBSActionInstrumentation.onMenuItemClickEnter(item);
            C6518a.m23605j(NewNoteDetailWebView.this.getContext(), C8207R.string.copy_success_tip).m23623s();
            NBSActionInstrumentation.onMenuItemClickExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteDetailWebView$b */
    public interface InterfaceC18792b {
        /* renamed from: E0 */
        void mo71746E0();

        /* renamed from: M0 */
        boolean mo71758M0();

        /* renamed from: P3 */
        boolean mo71762P3();

        /* renamed from: W0 */
        boolean mo71774W0();

        /* renamed from: b2 */
        void mo71781b2(String type);

        /* renamed from: k1 */
        void mo71798k1();
    }

    public NewNoteDetailWebView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View originalView, ActionMode.Callback callback) {
        return super.startActionModeForChild(originalView, callback);
    }

    public NewNoteDetailWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68495a = 0.0f;
        this.f68496b = 0.0f;
        this.f68500f = null;
        this.f68501g = false;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m74216a(NewNoteDetailWebView newNoteDetailWebView, ActionMode actionMode, MenuItem menuItem) {
        newNoteDetailWebView.f68499e.mo71781b2("");
        actionMode.finish();
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m74217b(NewNoteDetailWebView newNoteDetailWebView, ActionMode actionMode, MenuItem menuItem) {
        newNoteDetailWebView.f68499e.mo71746E0();
        actionMode.finish();
        return true;
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m74218c(NewNoteDetailWebView newNoteDetailWebView, ActionMode actionMode, MenuItem menuItem) {
        newNoteDetailWebView.f68499e.mo71798k1();
        actionMode.finish();
        return true;
    }

    /* renamed from: d */
    public final void m74219d(final ActionMode actionMode) {
        if (actionMode == null || actionMode.getMenu() == null) {
            return;
        }
        m74222g(actionMode);
        Menu menu = actionMode.getMenu();
        InterfaceC18792b interfaceC18792b = this.f68499e;
        if (interfaceC18792b != null) {
            if (interfaceC18792b.mo71762P3()) {
                menu.add(getContext().getString(C8207R.string.tab_Comments)).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.chaoxing.mobile.note.widget.m
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return NewNoteDetailWebView.m74216a(this.f69576a, actionMode, menuItem);
                    }
                });
            }
            if (this.f68499e.mo71758M0()) {
                menu.add(getContext().getString(C8207R.string.add_daiban)).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.chaoxing.mobile.note.widget.n
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return NewNoteDetailWebView.m74217b(this.f69585a, actionMode, menuItem);
                    }
                });
            }
            if (this.f68499e.mo71774W0()) {
                menu.add(getContext().getString(C8207R.string.topic_Report)).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.chaoxing.mobile.note.widget.o
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return NewNoteDetailWebView.m74218c(this.f69587a, actionMode, menuItem);
                    }
                });
            }
            actionMode.invalidate();
        }
    }

    /* renamed from: f */
    public boolean m74221f() {
        C18529k0 c18529k0 = this.f68497c;
        if (c18529k0 != null) {
            return c18529k0.m72777i();
        }
        return false;
    }

    public float getDistance_X() {
        return this.f68496b;
    }

    public float getDistance_Y() {
        return this.f68495a;
    }

    /* renamed from: h */
    public boolean m74223h() {
        return this.f68501g;
    }

    /* renamed from: i */
    public void m74224i() {
        if (this.f68500f == null || !m74221f()) {
            return;
        }
        m74220e(this.f68500f);
        m74222g(this.f68500f);
    }

    public void setDragTouchHelper(C18529k0 dragTouchHelper) {
        this.f68497c = dragTouchHelper;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.C8019u1.q0
    public void setHorizontalScrollState(int scrollState) {
        this.f68498d = scrollState;
        if (scrollState > 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public void setOnOperationCallback(InterfaceC18792b onOperationCallback) {
        this.f68499e = onOperationCallback;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View originalView, ActionMode.Callback callback, int type) {
        return super.startActionModeForChild(originalView, callback, type);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        C6335d.m22919d().mo22909i("NoteDetailWebView", "---destroy--");
        super.destroy();
        this.f68501g = true;
    }

    /* renamed from: e */
    public final void m74220e(ActionMode actionMode) {
        try {
            C6335d.m22919d().mo22909i("NoteDetailWebView", "compatMIUI...");
            Menu menu = actionMode.getMenu();
            for (int i11 = 0; i11 < menu.size(); i11++) {
                MenuItem item = menu.getItem(i11);
                if (item != null && item.getTitle() != null && item.getTitle().toString().equals(getContext().getString(R.string.copy))) {
                    item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC18791a());
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m74222g(ActionMode actionMode) {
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
            this.f68495a = event.getY();
            this.f68496b = event.getX();
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (event.getAction() == 2) {
            int i11 = this.f68498d;
            if (i11 > 0) {
                if (i11 != 2 && Math.abs(event.getX() - this.f68496b) * 1.5d <= Math.abs(event.getY() - this.f68495a) && Math.abs(event.getY() - this.f68495a) >= C6514d.m23592a(getContext(), 5.0f)) {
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
            this.f68498d = 0;
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int type) {
        ActionMode actionModeStartActionMode = super.startActionMode(callback, type);
        this.f68500f = actionModeStartActionMode;
        if (actionModeStartActionMode != null && actionModeStartActionMode.getMenu() != null) {
            m74219d(this.f68500f);
            m74220e(this.f68500f);
        }
        C18529k0 c18529k0 = this.f68497c;
        if (c18529k0 != null) {
            c18529k0.mo72776a();
        }
        return this.f68500f;
    }
}
