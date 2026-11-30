package a;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class ny0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f426a = new HashMap();
    public static final HashMap b = new HashMap();

    public static void a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            xk1.z(newInstance, "{\n            constructo…tance(`object`)\n        }");
            dl1.y(newInstance);
            throw null;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r8.booleanValue() != false) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(Class cls) {
        Constructor constructor;
        HashMap hashMap = f426a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            int i2 = 0;
            try {
                Package r4 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r4 != null ? r4.getName() : "";
                xk1.z(name, "fullPackage");
                if (name.length() != 0) {
                    xk1.z(canonicalName, "name");
                    canonicalName = canonicalName.substring(name.length() + 1);
                    xk1.z(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                xk1.z(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String concat = am1.t2(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap hashMap2 = b;
            if (constructor != null) {
                hashMap2.put(cls, xk1.D0(constructor));
            } else {
                kw kwVar = kw.c;
                HashMap hashMap3 = kwVar.b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool == null) {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        for (Method method : declaredMethods) {
                            if (((h61) method.getAnnotation(h61.class)) != null) {
                                kwVar.a(cls, declaredMethods);
                                break;
                            }
                        }
                        hashMap3.put(cls, Boolean.FALSE);
                        Class superclass = cls.getSuperclass();
                        if (superclass != null && ky0.class.isAssignableFrom(superclass)) {
                            xk1.z(superclass, "superclass");
                            if (b(superclass) != 1) {
                                Object obj = hashMap2.get(superclass);
                                xk1.x(obj);
                                arrayList = new ArrayList((Collection) obj);
                            }
                        }
                        Class<?>[] interfaces = cls.getInterfaces();
                        xk1.z(interfaces, "klass.interfaces");
                        int length = interfaces.length;
                        while (true) {
                            if (i2 < length) {
                                Class<?> cls2 = interfaces[i2];
                                if (cls2 != null && ky0.class.isAssignableFrom(cls2)) {
                                    xk1.z(cls2, "intrface");
                                    if (b(cls2) == 1) {
                                        break;
                                    }
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Object obj2 = hashMap2.get(cls2);
                                    xk1.x(obj2);
                                    arrayList.addAll((Collection) obj2);
                                }
                                i2++;
                            } else if (arrayList != null) {
                                hashMap2.put(cls, arrayList);
                            }
                        }
                    } catch (NoClassDefFoundError e2) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
                    }
                }
            }
            i = 2;
        }
        hashMap.put(cls, Integer.valueOf(i));
        return i;
    }
}
