package com.chaoxing.mobile.voice.cloud;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006a5.AbstractC0095e;
import p011aa.C0117a;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AiCloudFileSelector extends AbstractC0095e implements LifecycleOwner {

    /* renamed from: b */
    public final LifecycleRegistry f84265b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m91584g() {
        this.f84265b.setCurrentState(Lifecycle.State.DESTROYED);
        this.f295a = null;
    }

    @Override // p006a5.AbstractC0095e
    /* renamed from: a */
    public void mo425a(Fragment fragment, List<String> ext) {
        ArrayList arrayList = new ArrayList();
        if (ext != null && !ext.isEmpty()) {
            arrayList.addAll(ext);
        }
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(fragment, cloudSelectRules).observe(this, new Observer() { // from class: com.chaoxing.mobile.voice.cloud.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiCloudFileSelector.m91582c(this.f84274a, (List) obj);
            }
        });
    }

    /* renamed from: e */
    public final AiAnalysisFile m91585e(CloudDiskFile1 cloud) {
        AiAgentFile aiAgentFile = new AiAgentFile();
        aiAgentFile.setName(cloud.getName());
        aiAgentFile.setExtraJson(C41869a.m169307g(cloud));
        aiAgentFile.setExtra(cloud);
        if (!C0117a.m582d(cloud.getSize()) && TextUtils.isDigitsOnly(cloud.getSize())) {
            aiAgentFile.setLength(Long.parseLong(cloud.getSize()));
        }
        return new AiAnalysisFile(aiAgentFile, AnalysisFileType.cloud_file);
    }

    /* renamed from: f */
    public final void m91586f(List<CloudDiskFile1> cloudList) {
        ArrayList arrayList = new ArrayList();
        Iterator<CloudDiskFile1> it = cloudList.iterator();
        while (it.hasNext()) {
            arrayList.add(m91585e(it.next()));
        }
        AbstractC0095e.a aVar = this.f295a;
        if (aVar != null) {
            aVar.mo427r7(arrayList);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f84265b;
    }

    public AiCloudFileSelector(LifecycleOwner owner) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f84265b = lifecycleRegistry;
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.voice.cloud.AiCloudFileSelector.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner2) {
                owner2.getLifecycle().removeObserver(this);
                AiCloudFileSelector.this.m91584g();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                C1715c.m2025c(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                C1715c.m2026d(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                C1715c.m2027e(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                C1715c.m2028f(this, lifecycleOwner);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ void m91582c(AiCloudFileSelector aiCloudFileSelector, List list) {
        CloudDiskFile1 cloudDiskFile1M39488k;
        aiCloudFileSelector.getClass();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof CloudDiskFile1) {
                    arrayList.add((CloudDiskFile1) obj);
                } else {
                    Resource resource = (Resource) obj;
                    if ((resource.getContents() instanceof YunPan) && (cloudDiskFile1M39488k = C10355f0.m39488k(resource)) != null) {
                        arrayList.add(cloudDiskFile1M39488k);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                aiCloudFileSelector.m91586f(arrayList);
            }
        }
    }
}
