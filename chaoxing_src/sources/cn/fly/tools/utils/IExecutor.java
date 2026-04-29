package cn.fly.tools.utils;

import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.utils.ExecutorDispatcher;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IExecutor extends EverythingKeeper {
    <T extends ExecutorDispatcher.SafeRunnable> void executeDelayed(T t11, long j11);

    <T extends ExecutorDispatcher.SafeRunnable> void executeDuctile(T t11);

    <T extends ExecutorDispatcher.SafeRunnable> void executeImmediately(T t11);

    <T extends ExecutorDispatcher.SafeRunnable> void executeSerial(T t11);
}
