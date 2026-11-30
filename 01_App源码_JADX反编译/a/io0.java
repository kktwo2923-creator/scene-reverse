package a;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class io0 {
    public static final sk1 b = new sk1();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oo0 f252a;

    public io0(oo0 oo0Var) {
        this.f252a = oo0Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        sk1 sk1Var = b;
        sk1 sk1Var2 = (sk1) sk1Var.getOrDefault(classLoader, null);
        if (sk1Var2 == null) {
            sk1Var2 = new sk1();
            sk1Var.put(classLoader, sk1Var2);
        }
        Class cls = (Class) sk1Var2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        sk1Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final tm0 a(String str) {
        Context context = this.f252a.q.W;
        Object obj = tm0.V;
        try {
            return (tm0) c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IllegalAccessException e) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new sm0(dl1.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
