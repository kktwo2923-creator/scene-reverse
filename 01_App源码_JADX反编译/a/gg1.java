package a;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class gg1 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f185a = xk1.E0(Application.class, uf1.class);
    public static final List b = xk1.D0(uf1.class);

    public static final Constructor a(Class cls, List list) {
        xk1.A(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        xk1.z(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            xk1.z(parameterTypes, "constructor.parameterTypes");
            List n2 = sq.n2(parameterTypes);
            if (xk1.g(list, n2)) {
                return constructor;
            }
            if (list.size() == n2.size() && n2.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final hu1 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (hu1) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
