package p312p5;

import a5.b;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC5049g;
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
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p342s4.C7179a;
import p363u5.AbstractC7384m;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: p5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6615c {

    /* renamed from: b */
    public static final C6615c f19993b = new C6615c();

    /* renamed from: a */
    public final Map<String, InterfaceC7902p<?>> f19994a = new HashMap(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p5.c$a */
    public class a implements InterfaceC5049g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f19995a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7384m f19996b;

        /* renamed from: c */
        public final /* synthetic */ File f19997c;

        public a(final String val$url, final AbstractC7384m val$message, final File val$dst) {
            this.f19995a = val$url;
            this.f19996b = val$message;
            this.f19997c = val$dst;
        }

        @Override // com.bumptech.glide.request.InterfaceC5049g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo15078a(File resource, Object model, InterfaceC7902p<File> target, DataSource dataSource, boolean isFirstResource) {
            C6615c.this.f19994a.remove(this.f19995a);
            if (resource != null && resource.isFile() && resource.exists()) {
                C6615c.this.m21758f(resource, this.f19997c, this.f19996b, this.f19995a);
                return false;
            }
            C6615c.m21754i(this.f19996b, this.f19995a);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5049g
        /* renamed from: c */
        public boolean mo15079c(@Nullable GlideException e10, Object model, InterfaceC7902p<File> target, boolean isFirstResource) {
            C6615c.this.f19994a.remove(this.f19995a);
            C6615c.m21754i(this.f19996b, this.f19995a);
            return false;
        }
    }

    /* renamed from: h */
    public static C6615c m21753h() {
        return f19993b;
    }

    /* renamed from: i */
    public static void m21754i(AbstractC7384m message, String url) {
        if (message instanceof ImageGalleryMessage) {
            for (AiAgentImage aiAgentImage : ((ImageGalleryMessage) message).m16186x0()) {
                if (TextUtils.equals(aiAgentImage.getUrl(), url)) {
                    aiAgentImage.setState(-3);
                }
            }
        }
        MessageSetting messageSetting = new MessageSetting(true);
        messageSetting.m16095i(false);
        MessageCenter.m16064q().m16069E(message, messageSetting);
    }

    /* renamed from: e */
    public void m21757e(Context context) {
        if (this.f19994a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f19994a.keySet().iterator();
        while (it.hasNext()) {
            m21756d(context, it.next());
        }
        this.f19994a.clear();
    }

    /* renamed from: f */
    public void m21758f(final File src, final File dst, final AbstractC7384m message, final String url) {
        C6610a.m21747c(new InterfaceC6612c() { // from class: p5.a
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C6615c.m21750a(src, dst);
            }
        }).execute().observeForever(new Observer() { // from class: p5.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C6615c.m21751b(message, url, (AiCallData) obj);
            }
        });
    }

    /* renamed from: g */
    public void m21759g(AbstractC7384m message, String url, File dst) {
        if (this.f19994a.get(url) != null || message == null) {
            return;
        }
        this.f19994a.put(url, ComponentCallbacks2C4877c.m14084E(b.f().g()).m14292A().m14280o1(new a(url, message, dst)).load(url).m14248A1());
    }

    /* renamed from: a */
    public static /* synthetic */ Size m21750a(File file, File file2) throws Exception {
        C7179a.m24068d(file, file2);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file2.getAbsolutePath(), options);
        return new Size(options.outWidth, options.outHeight);
    }

    /* renamed from: b */
    public static /* synthetic */ void m21751b(AbstractC7384m abstractC7384m, String str, AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            m21755j(abstractC7384m, str, (Size) aiCallData.getData());
        }
    }

    /* renamed from: j */
    public static void m21755j(AbstractC7384m message, String url, Size size) {
        MessageExtra messageExtraM24698i;
        List<MessageImageInfo> imageInfos;
        if (message.m24698i() == null) {
            messageExtraM24698i = new MessageExtra();
        } else {
            messageExtraM24698i = message.m24698i();
        }
        message.m24679X(messageExtraM24698i);
        if (messageExtraM24698i.getImageInfos() == null) {
            imageInfos = new ArrayList<>();
        } else {
            imageInfos = messageExtraM24698i.getImageInfos();
        }
        messageExtraM24698i.setImageInfos(imageInfos);
        MessageImageInfo messageImageInfo = new MessageImageInfo();
        messageImageInfo.setWidth(size.getWidth());
        messageImageInfo.setHeight(size.getHeight());
        messageImageInfo.setUri(url);
        if (!imageInfos.contains(messageImageInfo)) {
            imageInfos.add(messageImageInfo);
            MessageCenter.m16064q().m16069E(message, new MessageSetting(true));
        }
    }

    /* renamed from: d */
    public void m21756d(Context context, String uri) {
        InterfaceC7902p<?> interfaceC7902pRemove;
        if (!TextUtils.isEmpty(uri) && (interfaceC7902pRemove = this.f19994a.remove(uri)) != null) {
            ComponentCallbacks2C4877c.m14084E(context.getApplicationContext()).m14327y(interfaceC7902pRemove);
        }
    }
}
