package com.chaoxing.study.mine;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.C1730n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.QrCodeGenerator;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.mine.QrcodeDialogFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.util.concurrent.atomic.AtomicBoolean;
import p1119yd.C41628a;
import p540e9.C32778a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class QrcodeDialogFragment extends AppCompatDialogFragment {

    /* renamed from: d */
    public ImageView f93897d;

    /* renamed from: e */
    public TextView f93898e;

    /* renamed from: f */
    public ImageView f93899f;

    /* renamed from: g */
    public ImageView f93900g;

    /* renamed from: h */
    public TextView f93901h;

    /* renamed from: i */
    public View f93902i;

    /* renamed from: j */
    public QrcodeViewModel f93903j;

    /* renamed from: k */
    public View.OnClickListener f93904k = new ViewOnClickListenerC24667e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C24662a();
        public UserProfile personalInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$Params$a */
        public class C24662a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.personalInfo = (UserProfile) in2.readParcelable(UserProfile.class.getClassLoader());
        }

        public static Params crate(@NonNull UserProfile personalInfo) {
            Params params = new Params();
            params.personalInfo = personalInfo;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.personalInfo, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$a */
    public class C24663a implements ViewModelProvider.Factory {

        /* renamed from: a */
        public final /* synthetic */ Params f93905a;

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return C1730n.m2033b(this, cls, creationExtras);
        }

        public C24663a(final Params val$params) {
            this.f93905a = val$params;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
            return new QrcodeViewModel(QrcodeDialogFragment.this.requireActivity().getApplication(), this.f93905a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$b */
    public class C24664b implements Observer<C32518b<DataModel<QrcodeInfo>>> {
        public C24664b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<QrcodeInfo>> apiResponse) {
            if (apiResponse.m132375f()) {
                QrcodeDialogFragment.this.f93902i.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                DataModel<QrcodeInfo> dataModel = apiResponse.f125855c;
                if (dataModel.getResult() != 1 || dataModel.getData() == null) {
                    QrcodeDialogFragment.this.m100971s9(dataModel.getErrorMsg());
                    return;
                } else {
                    QrcodeDialogFragment.this.m100972t9(dataModel.getData());
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                QrcodeDialogFragment.this.m100971s9(C41628a.m168537a(apiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$c */
    public class C24665c implements Observer<Bitmap> {
        public C24665c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Bitmap bitmap) {
            QrcodeDialogFragment.this.f93900g.setImageBitmap(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$d */
    public class C24666d extends LiveData<Bitmap> {

        /* renamed from: a */
        public AtomicBoolean f93909a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ QrCodeGenerator f93910b;

        public C24666d(final QrCodeGenerator val$generator) {
            this.f93910b = val$generator;
        }

        /* renamed from: a */
        public static /* synthetic */ void m100978a(C24666d c24666d, QrCodeGenerator qrCodeGenerator) {
            c24666d.getClass();
            c24666d.postValue(qrCodeGenerator.m23449b());
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f93909a.compareAndSet(false, true)) {
                final QrCodeGenerator qrCodeGenerator = this.f93910b;
                new Thread(new Runnable() { // from class: com.chaoxing.study.mine.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        QrcodeDialogFragment.C24666d.m100978a(this.f93978a, qrCodeGenerator);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.QrcodeDialogFragment$e */
    public class ViewOnClickListenerC24667e implements View.OnClickListener {
        public ViewOnClickListenerC24667e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_share) {
                QrcodeDialogFragment.this.m100973u9();
            } else if (id2 == C8207R.id.iv_copy) {
                QrcodeDialogFragment.this.m100967o9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m100967o9() {
        String inviteCode = this.f93903j.m100982b() != null ? this.f93903j.m100982b().getInviteCode() : null;
        if (C33960f.m137127c(inviteCode)) {
            return;
        }
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, inviteCode));
        C6518a.m23605j(getContext(), C8207R.string.mine_invite_code_copied).m23623s();
    }

    /* renamed from: p9 */
    private void m100968p9() {
        this.f93903j.m100983c().observe(this, new C24664b());
    }

    /* renamed from: r9 */
    public static QrcodeDialogFragment m100970r9(Params params) {
        QrcodeDialogFragment qrcodeDialogFragment = new QrcodeDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        qrcodeDialogFragment.setArguments(bundle);
        return qrcodeDialogFragment;
    }

    /* renamed from: s9 */
    public final void m100971s9(String message) {
        this.f93902i.setVisibility(8);
        C6518a.m23606k(requireContext(), message).m23623s();
    }

    /* renamed from: t9 */
    public final void m100972t9(QrcodeInfo qrcodeInfo) {
        this.f93902i.setVisibility(8);
        this.f93903j.m100984d(qrcodeInfo);
        this.f93898e.setText(qrcodeInfo.getInviteCode());
        String inviteCodeUrl = qrcodeInfo.getInviteCodeUrl();
        if (inviteCodeUrl != null && inviteCodeUrl.length() > 0) {
            new C24666d(C6475c.m23583b(requireContext().getApplicationContext()).m23458i((int) TypedValue.applyDimension(1, 220.0f, getResources().getDisplayMetrics())).m23454e(inviteCodeUrl).m23450a()).observe(this, new C24665c());
        }
        this.f93901h.setText(qrcodeInfo.getExpireTips());
        this.f93897d.setEnabled(true);
        this.f93899f.setEnabled(true);
    }

    /* renamed from: q9 */
    private void m100969q9() {
        ImageView imageView = (ImageView) getView().findViewById(C8207R.id.iv_share);
        this.f93897d = imageView;
        imageView.setOnClickListener(this.f93904k);
        this.f93897d.setEnabled(false);
        this.f93898e = (TextView) getView().findViewById(C8207R.id.tv_invitation_code);
        ImageView imageView2 = (ImageView) getView().findViewById(C8207R.id.iv_copy);
        this.f93899f = imageView2;
        imageView2.setOnClickListener(this.f93904k);
        this.f93899f.setEnabled(false);
        this.f93900g = (ImageView) getView().findViewById(C8207R.id.iv_qrcode);
        View viewFindViewById = getView().findViewById(C8207R.id.loading_view);
        this.f93902i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f93901h = (TextView) getView().findViewById(C8207R.id.tv_validity_period);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Params params;
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            params = (Params) getArguments().getParcelable("params");
        } else {
            params = null;
        }
        this.f93903j = (QrcodeViewModel) new ViewModelProvider(this, new C24663a(params)).get(QrcodeViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.dialog_user_qrcode, container, false);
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
        super.onResume();
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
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
        m100969q9();
        m100968p9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: u9 */
    public final void m100973u9() {
        C40307a.m163716j().mo63301m(requireContext(), this.f93903j.m100981a().personalInfo);
    }
}
