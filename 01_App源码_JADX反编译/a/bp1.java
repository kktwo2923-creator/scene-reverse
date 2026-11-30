package a;

/* loaded from: classes.dex */
public abstract class bp1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f54a = new ThreadLocal();

    public static me0 a() {
        ThreadLocal threadLocal = f54a;
        me0 me0Var = (me0) threadLocal.get();
        if (me0Var != null) {
            return me0Var;
        }
        zs zsVar = new zs(Thread.currentThread());
        threadLocal.set(zsVar);
        return zsVar;
    }
}
