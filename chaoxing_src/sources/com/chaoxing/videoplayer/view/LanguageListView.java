package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.LanguageData;
import com.chaoxing.videoplayer.model.LanguageItem;
import com.chaoxing.videoplayer.view.HoriLanguageAdapter;
import com.chaoxing.videoplayer.view.LanguageListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LanguageListView extends RelativeLayout implements LifecycleOwner, HoriLanguageAdapter.InterfaceC25030b {

    /* renamed from: a */
    public RecyclerView f95465a;

    /* renamed from: b */
    public ProgressBar f95466b;

    /* renamed from: c */
    public TextView f95467c;

    /* renamed from: d */
    public HoriLanguageAdapter f95468d;

    /* renamed from: e */
    public AbstractC25035b f95469e;

    /* renamed from: f */
    public LifecycleRegistry f95470f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.LanguageListView$a */
    public class ViewOnAttachStateChangeListenerC25034a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC25034a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v11) {
            LanguageListView.this.f95470f.markState(Lifecycle.State.RESUMED);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v11) {
            LanguageListView.this.f95470f.markState(Lifecycle.State.DESTROYED);
            LanguageListView.this.f95469e = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.LanguageListView$b */
    public static abstract class AbstractC25035b {

        /* renamed from: a */
        public LanguageItem f95472a;

        /* renamed from: b */
        public abstract LiveData<LanguageData> mo80795b();

        /* renamed from: c */
        public abstract void mo80796c(LanguageListView view, LanguageItem item);

        /* renamed from: a */
        public LanguageItem m102656a() {
            return this.f95472a;
        }
    }

    public LanguageListView(@NonNull Context context) {
        super(context);
        this.f95470f = new LifecycleRegistry(this);
        m102654f();
    }

    /* renamed from: e */
    private void m102652e() {
        this.f95466b.setVisibility(8);
    }

    /* renamed from: h */
    private void m102653h() {
        this.f95466b.setVisibility(0);
    }

    @Override // com.chaoxing.videoplayer.view.HoriLanguageAdapter.InterfaceC25030b
    /* renamed from: a */
    public void mo102641a(int position, LanguageItem languageItem) {
        AbstractC25035b abstractC25035b = this.f95469e;
        if (abstractC25035b != null) {
            abstractC25035b.mo80796c(this, languageItem);
        }
    }

    /* renamed from: g */
    public void m102655g() {
        if (this.f95469e != null) {
            m102653h();
            this.f95469e.mo80795b().observe(this, new Observer() { // from class: zt.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LanguageListView.m102649b(this.f152559a, (LanguageData) obj);
                }
            });
        }
    }

    public AbstractC25035b getDataSource() {
        return this.f95469e;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f95470f;
    }

    public void setDataSource(AbstractC25035b callback) {
        this.f95469e = callback;
    }

    /* renamed from: b */
    public static /* synthetic */ void m102649b(LanguageListView languageListView, LanguageData languageData) {
        LanguageItem languageItemM102656a;
        languageListView.m102652e();
        if (languageData == null) {
            languageListView.f95468d.m102637p();
            return;
        }
        if (languageData.getResult() == 1) {
            HoriLanguageAdapter horiLanguageAdapter = languageListView.f95468d;
            AbstractC25035b abstractC25035b = languageListView.f95469e;
            if (abstractC25035b != null) {
                languageItemM102656a = abstractC25035b.m102656a();
            } else {
                languageItemM102656a = null;
            }
            horiLanguageAdapter.m102640s(languageItemM102656a);
            languageListView.f95468d.m102639r(languageData.getData());
            return;
        }
        C6518a.m23606k(languageListView.getContext(), languageData.getMsg()).m23623s();
    }

    /* renamed from: f */
    public void m102654f() {
        View.inflate(getContext(), C24946R.layout.view_language_list, this);
        this.f95465a = (RecyclerView) findViewById(C24946R.id.rv_language_list);
        this.f95466b = (ProgressBar) findViewById(C24946R.id.pb_loading);
        this.f95467c = (TextView) findViewById(C24946R.id.tv_reload);
        this.f95465a.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.f95465a.addItemDecoration(new GridItemSpacingDecoration(3, (int) C6514d.m23592a(getContext(), 16.0f), (int) C6514d.m23592a(getContext(), 14.0f), false));
        HoriLanguageAdapter horiLanguageAdapter = new HoriLanguageAdapter(getContext());
        this.f95468d = horiLanguageAdapter;
        horiLanguageAdapter.m102638q(this);
        this.f95465a.setAdapter(this.f95468d);
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC25034a());
    }

    public LanguageListView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f95470f = new LifecycleRegistry(this);
        m102654f();
    }

    public LanguageListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95470f = new LifecycleRegistry(this);
        m102654f();
    }

    public LanguageListView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f95470f = new LifecycleRegistry(this);
        m102654f();
    }
}
