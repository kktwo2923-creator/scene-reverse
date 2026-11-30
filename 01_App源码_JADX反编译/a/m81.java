package a;

/* loaded from: classes.dex */
public abstract class m81 {

    /* renamed from: a, reason: collision with root package name */
    public static final l81 f369a;

    static {
        l81 l81Var;
        try {
            Object newInstance = gw0.class.newInstance();
            xk1.z(newInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    l81Var = (l81) newInstance;
                } catch (ClassCastException e) {
                    ClassLoader classLoader = newInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = l81.class.getClassLoader();
                    if (xk1.g(classLoader, classLoader2)) {
                        throw e;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
                }
            } catch (ClassNotFoundException unused) {
                Object newInstance2 = ew0.class.newInstance();
                xk1.z(newInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    try {
                        l81Var = (l81) newInstance2;
                    } catch (ClassNotFoundException unused2) {
                        l81Var = new l81();
                    }
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = newInstance2.getClass().getClassLoader();
                    ClassLoader classLoader4 = l81.class.getClassLoader();
                    if (xk1.g(classLoader3, classLoader4)) {
                        throw e2;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e2);
                }
            }
        } catch (ClassNotFoundException unused3) {
            Object newInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
            xk1.z(newInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    l81Var = (l81) newInstance3;
                } catch (ClassNotFoundException unused4) {
                    Object newInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    xk1.z(newInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                    try {
                        l81Var = (l81) newInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = newInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = l81.class.getClassLoader();
                        if (xk1.g(classLoader5, classLoader6)) {
                            throw e3;
                        }
                        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e3);
                    }
                }
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = newInstance3.getClass().getClassLoader();
                ClassLoader classLoader8 = l81.class.getClassLoader();
                if (xk1.g(classLoader7, classLoader8)) {
                    throw e4;
                }
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e4);
            }
        }
        f369a = l81Var;
    }
}
