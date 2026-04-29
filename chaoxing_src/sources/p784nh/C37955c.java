package p784nh;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.fanya.flower.model.MoocFlowerConfig;
import com.chaoxing.mobile.fanya.flower.model.MoocMemberItem;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticData;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem;
import com.fanzhou.loader.DataListLoaderNew;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.C26058b;
import java.util.List;
import nl.C37968a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37955c {

    /* renamed from: a */
    public static final int f140210a = 3;

    /* renamed from: b */
    public static final int f140211b = 65315;

    /* renamed from: c */
    public static C37955c f140212c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ f f140213a;

        public a(final f val$listener) {
            this.f140213a = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj != null) {
                MoocFlowerConfig moocFlowerConfig = (MoocFlowerConfig) obj;
                if (moocFlowerConfig.getLoadResult() == 1 || moocFlowerConfig.getLoadResult() == 2) {
                    f fVar = this.f140213a;
                    if (fVar != null) {
                        fVar.m156349a(moocFlowerConfig.getLoadResult());
                        return;
                    }
                    return;
                }
                f fVar2 = this.f140213a;
                if (fVar2 != null) {
                    fVar2.m156350b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$b */
    public class b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ e f140215a;

        public b(final e val$listener) {
            this.f140215a = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            TDataListNew tDataListNew = (TDataListNew) obj;
            if (tDataListNew == null || tDataListNew.getResult() != 1) {
                String msg = tDataListNew != null ? tDataListNew.getMsg() : "";
                e eVar = this.f140215a;
                if (eVar != null) {
                    eVar.mo156347a(msg);
                    return;
                }
                return;
            }
            List<MoocStaticData> data = tDataListNew.getData();
            e eVar2 = this.f140215a;
            if (eVar2 != null) {
                eVar2.mo156348b(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$c */
    public class c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ d f140217a;

        public c(final d val$listener) {
            this.f140217a = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            TMsg tMsg = (TMsg) obj;
            if (tMsg.getResult() == 1) {
                d dVar = this.f140217a;
                if (dVar != null) {
                    dVar.mo156346b();
                    return;
                }
                return;
            }
            String str = (String) tMsg.getMsg();
            d dVar2 = this.f140217a;
            if (dVar2 != null) {
                dVar2.mo156345a(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$d */
    public interface d {
        /* renamed from: a */
        void mo156345a(String errorMsg);

        /* renamed from: b */
        void mo156346b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$e */
    public interface e {
        /* renamed from: a */
        void mo156347a(String errorMsg);

        /* renamed from: b */
        void mo156348b(List<MoocStaticData> studentFlowers);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$f */
    public interface f {
        /* renamed from: a */
        void m156349a(int loadResult);

        /* renamed from: b */
        void m156350b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nh.c$g */
    public class g implements LoaderManager.LoaderCallbacks<TDataListNew<MoocStaticDataItem>> {

        /* renamed from: a */
        public Context f140219a;

        /* renamed from: b */
        public LoaderManager f140220b;

        /* renamed from: c */
        public e f140221c;

        public g(Context count, LoaderManager loaderManager, e listener) {
            this.f140219a = count;
            this.f140220b = loaderManager;
            this.f140221c = listener;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataListNew<MoocStaticDataItem>> loader, TDataListNew<MoocStaticDataItem> data) {
            this.f140220b.destroyLoader(65315);
            if (this.f140219a == null || data.getResult() == 1) {
                return;
            }
            String msg = data.getMsg();
            e eVar = this.f140221c;
            if (eVar != null) {
                eVar.mo156347a(msg);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataListNew<MoocStaticDataItem>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65315) {
                return new DataListLoaderNew(this.f140219a, args, MoocStaticDataItem.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataListNew<MoocStaticDataItem>> loader) {
        }
    }

    /* renamed from: e */
    public synchronized void m156344e(Context mContext, final f listener) {
        C37959g c37959g = new C37959g(mContext);
        c37959g.mo890t(new a(listener));
        c37959g.m106456f(new String[0]);
    }

    /* renamed from: b */
    public static C37955c m156340b() {
        if (f140212c == null) {
            synchronized (C37955c.class) {
                f140212c = new C37955c();
            }
        }
        return f140212c;
    }

    /* renamed from: a */
    public void m156341a(Context mContext, int id2, int addScore, int type, String uid, String classId, final d listener) {
        C37953a c37953a = new C37953a(mContext);
        c37953a.m156331y(new c(listener));
        c37953a.m106456f(id2 + "", addScore + "", type + "", uid, classId);
    }

    /* renamed from: c */
    public boolean m156342c(Context mContext) {
        return C37968a.m156429j(mContext).m156436n();
    }

    /* renamed from: d */
    public void m156343d(Context mContext, LoaderManager mLoaderManager, List<MoocMemberItem> memberItems, final e listener) {
        String strM86706H5 = C21883s.m86706H5();
        C37954b c37954b = new C37954b(mContext);
        c37954b.m156333A(memberItems);
        c37954b.m156339z(new b(listener));
        c37954b.m106456f(strM86706H5);
    }
}
