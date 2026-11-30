package a;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1;
import androidx.lifecycle.SavedStateHandleController;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class fg1 extends lu1 implements ku1 {
    public final Application c;
    public final ju1 d;
    public final Bundle e;
    public final fy0 f;
    public final cg1 g;

    public fg1(Application application, eg1 eg1Var, Bundle bundle) {
        ju1 ju1Var;
        xk1.A(eg1Var, "owner");
        this.g = eg1Var.getSavedStateRegistry();
        this.f = eg1Var.getLifecycle();
        this.e = bundle;
        this.c = application;
        if (application != null) {
            if (ju1.t == null) {
                ju1.t = new ju1(application);
            }
            ju1Var = ju1.t;
            xk1.x(ju1Var);
        } else {
            ju1Var = new ju1(null);
        }
        this.d = ju1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hu1 a(Class cls, String str) {
        Object obj;
        Application application;
        fy0 fy0Var = this.f;
        if (fy0Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom || this.c == null) ? gg1.a(cls, gg1.b) : gg1.a(cls, gg1.f185a);
        if (a2 == null) {
            if (this.c != null) {
                return this.d.b(cls);
            }
            if (mz.r == null) {
                mz.r = new mz();
            }
            mz mzVar = mz.r;
            xk1.x(mzVar);
            return mzVar.b(cls);
        }
        cg1 cg1Var = this.g;
        xk1.x(cg1Var);
        Bundle bundle = this.e;
        Bundle a3 = cg1Var.a(str);
        Class[] clsArr = uf1.f;
        uf1 c = fc0.c(a3, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, c);
        savedStateHandleController.b(fy0Var, cg1Var);
        ey0 ey0Var = ((androidx.lifecycle.a) fy0Var).d;
        if (ey0Var == ey0.d || ey0Var.compareTo(ey0.f) >= 0) {
            cg1Var.d();
        } else {
            fy0Var.a(new LegacySavedStateHandleController$tryToAddRecreator$1(fy0Var, cg1Var));
        }
        hu1 b = (!isAssignableFrom || (application = this.c) == null) ? gg1.b(cls, a2, c) : gg1.b(cls, a2, application, c);
        synchronized (b.f222a) {
            try {
                obj = b.f222a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    b.f222a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != 0) {
            savedStateHandleController = obj;
        }
        if (b.c) {
            hu1.a(savedStateHandleController);
        }
        return b;
    }

    @Override // a.ku1
    public final hu1 b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // a.ku1
    public final hu1 d(Class cls, q41 q41Var) {
        mz mzVar = mz.k;
        LinkedHashMap linkedHashMap = q41Var.f170a;
        String str = (String) linkedHashMap.get(mzVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(xk1.u) == null || linkedHashMap.get(xk1.v) == null) {
            if (this.f != null) {
                return a(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(mz.j);
        boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom || application == null) ? gg1.a(cls, gg1.b) : gg1.a(cls, gg1.f185a);
        return a2 == null ? this.d.d(cls, q41Var) : (!isAssignableFrom || application == null) ? gg1.b(cls, a2, xk1.S(q41Var)) : gg1.b(cls, a2, application, xk1.S(q41Var));
    }
}
