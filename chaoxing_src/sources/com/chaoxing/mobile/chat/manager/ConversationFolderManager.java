package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import bf.C2956i;
import bf.C2957j;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.bean.ConversationItem;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p514df.C32561l0;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationFolderManager extends C10880b {

    /* renamed from: g */
    public static List<ConversationFolder> f28305g = null;

    /* renamed from: h */
    public static List<ConversationItem> f28306h = null;

    /* renamed from: i */
    public static Executor f28307i = C10881c.m41487g();

    /* renamed from: j */
    public static final String f28308j = "ROOT_SYSTEM_MSG";

    /* renamed from: k */
    public static final String f28309k = "SYSTEM_MSG_FOLDER";

    /* renamed from: l */
    public static final String f28310l = "SP_CONVERSATION_RECORD_TIME";

    /* renamed from: m */
    public static ConversationFolderManager f28311m;

    /* renamed from: b */
    public C2956i f28312b;

    /* renamed from: c */
    public C2957j f28313c;

    /* renamed from: d */
    public List<FolderCache> f28314d;

    /* renamed from: e */
    public ConversationFolder f28315e;

    /* renamed from: f */
    public boolean f28316f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FolderCache implements Parcelable {
        public static final Parcelable.Creator<FolderCache> CREATOR = new C8650a();
        public ArrayList<ConversationInfo> conversionInfoList;
        public ConversationFolder folder;
        private long lastMsgTime;
        public int redPointStatus;
        public ArrayList<String> subFolderList;
        public int unReadCount;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$FolderCache$a */
        public class C8650a implements Parcelable.Creator<FolderCache> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public FolderCache createFromParcel(Parcel source) {
                return new FolderCache(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public FolderCache[] newArray(int size) {
                return new FolderCache[size];
            }
        }

        public FolderCache() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FolderCache(Parcel in2) {
            this.folder = (ConversationFolder) in2.readParcelable(ConversationFolder.class.getClassLoader());
            this.conversionInfoList = in2.createTypedArrayList(ConversationInfo.CREATOR);
            this.subFolderList = in2.createStringArrayList();
            this.lastMsgTime = in2.readLong();
            this.unReadCount = in2.readInt();
            this.redPointStatus = in2.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.folder, flags);
            dest.writeTypedList(this.conversionInfoList);
            dest.writeStringList(this.subFolderList);
            dest.writeLong(this.lastMsgTime);
            dest.writeInt(this.unReadCount);
            dest.writeInt(this.redPointStatus);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$a */
    public class C8651a implements InterfaceC40499d<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28317a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f28318b;

        public C8651a(final String val$itemId, final InterfaceC26057a val$listener) {
            this.f28317a = val$itemId;
            this.f28318b = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            if (tData == null || tData.getResult() != 1 || ConversationFolderManager.f28306h == null) {
                return;
            }
            for (int i11 = 0; i11 < ConversationFolderManager.f28306h.size(); i11++) {
                ConversationItem conversationItem = ConversationFolderManager.f28306h.get(i11);
                if (this.f28317a.equals(conversationItem.getId()) && 1002 == conversationItem.getType()) {
                    ConversationFolderManager.this.f28313c.m4298q(this.f28317a, 1002);
                    ConversationFolderManager.f28306h.remove(i11);
                    InterfaceC26057a interfaceC26057a = this.f28318b;
                    if (interfaceC26057a != null) {
                        interfaceC26057a.onPostExecute(tData);
                        return;
                    }
                    return;
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28318b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$b */
    public class C8652b implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28320a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$b$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C8652b(final String val$url) {
            this.f28320a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m32794a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28320a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM32794a = m32794a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM32794a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$c */
    public class C8653c implements InterfaceC40499d<TDataList<ConversationFolder>> {
        public C8653c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<ConversationFolder> tDataList) {
            if (tDataList == null || tDataList.getResult() != 1) {
                return;
            }
            List<ConversationFolder> list = tDataList.getData().getList();
            if (list == null) {
                list = new ArrayList<>();
            }
            ConversationFolderManager.this.m32766b0(list);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$d */
    public class C8654d implements InterfaceC40498c<TDataList<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28324a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$d$a */
        public class a extends C2815a<TDataList<ConversationFolder>> {
            public a() {
            }
        }

        public C8654d(final String val$url) {
            this.f28324a = val$url;
        }

        /* renamed from: a */
        public TDataList<ConversationFolder> m32796a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TDataList<ConversationFolder> tDataList = (TDataList) C0133a.m638c(C33627c.m135959g(this.f28324a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataList;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<ConversationFolder> tDataListM32796a = m32796a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM32796a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$e */
    public class C8655e implements InterfaceC40499d<Void> {
        public C8655e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            EventBus.getDefault().post(new C32561l0());
            ConversationFolderManager.this.f28316f = true;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$f */
    public class C8656f implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f28328a;

        public C8656f(final List val$listItemTemp) {
            this.f28328a = val$listItemTemp;
        }

        /* renamed from: a */
        public Void m32798a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ConversationFolderManager.f28305g != null) {
                ConversationFolderManager.this.f28312b.m4286s(ConversationFolderManager.f28305g);
            }
            ConversationFolderManager.this.f28313c.m4299r();
            ConversationFolderManager.this.f28313c.m4303v(this.f28328a);
            ConversationFolderManager.f28306h = ConversationFolderManager.this.f28313c.m4294j();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM32798a = m32798a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM32798a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$g */
    public class C8657g implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Runnable f28330a;

        public C8657g(final Runnable val$runnable) {
            this.f28330a = val$runnable;
        }

        /* renamed from: a */
        public Void m32799a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f28330a.run();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM32799a = m32799a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM32799a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$h */
    public class C8658h implements InterfaceC40499d<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28332a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f28333b;

        public C8658h(final String val$folderId, final InterfaceC26057a val$listener) {
            this.f28332a = val$folderId;
            this.f28333b = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            if (tData != null && tData.getResult() == 1) {
                ConversationFolderManager.this.m32768d0(this.f28332a);
                ConversationFolderManager.this.m32756Q();
            }
            InterfaceC26057a interfaceC26057a = this.f28333b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28333b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$i */
    public class C8659i implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28335a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$i$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C8659i(final String val$url) {
            this.f28335a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m32801a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28335a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM32801a = m32801a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM32801a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$j */
    public class C8660j implements InterfaceC40499d<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28338a;

        /* renamed from: b */
        public final /* synthetic */ int f28339b;

        /* renamed from: c */
        public final /* synthetic */ String f28340c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26057a f28341d;

        public C8660j(final String val$itemId, final int val$type, final String val$folderId, final InterfaceC26057a val$listener) {
            this.f28338a = val$itemId;
            this.f28339b = val$type;
            this.f28340c = val$folderId;
            this.f28341d = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            ConversationItem conversationItem;
            if (tData != null && tData.getResult() == 1) {
                if (ConversationFolderManager.f28306h == null) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= ConversationFolderManager.f28306h.size()) {
                        conversationItem = null;
                        break;
                    }
                    conversationItem = ConversationFolderManager.f28306h.get(i11);
                    if (this.f28338a.equals(conversationItem.getId()) && this.f28339b == conversationItem.getType()) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (conversationItem == null) {
                    conversationItem = new ConversationItem();
                    conversationItem.setId(this.f28338a);
                    conversationItem.setType(this.f28339b);
                    ConversationFolderManager.f28306h.add(conversationItem);
                }
                conversationItem.setFolderId(this.f28340c);
                conversationItem.setUpdateTime(System.currentTimeMillis());
                ConversationFolderManager.this.f28313c.m4297p(conversationItem);
                ConversationFolderManager.this.m32772h0(conversationItem);
            }
            InterfaceC26057a interfaceC26057a = this.f28341d;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28341d;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$k */
    public class C8661k implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28343a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$k$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C8661k(final String val$url) {
            this.f28343a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m32803a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28343a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM32803a = m32803a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM32803a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$l */
    public class C8662l extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Point f28346a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f28347b;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            InterfaceC26057a interfaceC26057a;
            TData tData = (TData) obj;
            if (tData == null || tData.getResult() != 1) {
                InterfaceC26057a interfaceC26057a2 = this.f28347b;
                if (interfaceC26057a2 != null) {
                    interfaceC26057a2.onPostExecute(obj);
                }
            } else {
                this.f28346a.y++;
            }
            Point point = this.f28346a;
            if (point.x != point.y || (interfaceC26057a = this.f28347b) == null) {
                return;
            }
            interfaceC26057a.onPostExecute(obj);
        }

        public C8662l(final Point val$tempCount, final InterfaceC26057a val$listener) {
            this.f28346a = val$tempCount;
            this.f28347b = val$listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$m */
    public class C8663m implements InterfaceC40499d<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ List f28349a;

        /* renamed from: b */
        public final /* synthetic */ int f28350b;

        /* renamed from: c */
        public final /* synthetic */ String f28351c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26057a f28352d;

        public C8663m(final List val$listItemId, final int val$type, final String val$folderId, final InterfaceC26057a val$listener) {
            this.f28349a = val$listItemId;
            this.f28350b = val$type;
            this.f28351c = val$folderId;
            this.f28352d = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            if (tData != null && tData.getResult() == 1) {
                if (ConversationFolderManager.f28306h == null) {
                    return;
                }
                for (int i11 = 0; i11 < ConversationFolderManager.f28306h.size(); i11++) {
                    ConversationItem conversationItem = ConversationFolderManager.f28306h.get(i11);
                    int size = this.f28349a.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        if (TextUtils.equals((CharSequence) this.f28349a.get(size), conversationItem.getId()) && this.f28350b == conversationItem.getType()) {
                            conversationItem.setFolderId(this.f28351c);
                            conversationItem.setType(this.f28350b);
                            conversationItem.setUpdateTime(System.currentTimeMillis());
                            ConversationFolderManager.this.f28313c.m4297p(conversationItem);
                            this.f28349a.remove(size);
                            ConversationFolderManager.this.m32772h0(conversationItem);
                            break;
                        }
                        size--;
                    }
                }
                for (String str : this.f28349a) {
                    ConversationItem conversationItem2 = new ConversationItem();
                    conversationItem2.setId(str);
                    conversationItem2.setFolderId(this.f28351c);
                    conversationItem2.setType(this.f28350b);
                    conversationItem2.setUpdateTime(System.currentTimeMillis());
                    ConversationFolderManager.f28306h.add(conversationItem2);
                    ConversationFolderManager.this.f28313c.m4297p(conversationItem2);
                    ConversationFolderManager.this.m32772h0(conversationItem2);
                }
            }
            InterfaceC26057a interfaceC26057a = this.f28352d;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28352d;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$n */
    public class C8664n implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28354a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$n$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C8664n(final String val$url) {
            this.f28354a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m32805a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28354a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM32805a = m32805a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM32805a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$o */
    public class C8665o implements InterfaceC40499d<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28357a;

        /* renamed from: b */
        public final /* synthetic */ int f28358b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f28359c;

        public C8665o(final String val$itemId, final int val$type, final InterfaceC26057a val$listener) {
            this.f28357a = val$itemId;
            this.f28358b = val$type;
            this.f28359c = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            if (tData != null && tData.getResult() == 1) {
                if (ConversationFolderManager.f28306h == null) {
                    return;
                }
                for (int i11 = 0; i11 < ConversationFolderManager.f28306h.size(); i11++) {
                    ConversationItem conversationItem = ConversationFolderManager.f28306h.get(i11);
                    if (this.f28357a.equals(conversationItem.getId()) && this.f28358b == conversationItem.getType()) {
                        ConversationFolderManager.this.f28313c.m4298q(this.f28357a, this.f28358b);
                        ConversationFolderManager.f28306h.remove(i11);
                        InterfaceC26057a interfaceC26057a = this.f28359c;
                        if (interfaceC26057a != null) {
                            interfaceC26057a.onPostExecute(tData);
                            return;
                        }
                        return;
                    }
                }
            }
            InterfaceC26057a interfaceC26057a2 = this.f28359c;
            if (interfaceC26057a2 != null) {
                interfaceC26057a2.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28359c;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$p */
    public class C8666p implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f28361a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ConversationFolderManager$p$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C8666p(final String val$url) {
            this.f28361a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m32807a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28361a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM32807a = m32807a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM32807a;
        }
    }

    /* renamed from: a0 */
    public static void m32733a0() {
        f28305g = null;
        f28306h = null;
        f28311m = null;
    }

    /* renamed from: H */
    public ConversationInfo m32747H(List<ConversationInfo> list, boolean removeFromList) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        FolderCache folderCache = new FolderCache();
        folderCache.folder = this.f28315e;
        folderCache.conversionInfoList = new ArrayList<>();
        int i11 = 0;
        while (i11 < list.size()) {
            ConversationInfo conversationInfo = list.get(i11);
            if (m32777m(conversationInfo)) {
                m32773i(folderCache, conversationInfo);
                if (removeFromList) {
                    list.remove(i11);
                    i11--;
                }
            }
            i11++;
        }
        if (folderCache.conversionInfoList.isEmpty()) {
            return null;
        }
        return m32782r(folderCache);
    }

    /* renamed from: L */
    public final void m32751L() {
        m32752M(false);
    }

    /* renamed from: U */
    public void m32760U(final String itemId, final int type) {
        m32758S(itemId, type, false);
    }

    /* renamed from: Y */
    public void m32764Y(final String itemId, final int type) {
        m32758S(itemId, type, true);
    }

    /* renamed from: r */
    public final ConversationInfo m32782r(FolderCache folderCache) {
        return m32783s(folderCache, true);
    }

    /* renamed from: s */
    public final ConversationInfo m32783s(FolderCache folderCache, boolean isLevel1) {
        ConversationInfo conversationInfoM32783s;
        if (folderCache == null) {
            return null;
        }
        if (isLevel1 && !folderCache.folder.isLevel1()) {
            return null;
        }
        long jMax = folderCache.lastMsgTime;
        int unReadCount = folderCache.unReadCount;
        ArrayList<String> arrayList = folderCache.subFolderList;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it = folderCache.subFolderList.iterator();
            while (it.hasNext()) {
                FolderCache folderCacheM32742B = m32742B(it.next());
                if (folderCacheM32742B != null && (conversationInfoM32783s = m32783s(folderCacheM32742B, false)) != null) {
                    folderCache.conversionInfoList.add(conversationInfoM32783s);
                    jMax = Math.max(jMax, conversationInfoM32783s.getLastMsgTime());
                    unReadCount += conversationInfoM32783s.getUnReadCount();
                }
            }
        }
        folderCache.subFolderList = null;
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(folderCache.folder.getId());
        conversationInfo.setType(21);
        conversationInfo.setTitle(folderCache.folder.getName());
        conversationInfo.setLastMsgTime(jMax);
        conversationInfo.setUnReadCount(unReadCount);
        conversationInfo.setTagObj(folderCache);
        conversationInfo.setNoDisturbing(folderCache.folder.getIgnored() == 1);
        return conversationInfo;
    }

    /* renamed from: F */
    public static ConversationFolderManager m32731F(Context mContext) {
        if (f28311m == null) {
            f28311m = new ConversationFolderManager(mContext.getApplicationContext());
        }
        return f28311m;
    }

    /* renamed from: C */
    public List<ConversationInfo> m32743C() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f28314d.size(); i11++) {
            ConversationInfo conversationInfoM32782r = m32782r(this.f28314d.get(i11));
            if (conversationInfoM32782r != null) {
                arrayList.add(conversationInfoM32782r);
            }
        }
        return arrayList;
    }

    /* renamed from: J */
    public final ConversationFolder m32749J() {
        String string = this.f36805a.getString(C8207R.string.system_msg);
        for (int i11 = 0; i11 < f28305g.size(); i11++) {
            ConversationFolder conversationFolder = f28305g.get(i11);
            if (TextUtils.equals(string, conversationFolder.getName())) {
                return conversationFolder;
            }
        }
        return null;
    }

    /* renamed from: M */
    public void m32752M(boolean check) {
        List<ConversationFolder> list = f28305g;
        if (list == null || (check && list.isEmpty())) {
            f28305g = this.f28312b.m4280j();
        }
        List<ConversationItem> list2 = f28306h;
        if (list2 == null || (check && list2.isEmpty())) {
            f28306h = this.f28313c.m4294j();
        }
    }

    /* renamed from: N */
    public final void m32753N() {
        ConversationFolder conversationFolder = new ConversationFolder();
        this.f28315e = conversationFolder;
        conversationFolder.setId(f28309k);
        this.f28315e.setName(this.f36805a.getString(C8207R.string.system_msg));
    }

    /* renamed from: O */
    public void m32754O(final ConversationFolder folder) {
        this.f28312b.m4283p(folder);
        if (f28305g != null) {
            for (int i11 = 0; i11 < f28305g.size(); i11++) {
                if (folder.getId().equals(f28305g.get(i11).getId())) {
                    f28305g.remove(i11);
                    f28305g.add(i11, folder);
                    m32770g0(folder);
                    return;
                }
            }
            f28305g.add(folder);
        }
        m32770g0(folder);
    }

    /* renamed from: P */
    public final boolean m32755P(ConversationItem conversationItem) {
        List<ConversationItem> list = f28306h;
        if (list == null) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ConversationItem conversationItem2 = list.get(i11);
            if (conversationItem.equals(conversationItem2)) {
                return conversationItem2.getIsDelConversation() == 1;
            }
        }
        return false;
    }

    /* renamed from: b0 */
    public final void m32766b0(final List<ConversationFolder> listFolderTemp) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationFolder> it = listFolderTemp.iterator();
        while (it.hasNext()) {
            ConversationFolder next = it.next();
            ArrayList<ConversationItem> mlist = next.getMlist();
            if (mlist != null) {
                arrayList.addAll(mlist);
            }
            next.setMlist(null);
            if (TextUtils.equals(next.getId(), "0")) {
                it.remove();
            }
        }
        if (f28306h == null) {
            return;
        }
        for (int i11 = 0; i11 < f28306h.size(); i11++) {
            ConversationItem conversationItem = f28306h.get(i11);
            if (f28308j.equals(conversationItem.getFolderId()) || f28309k.equals(conversationItem.getFolderId())) {
                arrayList.add(conversationItem);
            }
        }
        f28305g = listFolderTemp;
        C40496a.m164887c().m31224b(new C8656f(arrayList), f28307i).mo31205b(new C8655e());
    }

    /* renamed from: c0 */
    public final void m32767c0(String folderId) {
        if (f28305g != null) {
            for (int i11 = 0; i11 < f28305g.size(); i11++) {
                ConversationFolder conversationFolder = f28305g.get(i11);
                if (folderId.equals(conversationFolder.getId())) {
                    f28305g.remove(i11);
                } else if (folderId.equals(conversationFolder.getPid())) {
                    m32767c0(conversationFolder.getId());
                }
            }
        }
    }

    /* renamed from: g0 */
    public final void m32770g0(final ConversationFolder folder) {
        if (f28306h == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ConversationItem conversationItem : f28306h) {
            if (TextUtils.equals(conversationItem.getFolderId(), folder.getId()) && conversationItem.getType() == 1002) {
                if (folder.getIgnored() == 1) {
                    arrayList.add(conversationItem.getId());
                } else {
                    arrayList2.add(conversationItem.getId());
                }
            }
        }
        C20714f.m81884j(arrayList, true);
        C20714f.m81884j(arrayList2, false);
    }

    /* renamed from: h0 */
    public final void m32772h0(ConversationItem item) {
        if (item == null || TextUtils.isEmpty(item.getFolderId()) || f28305g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationFolder> it = f28305g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ConversationFolder next = it.next();
            if (TextUtils.equals(item.getFolderId(), next.getId())) {
                if (next.getIgnored() == 1 && item.getType() == 1002) {
                    arrayList.add(item.getId());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C20714f.m81884j(arrayList, true);
    }

    /* renamed from: i */
    public final void m32773i(FolderCache folderCache, ConversationInfo conversationInfo) {
        if (folderCache == null || conversationInfo == null) {
            return;
        }
        folderCache.conversionInfoList.add(conversationInfo);
        if (folderCache.lastMsgTime < conversationInfo.getLastMsgTime()) {
            folderCache.lastMsgTime = conversationInfo.getLastMsgTime();
        }
        folderCache.unReadCount += (conversationInfo.isNoDisturbing() || conversationInfo.getShowNum() != 1) ? 0 : C8768q1.m33732N0().m33871d1(conversationInfo);
        if (conversationInfo.getShowNum() == -1) {
            folderCache.redPointStatus = -1;
        } else if (conversationInfo.getShowNum() != 1 && conversationInfo.getUnReadCount() > 0) {
            folderCache.redPointStatus = 1;
        }
        conversationInfo.setTagObj(folderCache.folder);
    }

    /* renamed from: k */
    public void m32775k(final List<String> listItemId, final int type, final String folderId, final InterfaceC26057a listener) {
        if (listItemId == null || listItemId.isEmpty()) {
            return;
        }
        m32751L();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < listItemId.size(); i11++) {
            sb2.append(listItemId.get(i11));
            if (i11 < listItemId.size() - 1) {
                sb2.append(",");
            }
        }
        String strM87270u = C21883s.m87270u(this.f36805a, folderId, sb2.toString(), type);
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().m31224b(new C8664n(strM87270u), f28307i).mo31205b(new C8663m(listItemId, type, folderId, listener));
    }

    /* renamed from: l */
    public void m32776l(final List<ConversationInfo> listConversation, final String folderId, final InterfaceC26057a listener) {
        if (listConversation == null || listConversation.isEmpty()) {
            return;
        }
        m32751L();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (ConversationInfo conversationInfo : listConversation) {
            if (conversationInfo.getType() == 2 || conversationInfo.getType() == 11) {
                arrayList2.add(conversationInfo.getId());
            } else if (conversationInfo.getType() == 1) {
                arrayList.add(conversationInfo.getId());
            } else {
                arrayList3.add(conversationInfo.getId());
            }
        }
        Point point = new Point();
        C8662l c8662l = new C8662l(point, listener);
        if (!arrayList.isEmpty()) {
            m32775k(arrayList, 1001, folderId, c8662l);
            point.x++;
        }
        if (!arrayList2.isEmpty()) {
            m32775k(arrayList2, 1002, folderId, c8662l);
            point.x++;
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        m32775k(arrayList3, 1003, folderId, c8662l);
        point.x++;
    }

    /* renamed from: o */
    public boolean m32779o(ConversationItem item) {
        if (item == null || TextUtils.isEmpty(item.getFolderId()) || f28305g == null) {
            return false;
        }
        return m32780p(item.getFolderId());
    }

    /* renamed from: z */
    public final ConversationItem m32790z(String id2, int type) {
        if (f28306h == null) {
            return null;
        }
        for (int i11 = 0; i11 < f28306h.size(); i11++) {
            ConversationItem conversationItem = f28306h.get(i11);
            if (conversationItem.getId().equals(id2) && conversationItem.getType() == type) {
                return conversationItem;
            }
        }
        return null;
    }

    public ConversationFolderManager(Context mContext) {
        super(mContext);
        this.f28316f = false;
        this.f28312b = C2956i.m4274l(mContext);
        this.f28313c = C2957j.m4288l(mContext);
        this.f28314d = new ArrayList();
        m32753N();
        m32784t();
    }

    /* renamed from: f0 */
    private void m32739f0(final Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            C40496a.m164887c().m31224b(new C8657g(runnable), f28307i).execute();
        }
    }

    /* renamed from: A */
    public final FolderCache m32741A(String msgId, int type) {
        if (!TextUtils.isEmpty(msgId) && f28306h != null) {
            for (int i11 = 0; i11 < f28306h.size(); i11++) {
                ConversationItem conversationItem = f28306h.get(i11);
                if (msgId.equals(conversationItem.getId()) && type == conversationItem.getType()) {
                    return m32742B(conversationItem.getFolderId());
                }
            }
        }
        return null;
    }

    /* renamed from: B */
    public final FolderCache m32742B(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return null;
        }
        for (int i11 = 0; i11 < this.f28314d.size(); i11++) {
            FolderCache folderCache = this.f28314d.get(i11);
            if (folderCache != null && id2.equals(folderCache.folder.getId())) {
                return folderCache;
            }
        }
        return null;
    }

    /* renamed from: D */
    public String m32744D(ConversationInfo conversationInfo) {
        return m32745E(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()));
    }

    /* renamed from: E */
    public final String m32745E(String msgId, int type) {
        if (!TextUtils.isEmpty(msgId) && f28306h != null) {
            for (int i11 = 0; i11 < f28306h.size(); i11++) {
                ConversationItem conversationItem = f28306h.get(i11);
                if (msgId.equals(conversationItem.getId()) && type == conversationItem.getType()) {
                    return conversationItem.getFolderId();
                }
            }
        }
        return null;
    }

    /* renamed from: G */
    public List<ConversationFolder> m32746G(String pid) {
        if (AccountManager.m97946E().m98012c0()) {
            return new ArrayList();
        }
        m32751L();
        ArrayList arrayList = new ArrayList();
        boolean zIsEmpty = TextUtils.isEmpty(pid);
        for (int i11 = 0; i11 < f28305g.size(); i11++) {
            ConversationFolder conversationFolder = f28305g.get(i11);
            if (zIsEmpty) {
                if (conversationFolder.isLevel1()) {
                    conversationFolder.setListSubFolder(m32748I(conversationFolder.getId()));
                    arrayList.add(conversationFolder);
                }
            } else if (TextUtils.equals(pid, conversationFolder.getPid())) {
                conversationFolder.setListSubFolder(m32748I(conversationFolder.getId()));
                arrayList.add(conversationFolder);
            }
        }
        return arrayList;
    }

    /* renamed from: I */
    public ArrayList<String> m32748I(String pid) {
        m32751L();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < f28305g.size(); i11++) {
            ConversationFolder conversationFolder = f28305g.get(i11);
            if (TextUtils.equals(pid, conversationFolder.getPid())) {
                arrayList.add(conversationFolder.getId());
            }
        }
        return arrayList;
    }

    /* renamed from: K */
    public void m32750K() {
        m32751L();
        this.f28314d.clear();
        for (int i11 = 0; i11 < f28305g.size(); i11++) {
            ConversationFolder conversationFolder = f28305g.get(i11);
            if (conversationFolder.isLevel1()) {
                FolderCache folderCache = new FolderCache();
                folderCache.folder = conversationFolder;
                folderCache.conversionInfoList = new ArrayList<>();
                folderCache.lastMsgTime = conversationFolder.getUpdateTime();
                this.f28314d.add(folderCache);
            }
        }
    }

    /* renamed from: Q */
    public void m32756Q() {
        m32751L();
        C40496a.m164887c().m31224b(new C8654d(C21883s.m87034e3(this.f36805a)), f28307i).mo31205b(new C8653c());
    }

    /* renamed from: R */
    public void m32757R(final String itemId, final InterfaceC26057a listener) {
        if (!TextUtils.isEmpty(itemId)) {
            m32751L();
            String strM32745E = m32745E(itemId, 1002);
            if (TextUtils.isEmpty(strM32745E)) {
                return;
            }
            String strM86761L0 = C21883s.m86761L0(strM32745E, itemId, 1002);
            if (listener != null) {
                listener.onPreExecute();
            }
            C40496a.m164887c().m31224b(new C8652b(strM86761L0), f28307i).mo31205b(new C8651a(itemId, listener));
        }
    }

    /* renamed from: S */
    public void m32758S(final String itemId, final int type, boolean moveIn) {
        ConversationItem conversationItem;
        if (TextUtils.isEmpty(itemId)) {
            return;
        }
        m32751L();
        int i11 = 0;
        while (true) {
            if (i11 < f28306h.size()) {
                conversationItem = f28306h.get(i11);
                if (itemId.equals(conversationItem.getId()) && type == conversationItem.getType()) {
                    break;
                } else {
                    i11++;
                }
            } else {
                conversationItem = null;
                break;
            }
        }
        if (conversationItem == null) {
            conversationItem = new ConversationItem();
            conversationItem.setId(itemId);
            conversationItem.setType(type);
            f28306h.add(conversationItem);
        }
        if (moveIn) {
            conversationItem.setFolderId(f28309k);
        } else {
            conversationItem.setFolderId(f28308j);
        }
        conversationItem.setUpdateTime(System.currentTimeMillis());
        this.f28313c.m4297p(conversationItem);
    }

    /* renamed from: T */
    public void m32759T(ConversationInfo conversationInfo) {
        m32760U(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()));
    }

    /* renamed from: V */
    public void m32761V(ConversationInfo conversationInfo, String folderId, InterfaceC26057a listener) {
        m32762W(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()), folderId, listener);
    }

    /* renamed from: W */
    public void m32762W(final String itemId, final int type, final String folderId, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(itemId)) {
            return;
        }
        m32751L();
        if (TextUtils.isEmpty(folderId)) {
            m32774j(itemId, type, "0", listener);
        } else {
            m32774j(itemId, type, folderId, listener);
        }
    }

    /* renamed from: X */
    public void m32763X(ConversationInfo conversationInfo) {
        m32764Y(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()));
    }

    /* renamed from: Z */
    public void m32765Z() {
        m32756Q();
    }

    /* renamed from: d0 */
    public final void m32768d0(String folderIds) {
        if (!TextUtils.isEmpty(folderIds)) {
            if (!folderIds.contains(",")) {
                m32767c0(folderIds);
                return;
            }
            for (String str : folderIds.split(",")) {
                m32767c0(str);
            }
        }
    }

    /* renamed from: e0 */
    public void m32769e0(final String itemId, final int type, final InterfaceC26057a listener) {
        if (!TextUtils.isEmpty(itemId)) {
            m32751L();
            String strM32745E = m32745E(itemId, type);
            if (TextUtils.isEmpty(strM32745E)) {
                return;
            }
            String strM86761L0 = C21883s.m86761L0(strM32745E, itemId, type);
            if (listener != null) {
                listener.onPreExecute();
            }
            C40496a.m164887c().m31224b(new C8666p(strM86761L0), f28307i).mo31205b(new C8665o(itemId, type, listener));
        }
    }

    /* renamed from: h */
    public boolean m32771h(ConversationInfo conversationInfo) {
        FolderCache folderCacheM32741A;
        int typeFromConversionType = ConversationItem.getTypeFromConversionType(conversationInfo.getType());
        if (typeFromConversionType <= 0 || (folderCacheM32741A = m32741A(conversationInfo.getId(), typeFromConversionType)) == null) {
            return false;
        }
        m32773i(folderCacheM32741A, conversationInfo);
        return true;
    }

    /* renamed from: j */
    public final void m32774j(final String itemId, final int type, final String folderId, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(itemId)) {
            return;
        }
        m32751L();
        String strM87270u = C21883s.m87270u(this.f36805a, folderId, itemId, type);
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().m31224b(new C8661k(strM87270u), f28307i).mo31205b(new C8660j(itemId, type, folderId, listener));
    }

    /* renamed from: m */
    public boolean m32777m(ConversationInfo conversationInfo) {
        int typeFromConversionType = ConversationItem.getTypeFromConversionType(conversationInfo.getType());
        if (typeFromConversionType <= 0) {
            return false;
        }
        return m32778n(conversationInfo.getId(), typeFromConversionType);
    }

    /* renamed from: n */
    public final boolean m32778n(String msgId, int type) {
        if (!TextUtils.isEmpty(msgId) && f28306h != null) {
            for (int i11 = 0; i11 < f28306h.size(); i11++) {
                ConversationItem conversationItem = f28306h.get(i11);
                if ((f28309k.equals(conversationItem.getFolderId()) || f28308j.equals(conversationItem.getFolderId())) && msgId.equals(conversationItem.getId()) && (type == conversationItem.getType() || conversationItem.getType() < 999)) {
                    if (!f28309k.equals(conversationItem.getFolderId())) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m32780p(String folderId) {
        List<ConversationFolder> list;
        if (!TextUtils.isEmpty(folderId) && (list = f28305g) != null) {
            Iterator<ConversationFolder> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ConversationFolder next = it.next();
                if (TextUtils.equals(folderId, next.getId())) {
                    if (next.getIgnored() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public boolean m32781q(String id2, int type) {
        return m32780p(m32745E(id2, type));
    }

    /* renamed from: t */
    public final void m32784t() {
        m32751L();
        this.f28313c.m4301t(f28308j);
    }

    /* renamed from: u */
    public void m32785u(ConversationInfo conversationInfo) {
        m32769e0(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()), null);
    }

    /* renamed from: v */
    public void m32786v(final String folderId, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(folderId)) {
            return;
        }
        String strM86746K0 = C21883s.m86746K0(this.f36805a, folderId);
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().m31224b(new C8659i(strM86746K0), f28307i).mo31205b(new C8658h(folderId, listener));
    }

    /* renamed from: w */
    public boolean m32787w(String pid, String folderName) {
        if (TextUtils.isEmpty(folderName)) {
            return true;
        }
        m32751L();
        if (folderName.equals(this.f36805a.getString(C8207R.string.system_msg))) {
            return true;
        }
        for (int i11 = 0; i11 < f28305g.size(); i11++) {
            ConversationFolder conversationFolder = f28305g.get(i11);
            if (folderName.equals(conversationFolder.getName())) {
                if (!conversationFolder.isLevel1()) {
                    if (TextUtils.equals(pid, conversationFolder.getPid())) {
                        return true;
                    }
                } else if (TextUtils.isEmpty(pid) || "0".equals(pid)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: x */
    public List<ConversationFolder> m32788x() {
        m32751L();
        return f28305g;
    }

    /* renamed from: y */
    public final ConversationItem m32789y(ConversationInfo conversationInfo) {
        return m32790z(conversationInfo.getId(), ConversationItem.getTypeFromConversionType(conversationInfo.getType()));
    }
}
