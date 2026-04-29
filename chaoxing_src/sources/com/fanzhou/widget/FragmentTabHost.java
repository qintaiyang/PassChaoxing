package com.fanzhou.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a */
    public final ArrayList<C26129e> f100299a;

    /* renamed from: b */
    public FrameLayout f100300b;

    /* renamed from: c */
    public Context f100301c;

    /* renamed from: d */
    public FragmentManager f100302d;

    /* renamed from: e */
    public int f100303e;

    /* renamed from: f */
    public TabHost.OnTabChangeListener f100304f;

    /* renamed from: g */
    public InterfaceC26126b f100305g;

    /* renamed from: h */
    public C26129e f100306h;

    /* renamed from: i */
    public boolean f100307i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C26124a();
        String curTab;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.widget.FragmentTabHost$SavedState$a */
        public class C26124a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel in2) {
                return new SavedState(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        public SavedState(Parcelable superState) {
            super(superState);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.curTab + C37850f.f139769d;
        }

        private SavedState(Parcel in2) {
            super(in2);
            this.curTab = in2.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            super.writeToParcel(out, flags);
            out.writeString(this.curTab);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.FragmentTabHost$b */
    public interface InterfaceC26126b {
        /* renamed from: a */
        boolean mo66102a(String tabId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.FragmentTabHost$c */
    public interface InterfaceC26127c {
        /* renamed from: L5 */
        void mo36086L5();

        /* renamed from: h8 */
        void mo36123h8();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.FragmentTabHost$d */
    public static class C26128d implements TabHost.TabContentFactory {

        /* renamed from: a */
        public final Context f100308a;

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String tag) {
            View view = new View(this.f100308a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }

        public C26128d(Context context) {
            this.f100308a = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.FragmentTabHost$e */
    public static final class C26129e {

        /* renamed from: a */
        public final String f100309a;

        /* renamed from: b */
        public final Class<?> f100310b;

        /* renamed from: c */
        public final Bundle f100311c;

        /* renamed from: d */
        public Fragment f100312d;

        public C26129e(String _tag, Class<?> _class, Bundle _args) {
            this.f100309a = _tag;
            this.f100310b = _class;
            this.f100311c = _args;
        }
    }

    public FragmentTabHost(Context context) {
        super(context, null);
        this.f100299a = new ArrayList<>();
        m106980h(context, null);
    }

    /* renamed from: c */
    public final FragmentTransaction m106975c(String tabId, FragmentTransaction ft2) {
        C26129e c26129e = null;
        for (int i11 = 0; i11 < this.f100299a.size(); i11++) {
            C26129e c26129e2 = this.f100299a.get(i11);
            if (c26129e2.f100309a.equals(tabId)) {
                c26129e = c26129e2;
            }
        }
        if (c26129e != null && this.f100306h != c26129e) {
            if (ft2 == null) {
                ft2 = this.f100302d.beginTransaction();
            }
            C26129e c26129e3 = this.f100306h;
            if (c26129e3 != null && c26129e3.f100312d != null) {
                if (this.f100306h.f100312d.getView() == null) {
                    ft2.detach(this.f100306h.f100312d);
                } else {
                    ft2.hide(this.f100306h.f100312d);
                    if ((this.f100306h.f100312d instanceof InterfaceC26127c) && !this.f100306h.f100312d.isDetached()) {
                        ((InterfaceC26127c) this.f100306h.f100312d).mo36123h8();
                    }
                }
            }
            if (c26129e.f100312d == null) {
                c26129e.f100312d = Fragment.instantiate(this.f100301c, c26129e.f100310b.getName(), c26129e.f100311c);
                ft2.add(this.f100303e, c26129e.f100312d, c26129e.f100309a);
            } else {
                if (c26129e.f100312d.getView() == null) {
                    ft2.attach(c26129e.f100312d);
                }
                ft2.show(c26129e.f100312d);
                if (c26129e.f100312d instanceof InterfaceC26127c) {
                    InterfaceC26127c interfaceC26127c = (InterfaceC26127c) c26129e.f100312d;
                    if (!c26129e.f100312d.isDetached()) {
                        interfaceC26127c.mo36086L5();
                    }
                }
            }
            this.f100306h = c26129e;
        }
        return ft2;
    }

    /* renamed from: a */
    public void m106973a(TabHost.TabSpec tabSpec, Class<?> clss, Bundle args) {
        tabSpec.setContent(new C26128d(this.f100301c));
        this.f100299a.add(new C26129e(tabSpec.getTag(), clss, args));
        addTab(tabSpec);
    }

    /* renamed from: b */
    public void m106974b() {
        this.f100299a.clear();
    }

    /* renamed from: d */
    public final void m106976d() {
        if (this.f100300b == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f100303e);
            this.f100300b = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.f100303e);
        }
    }

    /* renamed from: f */
    public Fragment m106978f(int select) {
        C26129e c26129e = this.f100299a.get(select);
        Iterator<C26129e> it = this.f100299a.iterator();
        while (it.hasNext()) {
            C26129e next = it.next();
            if (C26117w.m106852d(c26129e.f100309a, next.f100309a)) {
                return next.f100312d;
            }
        }
        return null;
    }

    /* renamed from: g */
    public Fragment m106979g(String tag) {
        Iterator<C26129e> it = this.f100299a.iterator();
        while (it.hasNext()) {
            C26129e next = it.next();
            if (C26117w.m106852d(tag, next.f100309a)) {
                return next.f100312d;
            }
        }
        return null;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.curTab);
    }

    @Override // android.widget.TabHost
    public void setOnTabChangedListener(TabHost.OnTabChangeListener l11) {
        this.f100304f = l11;
    }

    public void setmBeforeTabChangeListener(InterfaceC26126b mBeforeTabChangeListener) {
        this.f100305g = mBeforeTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    /* renamed from: e */
    public final void m106977e(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f100300b = frameLayout2;
            frameLayout2.setId(this.f100303e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    /* renamed from: h */
    public final void m106980h(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.inflatedId}, 0, 0);
        this.f100303e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    /* renamed from: i */
    public void m106981i(Context context, FragmentManager manager) {
        m106977e(context);
        super.setup();
        this.f100301c = context;
        this.f100302d = manager;
        m106976d();
    }

    /* renamed from: j */
    public void m106982j(Context context, FragmentManager manager, int containerId) {
        m106977e(context);
        super.setup();
        this.f100301c = context;
        this.f100302d = manager;
        this.f100303e = containerId;
        m106976d();
        this.f100300b.setId(containerId);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        FragmentTransaction fragmentTransactionBeginTransaction = null;
        for (int i11 = 0; i11 < this.f100299a.size(); i11++) {
            C26129e c26129e = this.f100299a.get(i11);
            c26129e.f100312d = this.f100302d.findFragmentByTag(c26129e.f100309a);
            if (c26129e.f100312d != null && !c26129e.f100312d.isDetached()) {
                if (c26129e.f100309a.equals(currentTabTag)) {
                    this.f100306h = c26129e;
                } else {
                    if (fragmentTransactionBeginTransaction == null) {
                        fragmentTransactionBeginTransaction = this.f100302d.beginTransaction();
                    }
                    fragmentTransactionBeginTransaction.detach(c26129e.f100312d);
                }
            }
        }
        this.f100307i = true;
        FragmentTransaction fragmentTransactionM106975c = m106975c(currentTabTag, fragmentTransactionBeginTransaction);
        if (fragmentTransactionM106975c != null) {
            fragmentTransactionM106975c.commitAllowingStateLoss();
            this.f100302d.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f100307i = false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.curTab = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String tabId) {
        FragmentTransaction fragmentTransactionM106975c;
        NBSActionInstrumentation.onTabChangedEnter(tabId);
        InterfaceC26126b interfaceC26126b = this.f100305g;
        if (interfaceC26126b != null && !interfaceC26126b.mo66102a(tabId)) {
            NBSActionInstrumentation.onTabChangedExit();
            return;
        }
        if (this.f100307i && (fragmentTransactionM106975c = m106975c(tabId, null)) != null) {
            fragmentTransactionM106975c.commitAllowingStateLoss();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f100304f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(tabId);
        }
        NBSActionInstrumentation.onTabChangedExit();
    }

    public FragmentTabHost(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100299a = new ArrayList<>();
        m106980h(context, attrs);
    }
}
