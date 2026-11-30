package a;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class ju1 extends mz {
    public static ju1 t;
    public final Application s;

    public ju1(Application application) {
        this.s = application;
    }

    @Override // a.mz, a.ku1
    public final hu1 b(Class cls) {
        Application application = this.s;
        if (application != null) {
            return b0(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final hu1 b0(Class cls, Application application) {
        if (!cm.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        try {
            hu1 hu1Var = (hu1) cls.getConstructor(Application.class).newInstance(application);
            xk1.z(hu1Var, "{\n                try {\n…          }\n            }");
            return hu1Var;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // a.ku1
    public final hu1 d(Class cls, q41 q41Var) {
        if (this.s != null) {
            return b(cls);
        }
        Application application = (Application) q41Var.f170a.get(mz.j);
        if (application != null) {
            return b0(cls, application);
        }
        if (cm.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.b(cls);
    }
}
