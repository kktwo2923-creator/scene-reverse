package a;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class k81 {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f306a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        xk1.z(methods, "throwableMethods");
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (xk1.g(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                xk1.z(parameterTypes, "it.parameterTypes");
                if (xk1.g(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        f306a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !xk1.g(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
