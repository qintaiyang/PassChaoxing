package com.chaoxing.mobile.datamigration;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.datamigration.DataMigrationFragment;
import com.chaoxing.mobile.datamigration.DataMigrationService;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p571fa.HandlerC33023b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DataMigrationFragment extends AppCompatDialogFragment {

    /* renamed from: d */
    public TextView f41385d;

    /* renamed from: e */
    public ProgressBar f41386e;

    /* renamed from: f */
    public TextView f41387f;

    /* renamed from: g */
    public DataMigrationService.BinderC12034b f41388g;

    /* renamed from: h */
    public final ServiceConnection f41389h = new ServiceConnectionC12031a();

    /* renamed from: i */
    public ValueAnimator f41390i;

    /* renamed from: j */
    public int f41391j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.datamigration.DataMigrationFragment$a */
    public class ServiceConnectionC12031a implements ServiceConnection {
        public ServiceConnectionC12031a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            DataMigrationFragment.this.f41388g = (DataMigrationService.BinderC12034b) service;
            DataMigrationFragment.this.m46382u9();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.datamigration.DataMigrationFragment$b */
    public class C12032b implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ int f41393a;

        public C12032b(final int val$newProgress) {
            this.f41393a = val$newProgress;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (DataMigrationFragment.this.isAdded()) {
                if (DataMigrationFragment.this.f41391j != 0 && DataMigrationFragment.this.f41386e.getProgress() != DataMigrationFragment.this.f41391j) {
                    int i11 = DataMigrationFragment.this.f41391j;
                    DataMigrationFragment.this.f41391j = 0;
                    DataMigrationFragment.this.m46380v9(i11);
                }
                if (this.f41393a == 100) {
                    DataMigrationFragment.this.f41385d.setText(C8207R.string.data_migration_complete);
                    new HandlerC33023b(DataMigrationFragment.this).postDelayed(new Runnable() { // from class: ug.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            DataMigrationFragment.this.requireActivity().finish();
                        }
                    }, 1000L);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m46380v9(final int newProgress) {
        ValueAnimator valueAnimator = this.f41390i;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f41391j = newProgress;
            return;
        }
        ValueAnimator duration = ValueAnimator.ofInt(this.f41386e.getProgress(), newProgress).setDuration((newProgress - this.f41386e.getProgress()) * 20);
        this.f41390i = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ug.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DataMigrationFragment.m46369i9(this.f147864a, valueAnimator2);
            }
        });
        this.f41390i.addListener(new C12032b(newProgress));
        this.f41390i.start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f41388g != null) {
            requireContext().unbindService(this.f41389h);
        }
        super.onDestroyView();
    }

    /* renamed from: r9 */
    public final void m46381r9() {
        getContext().bindService(new Intent(getContext(), (Class<?>) DataMigrationService.class), this.f41389h, 1);
    }

    /* renamed from: u9 */
    public final void m46382u9() {
        this.f41388g.m46391a().observe(this, new Observer() { // from class: ug.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f147865a.m46380v9(((Integer) obj).intValue());
            }
        });
        this.f41388g.m46392b();
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m46369i9(DataMigrationFragment dataMigrationFragment, ValueAnimator valueAnimator) {
        if (!dataMigrationFragment.isAdded()) {
            return;
        }
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        dataMigrationFragment.f41386e.setProgress(num.intValue());
        dataMigrationFragment.f41387f.setText(dataMigrationFragment.getString(C8207R.string.data_migration_loading, num));
    }

    /* renamed from: s9 */
    private void m46378s9() {
        m46381r9();
    }

    /* renamed from: t9 */
    private void m46379t9() {
        TextView textView = (TextView) getView().findViewById(C8207R.id.tv_title);
        this.f41385d = textView;
        textView.setText(C8207R.string.data_migration_title);
        ProgressBar progressBar = (ProgressBar) getView().findViewById(C8207R.id.progress_bar);
        this.f41386e = progressBar;
        progressBar.setMax(100);
        this.f41386e.setProgress(0);
        TextView textView2 = (TextView) getView().findViewById(C8207R.id.tv_progress);
        this.f41387f = textView2;
        textView2.setText(getString(C8207R.string.data_migration_loading, 0));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_data_migrate, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        m46379t9();
        m46378s9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
