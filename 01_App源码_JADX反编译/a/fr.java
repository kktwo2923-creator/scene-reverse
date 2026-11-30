package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class fr {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(fr.class, "notCompletedCount");

    /* renamed from: a, reason: collision with root package name */
    public final s40[] f161a;
    private volatile int notCompletedCount;

    public fr(s40[] s40VarArr) {
        this.f161a = s40VarArr;
        this.notCompletedCount = s40VarArr.length;
    }
}
