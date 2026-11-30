package a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class q40 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f479a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f479a.getAndIncrement());
        return thread;
    }
}
