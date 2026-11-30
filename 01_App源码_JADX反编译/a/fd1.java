package a;

/* loaded from: classes.dex */
public abstract class fd1 {

    /* renamed from: a, reason: collision with root package name */
    public static final gd1 f150a;

    static {
        gd1 gd1Var = null;
        try {
            gd1Var = (gd1) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (gd1Var == null) {
            gd1Var = new gd1();
        }
        f150a = gd1Var;
    }
}
