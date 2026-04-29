package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DeferrableSurfaces {
    @NonNull
    public static InterfaceFutureC40583a<List<Surface>> surfaceListWithTimeout(@NonNull Collection<DeferrableSurface> collection, final boolean z11, final long j11, @NonNull final Executor executor, @NonNull final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Futures.nonCancellationPropagating(it.next().getSurface()));
        }
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.q
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return DeferrableSurfaces.m1273a(arrayList, scheduledExecutorService, executor, j11, z11, completer);
            }
        });
    }

    private DeferrableSurfaces() {
    }

    /* renamed from: a */
    public static /* synthetic */ Object m1273a(List list, ScheduledExecutorService scheduledExecutorService, final Executor executor, final long j11, final boolean z11, final CallbackToFutureAdapter.Completer completer) {
        final InterfaceFutureC40583a interfaceFutureC40583aSuccessfulAsList = Futures.successfulAsList(list);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.s
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        DeferrableSurfaces.m1275c(interfaceFutureC40583a, completer, j);
                    }
                });
            }
        }, j11, TimeUnit.MILLISECONDS);
        completer.addCancellationListener(new Runnable() { // from class: androidx.camera.core.impl.t
            @Override // java.lang.Runnable
            public final void run() {
                interfaceFutureC40583aSuccessfulAsList.cancel(true);
            }
        }, executor);
        Futures.addCallback(interfaceFutureC40583aSuccessfulAsList, new FutureCallback<List<Surface>>() { // from class: androidx.camera.core.impl.DeferrableSurfaces.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(@NonNull Throwable th2) {
                completer.set(Collections.unmodifiableList(Collections.EMPTY_LIST));
                scheduledFutureSchedule.cancel(true);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(@Nullable List<Surface> list2) {
                ArrayList arrayList = new ArrayList(list2);
                if (z11) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                completer.set(arrayList);
                scheduledFutureSchedule.cancel(true);
            }
        }, executor);
        return "surfaceList";
    }

    /* renamed from: c */
    public static /* synthetic */ void m1275c(InterfaceFutureC40583a interfaceFutureC40583a, CallbackToFutureAdapter.Completer completer, long j11) {
        if (!interfaceFutureC40583a.isDone()) {
            completer.setException(new TimeoutException("Cannot complete surfaceList within " + j11));
            interfaceFutureC40583a.cancel(true);
        }
    }

    public static void decrementAll(@NonNull List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().decrementUseCount();
        }
    }

    public static void incrementAll(@NonNull List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (!list.isEmpty()) {
            int i11 = 0;
            do {
                try {
                    list.get(i11).incrementUseCount();
                    i11++;
                } catch (DeferrableSurface.SurfaceClosedException e11) {
                    for (int i12 = i11 - 1; i12 >= 0; i12--) {
                        list.get(i12).decrementUseCount();
                    }
                    throw e11;
                }
            } while (i11 < list.size());
        }
    }

    public static boolean tryIncrementAll(@NonNull List<DeferrableSurface> list) {
        try {
            incrementAll(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}
