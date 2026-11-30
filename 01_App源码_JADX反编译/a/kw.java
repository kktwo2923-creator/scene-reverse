package a;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class kw {
    public static final kw c = new kw();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f332a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, jw jwVar, dy0 dy0Var, Class cls) {
        dy0 dy0Var2 = (dy0) hashMap.get(jwVar);
        if (dy0Var2 == null || dy0Var == dy0Var2) {
            if (dy0Var2 == null) {
                hashMap.put(jwVar, dy0Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + jwVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + dy0Var2 + ", new value " + dy0Var);
    }

    public final iw a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f332a;
        if (superclass != null) {
            iw iwVar = (iw) hashMap2.get(superclass);
            if (iwVar == null) {
                iwVar = a(superclass, null);
            }
            hashMap.putAll(iwVar.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            iw iwVar2 = (iw) hashMap2.get(cls2);
            if (iwVar2 == null) {
                iwVar2 = a(cls2, null);
            }
            for (Map.Entry entry : iwVar2.b.entrySet()) {
                b(hashMap, (jw) entry.getKey(), (dy0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            h61 h61Var = (h61) method.getAnnotation(h61.class);
            if (h61Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ly0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                dy0 value = h61Var.value();
                if (parameterTypes.length > 1) {
                    if (!dy0.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != dy0.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(hashMap, new jw(i, method), value, cls);
                z = true;
            }
        }
        iw iwVar3 = new iw(hashMap);
        hashMap2.put(cls, iwVar3);
        this.b.put(cls, Boolean.valueOf(z));
        return iwVar3;
    }
}
