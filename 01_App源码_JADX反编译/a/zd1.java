package a;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class zd1 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public String f765a;
    public int b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new yd1(runnable, this.f765a, this.b);
    }
}
