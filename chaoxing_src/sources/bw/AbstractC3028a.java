package bw;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC3028a {

    /* renamed from: a */
    public Map<String, AbstractC3028a> f3307a = new HashMap();

    /* renamed from: b */
    public Map<String, File> f3308b = new HashMap();

    /* renamed from: d */
    public abstract List<File> mo4685d();

    /* renamed from: g */
    public abstract void mo4688g(Context context);

    /* renamed from: h */
    public abstract void mo4689h();

    /* renamed from: i */
    public abstract void mo4690i();

    /* renamed from: a */
    public void m4682a(String type, File directory) {
        if (directory == null) {
            return;
        }
        if (this.f3308b == null) {
            this.f3308b = new HashMap();
        }
        if (this.f3308b.containsKey(type)) {
            return;
        }
        this.f3308b.put(type, directory);
        if (directory.isDirectory()) {
            return;
        }
        directory.mkdirs();
    }

    /* renamed from: b */
    public void m4683b(String name, AbstractC3028a resourceManager) {
        if (this.f3307a == null) {
            this.f3307a = new HashMap();
        }
        if (this.f3307a.containsKey(name)) {
            return;
        }
        this.f3307a.put(name, resourceManager);
    }

    /* renamed from: c */
    public Map<String, AbstractC3028a> m4684c() {
        return this.f3307a;
    }

    /* renamed from: e */
    public File m4686e(String type) {
        Map<String, File> map;
        if (type == null || (map = this.f3308b) == null) {
            return null;
        }
        return map.get(type);
    }

    /* renamed from: f */
    public AbstractC3028a m4687f(String name) {
        Map<String, AbstractC3028a> map = this.f3307a;
        if (map == null) {
            return null;
        }
        return map.get(name);
    }
}
