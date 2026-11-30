package a;

/* loaded from: classes.dex */
public final class t80 {

    /* renamed from: a, reason: collision with root package name */
    public final String f575a;
    public final Runnable b;
    public final boolean c;

    public /* synthetic */ t80(String str, Runnable runnable, int i) {
        this(str, (i & 2) != 0 ? null : runnable, (i & 4) != 0);
    }

    public t80(String str, Runnable runnable, boolean z) {
        this.f575a = str;
        this.b = runnable;
        this.c = z;
    }
}
