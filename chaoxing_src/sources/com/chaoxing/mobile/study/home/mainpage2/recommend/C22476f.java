package com.chaoxing.mobile.study.home.mainpage2.recommend;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Timer;
import java.util.TimerTask;
import jm.C35165e;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22476f {

    /* renamed from: a */
    public Timer f82867a;

    /* renamed from: b */
    public c f82868b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.f$c */
    public static class c extends TimerTask {
        private List<Resource> confirmList;
        private List<Resource> showList;

        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        private void analysis() {
            ArrayList arrayList = new ArrayList();
            List<Resource> list = this.confirmList;
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(this.confirmList);
                this.confirmList.clear();
            }
            List<Resource> list2 = this.showList;
            if (list2 != null && !list2.isEmpty()) {
                ListIterator<Resource> listIterator = this.showList.listIterator();
                while (listIterator.hasNext()) {
                    Resource next = listIterator.next();
                    if (next.getContents() instanceof RecommendTopic) {
                        RecommendTopic recommendTopic = (RecommendTopic) next.getContents();
                        if (C22476f.m89678c(recommendTopic.getTimeTag())) {
                            recommendTopic.setTimeTag(0L);
                            listIterator.remove();
                            arrayList.add(next);
                        }
                    } else if (next.getContents() instanceof RecommendNote) {
                        RecommendNote recommendNote = (RecommendNote) next.getContents();
                        if (C22476f.m89678c(recommendNote.getTimeTag())) {
                            recommendNote.setTimeTag(0L);
                            listIterator.remove();
                            arrayList.add(next);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            analysisHomeRecommendExposure(arrayList);
            C22476f.m89677b(covert2AnalysisRids(arrayList));
        }

        private String covert2AnalysisRids(List<Resource> resourceList) {
            StringBuilder sb2 = new StringBuilder();
            for (Resource resource : resourceList) {
                if ((resource.getContents() instanceof RecommendTopic) || (resource.getContents() instanceof RecommendNote)) {
                    sb2.append(resource.getKey());
                    sb2.append("_");
                    sb2.append(resource.getCataid());
                    sb2.append(",");
                }
            }
            return sb2.length() > 0 ? sb2.substring(0, sb2.length() - 1) : sb2.toString();
        }

        public void setData(List<Resource> showList, List<Resource> confirmList) {
            this.showList = showList;
            this.confirmList = confirmList;
        }

        public static void analysisHomeRecommendExposure(List<Resource> resourceList) {
            for (Resource resource : resourceList) {
                if (resource.getContents() instanceof RecommendTopic) {
                    C35165e.m139675l(resource.getCataid(), resource.getKey(), ((RecommendTopic) resource.getContents()).getUuid());
                } else {
                    C35165e.m139675l(resource.getCataid(), resource.getKey(), null);
                }
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                analysis();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.f$a */
    public class a implements Observer<C32518b<String>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            C6335d.m22919d().mo22905d("analysis_home:", "recommend");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.f$b */
    public class b implements InterfaceC39534f<String> {
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(@NonNull InterfaceC39530d<String> call, @NonNull Throwable t11) {
            C6335d.m22919d().mo22905d("analysis_home:", "recommends fail");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(@NonNull InterfaceC39530d<String> call, @NonNull C39533e0<String> response) {
            C6335d.m22919d().mo22905d("analysis_home:", "recommends");
        }
    }

    /* renamed from: a */
    public static void m89676a(String cataid, String key) {
        C22474d.m89662e().m89666b(key + "_" + cataid).observeForever(new a());
    }

    /* renamed from: c */
    public static boolean m89678c(long timeTag) {
        return timeTag > 0 && System.currentTimeMillis() - timeTag >= 1000;
    }

    /* renamed from: f */
    public void m89681f() {
        c cVar = this.f82868b;
        if (cVar != null) {
            cVar.cancel();
            this.f82868b = null;
        }
        Timer timer = this.f82867a;
        if (timer != null) {
            timer.cancel();
            this.f82867a = null;
        }
    }

    /* renamed from: b */
    public static void m89677b(String rids) {
        if (C33960f.m137127c(rids)) {
            return;
        }
        C22474d.m89662e().m89667c(rids).mo160392i(new b());
    }

    /* renamed from: d */
    public static void m89679d(List<Resource> resourceList, Resource resource) {
        ListIterator<Resource> listIterator = resourceList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next() == resource) {
                listIterator.remove();
                return;
            }
        }
    }

    /* renamed from: e */
    public void m89680e(List<Resource> showList, List<Resource> confirmList) {
        m89681f();
        this.f82867a = new Timer();
        c cVar = new c(null);
        this.f82868b = cVar;
        cVar.setData(showList, confirmList);
        this.f82867a.schedule(this.f82868b, 5000L, 5000L);
    }
}
