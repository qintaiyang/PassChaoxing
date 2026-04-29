package com.tbruyelle.rxpermissions2;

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
import p20.C38875b;
import p20.C38876c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RxPermissionsFragment extends Fragment {

    /* renamed from: f */
    public static final int f115233f = 42;

    /* renamed from: d */
    public Map<String, PublishSubject<C38875b>> f115234d = new HashMap();

    /* renamed from: e */
    public boolean f115235e;

    /* renamed from: n9 */
    public void m122599n9(String[] strArr, int[] iArr, boolean[] zArr) {
        int length = strArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            m122598m9("onRequestPermissionsResult  " + strArr[i11]);
            PublishSubject<C38875b> publishSubject = this.f115234d.get(strArr[i11]);
            if (publishSubject == null) {
                Log.e(C38876c.f141765b, "RxPermissions.onRequestPermissionsResult invoked but didn't find the corresponding permission request.");
                return;
            }
            this.f115234d.remove(strArr[i11]);
            publishSubject.onNext(new C38875b(strArr[i11], iArr[i11] == 0, zArr[i11]));
            publishSubject.onComplete();
        }
    }

    /* renamed from: i9 */
    public boolean m122594i9(@NonNull String str) {
        return this.f115234d.containsKey(str);
    }

    /* renamed from: j9 */
    public PublishSubject<C38875b> m122595j9(@NonNull String str) {
        return this.f115234d.get(str);
    }

    /* renamed from: m9 */
    public void m122598m9(String str) {
        if (this.f115235e) {
            Log.d(C38876c.f141765b, str);
        }
    }

    @TargetApi(23)
    /* renamed from: o9 */
    public void m122600o9(@NonNull String[] strArr) {
        requestPermissions(strArr, 42);
    }

    /* renamed from: p9 */
    public void m122601p9(boolean z11) {
        this.f115235e = z11;
    }

    /* renamed from: q9 */
    public void m122602q9(@NonNull String str, @NonNull PublishSubject<C38875b> publishSubject) {
        this.f115234d.put(str, publishSubject);
    }

    @TargetApi(23)
    /* renamed from: k9 */
    public boolean m122596k9(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (activity.checkSelfPermission(str) == 0) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }

    @TargetApi(23)
    /* renamed from: l9 */
    public boolean m122597l9(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getPackageManager().isPermissionRevokedByPolicy(str, getActivity().getPackageName());
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != 42) {
            return;
        }
        boolean[] zArr = new boolean[strArr.length];
        for (int i12 = 0; i12 < strArr.length; i12++) {
            zArr[i12] = shouldShowRequestPermissionRationale(strArr[i12]);
        }
        m122599n9(strArr, iArr, zArr);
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
