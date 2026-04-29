package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import r50.InterfaceC39455d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MenuKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n+ 2 Menu.kt\nandroidx/core/view/MenuKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n83#2:91\n1#3:92\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n*L\n74#1:91\n74#1:92\n*E\n"})
    /* renamed from: androidx.core.view.MenuKt$iterator$1 */
    public static final class C13531 implements Iterator<MenuItem>, InterfaceC39455d {
        final /* synthetic */ Menu $this_iterator;
        private int index;

        public C13531(Menu menu) {
            this.$this_iterator = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @NotNull
        public MenuItem next() {
            Menu menu = this.$this_iterator;
            int i11 = this.index;
            this.index = i11 + 1;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C35487h2 c35487h2;
            Menu menu = this.$this_iterator;
            int i11 = this.index - 1;
            this.index = i11;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                menu.removeItem(item.getItemId());
                c35487h2 = C35487h2.f133515a;
            } else {
                c35487h2 = null;
            }
            if (c35487h2 == null) {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    @NotNull
    public static final InterfaceC36625m<MenuItem> getChildren(@NotNull final Menu menu) {
        return new InterfaceC36625m<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // kotlin.sequences.InterfaceC36625m
            @NotNull
            public Iterator<MenuItem> iterator() {
                return MenuKt.iterator(menu);
            }
        };
    }

    @NotNull
    public static final Iterator<MenuItem> iterator(@NotNull Menu menu) {
        return new C13531(menu);
    }

    public static final boolean contains(@NotNull Menu menu, @NotNull MenuItem menuItem) {
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (C35645f0.m144267g(menu.getItem(i11), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(@NotNull Menu menu, @NotNull InterfaceC39210l<? super MenuItem, C35487h2> interfaceC39210l) {
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39210l.invoke(menu.getItem(i11));
        }
    }

    public static final void forEachIndexed(@NotNull Menu menu, @NotNull InterfaceC39214p<? super Integer, ? super MenuItem, C35487h2> interfaceC39214p) {
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC39214p.invoke(Integer.valueOf(i11), menu.getItem(i11));
        }
    }

    @NotNull
    public static final MenuItem get(@NotNull Menu menu, int i11) {
        return menu.getItem(i11);
    }

    public static final int getSize(@NotNull Menu menu) {
        return menu.size();
    }

    public static final boolean isEmpty(@NotNull Menu menu) {
        if (menu.size() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean isNotEmpty(@NotNull Menu menu) {
        if (menu.size() != 0) {
            return true;
        }
        return false;
    }

    public static final void minusAssign(@NotNull Menu menu, @NotNull MenuItem menuItem) {
        menu.removeItem(menuItem.getItemId());
    }

    public static final void removeItemAt(@NotNull Menu menu, int i11) {
        C35487h2 c35487h2;
        MenuItem item = menu.getItem(i11);
        if (item != null) {
            menu.removeItem(item.getItemId());
            c35487h2 = C35487h2.f133515a;
        } else {
            c35487h2 = null;
        }
        if (c35487h2 != null) {
        } else {
            throw new IndexOutOfBoundsException();
        }
    }
}
