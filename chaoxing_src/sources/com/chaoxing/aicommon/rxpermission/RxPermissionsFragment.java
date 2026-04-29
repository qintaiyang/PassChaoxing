package com.chaoxing.aicommon.rxpermission;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import p1110y4.C41538a;
import p1110y4.C41540c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RxPermissionsFragment extends Fragment {

    /* renamed from: f */
    public static final int f16807f = 42;

    /* renamed from: d */
    public Map<String, PublishSubject<C41538a>> f16808d = new HashMap();

    /* renamed from: e */
    public boolean f16809e;

    /* renamed from: n9 */
    public void m18783n9(String[] permissions, int[] grantResults, boolean[] shouldShowRequestPermissionRationale) {
        int length = permissions.length;
        for (int i11 = 0; i11 < length; i11++) {
            m18782m9("onRequestPermissionsResult  " + permissions[i11]);
            PublishSubject<C41538a> publishSubject = this.f16808d.get(permissions[i11]);
            if (publishSubject == null) {
                Log.e(C41540c.f150912b, "RxPermissions.onRequestPermissionsResult invoked but didn't find the corresponding permission request.");
                return;
            }
            this.f16808d.remove(permissions[i11]);
            publishSubject.onNext(new C41538a(permissions[i11], grantResults[i11] == 0, shouldShowRequestPermissionRationale[i11]));
            publishSubject.onComplete();
        }
    }

    /* renamed from: i9 */
    public boolean m18778i9(@NonNull String permission) {
        return this.f16808d.containsKey(permission);
    }

    /* renamed from: j9 */
    public PublishSubject<C41538a> m18779j9(@NonNull String permission) {
        return this.f16808d.get(permission);
    }

    /* renamed from: m9 */
    public void m18782m9(String message) {
        if (this.f16809e) {
            Log.d(C41540c.f150912b, message);
        }
    }

    @TargetApi(23)
    /* renamed from: o9 */
    public void m18784o9(@NonNull String[] permissions) {
        requestPermissions(permissions, 42);
    }

    /* renamed from: p9 */
    public void m18785p9(boolean logging) {
        this.f16809e = logging;
    }

    /* renamed from: q9 */
    public void m18786q9(@NonNull String permission, @NonNull PublishSubject<C41538a> subject) {
        this.f16808d.put(permission, subject);
    }

    @TargetApi(23)
    /* renamed from: k9 */
    public boolean m18780k9(String permission) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (activity.checkSelfPermission(permission) == 0) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }

    @TargetApi(23)
    /* renamed from: l9 */
    public boolean m18781l9(String permission) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getPackageManager().isPermissionRevokedByPolicy(permission, getActivity().getPackageName());
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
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
    @TargetApi(23)
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 42) {
            return;
        }
        boolean[] zArr = new boolean[permissions.length];
        for (int i11 = 0; i11 < permissions.length; i11++) {
            zArr[i11] = shouldShowRequestPermissionRationale(permissions[i11]);
        }
        m18783n9(permissions, grantResults, zArr);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
