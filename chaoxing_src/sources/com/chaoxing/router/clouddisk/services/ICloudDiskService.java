package com.chaoxing.router.clouddisk.services;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import java.util.List;
import p930rr.InterfaceC39606e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface ICloudDiskService extends IProvider {
    /* renamed from: a */
    LiveData<List<Object>> mo39758a(Fragment fragment, CloudSelectRules rules);

    /* renamed from: b */
    void mo39759b(Context context, CloudParams params);

    /* renamed from: c */
    void mo39760c(Context context, CloudParams params);

    /* renamed from: d */
    InterfaceC39606e mo39761d();

    /* renamed from: e */
    void mo39762e(Context context, CloudParams params);

    /* renamed from: f */
    LiveData<Object> mo39763f(Fragment fragment, CloudSelectRules rules);

    /* renamed from: h */
    Intent mo39764h(Context context, CloudParams params);

    /* renamed from: i */
    LiveData<Object> mo39765i(AppCompatActivity activity, CloudSelectRules rules);

    /* renamed from: k */
    LiveData<List<Object>> mo39766k(Context context, CloudSelectRules rules);

    /* renamed from: l */
    LiveData<List<Object>> mo39767l(AppCompatActivity activity, CloudSelectRules rules);

    /* renamed from: m */
    void mo39768m(Context context, CloudParams params);

    /* renamed from: n */
    void mo39769n(Context context, CloudParams params);
}
