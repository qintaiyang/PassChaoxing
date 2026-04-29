package p851p5;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p006a5.C0092b;
import p1144z3.InterfaceC41863p;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p941s4.C39979a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: p5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38914c {

    /* renamed from: b */
    public static final C38914c f141900b = new C38914c();

    /* renamed from: a */
    public final Map<String, InterfaceC41863p<?>> f141901a = new HashMap(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p5.c$a */
    public class a implements InterfaceC5575g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f141902a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40454m f141903b;

        /* renamed from: c */
        public final /* synthetic */ File f141904c;

        public a(final String val$url, final AbstractC40454m val$message, final File val$dst) {
            this.f141902a = val$url;
            this.f141903b = val$message;
            this.f141904c = val$dst;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File resource, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            C38914c.this.f141901a.remove(this.f141902a);
            if (resource != null && resource.isFile() && resource.exists()) {
                C38914c.this.m158865f(resource, this.f141904c, this.f141903b, this.f141902a);
                return false;
            }
            C38914c.m158861i(this.f141903b, this.f141902a);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            C38914c.this.f141901a.remove(this.f141902a);
            C38914c.m158861i(this.f141903b, this.f141902a);
            return false;
        }
    }

    /* renamed from: h */
    public static C38914c m158860h() {
        return f141900b;
    }

    /* renamed from: i */
    public static void m158861i(AbstractC40454m message, String url) {
        if (message instanceof ImageGalleryMessage) {
            for (AiAgentImage aiAgentImage : ((ImageGalleryMessage) message).m19446x0()) {
                if (TextUtils.equals(aiAgentImage.getUrl(), url)) {
                    aiAgentImage.setState(-3);
                }
            }
        }
        MessageSetting messageSetting = new MessageSetting(true);
        messageSetting.m19355i(false);
        MessageCenter.m19324q().m19329E(message, messageSetting);
    }

    /* renamed from: e */
    public void m158864e(Context context) {
        if (this.f141901a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f141901a.keySet().iterator();
        while (it.hasNext()) {
            m158863d(context, it.next());
        }
        this.f141901a.clear();
    }

    /* renamed from: f */
    public void m158865f(final File src, final File dst, final AbstractC40454m message, final String url) {
        C38902a.m158854c(new InterfaceC38904c() { // from class: p5.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C38914c.m158857a(src, dst);
            }
        }).execute().observeForever(new Observer() { // from class: p5.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C38914c.m158858b(message, url, (AiCallData) obj);
            }
        });
    }

    /* renamed from: g */
    public void m158866g(AbstractC40454m message, String url, File dst) {
        if (this.f141901a.get(url) != null || message == null) {
            return;
        }
        this.f141901a.put(url, ComponentCallbacks2C5403c.m17354E(C0092b.m378f().m385g()).mo17562A().mo17550o1(new a(url, message, dst)).load(url).m17518A1());
    }

    /* renamed from: a */
    public static /* synthetic */ Size m158857a(File file, File file2) throws Exception {
        C39979a.m162580d(file, file2);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file2.getAbsolutePath(), options);
        return new Size(options.outWidth, options.outHeight);
    }

    /* renamed from: b */
    public static /* synthetic */ void m158858b(AbstractC40454m abstractC40454m, String str, AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            m158862j(abstractC40454m, str, (Size) aiCallData.getData());
        }
    }

    /* renamed from: j */
    public static void m158862j(AbstractC40454m message, String url, Size size) {
        MessageExtra messageExtraM164476i;
        List<MessageImageInfo> imageInfos;
        if (message.m164476i() == null) {
            messageExtraM164476i = new MessageExtra();
        } else {
            messageExtraM164476i = message.m164476i();
        }
        message.m164457X(messageExtraM164476i);
        if (messageExtraM164476i.getImageInfos() == null) {
            imageInfos = new ArrayList<>();
        } else {
            imageInfos = messageExtraM164476i.getImageInfos();
        }
        messageExtraM164476i.setImageInfos(imageInfos);
        MessageImageInfo messageImageInfo = new MessageImageInfo();
        messageImageInfo.setWidth(size.getWidth());
        messageImageInfo.setHeight(size.getHeight());
        messageImageInfo.setUri(url);
        if (!imageInfos.contains(messageImageInfo)) {
            imageInfos.add(messageImageInfo);
            MessageCenter.m19324q().m19329E(message, new MessageSetting(true));
        }
    }

    /* renamed from: d */
    public void m158863d(Context context, String uri) {
        InterfaceC41863p<?> interfaceC41863pRemove;
        if (!TextUtils.isEmpty(uri) && (interfaceC41863pRemove = this.f141901a.remove(uri)) != null) {
            ComponentCallbacks2C5403c.m17354E(context.getApplicationContext()).m17597y(interfaceC41863pRemove);
        }
    }
}
