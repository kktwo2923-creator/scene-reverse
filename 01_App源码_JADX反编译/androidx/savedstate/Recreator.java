package androidx.savedstate;

import a.ag1;
import a.cg1;
import a.dl1;
import a.dy0;
import a.eg1;
import a.hu1;
import a.jy0;
import a.ly0;
import a.mu1;
import a.nu1;
import a.xk1;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class Recreator implements jy0 {
    public final eg1 c;

    public Recreator(eg1 eg1Var) {
        xk1.A(eg1Var, "owner");
        this.c = eg1Var;
    }

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var != dy0.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        ly0Var.getLifecycle().b(this);
        eg1 eg1Var = this.c;
        Bundle a2 = eg1Var.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (a2 == null) {
            return;
        }
        ArrayList<String> stringArrayList = a2.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> asSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(ag1.class);
                xk1.z(asSubclass, "{\n                Class.…class.java)\n            }");
                try {
                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object newInstance = declaredConstructor.newInstance(new Object[0]);
                        xk1.z(newInstance, "{\n                constr…wInstance()\n            }");
                        if (!(eg1Var instanceof nu1)) {
                            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                        }
                        mu1 viewModelStore = ((nu1) eg1Var).getViewModelStore();
                        cg1 savedStateRegistry = eg1Var.getSavedStateRegistry();
                        viewModelStore.getClass();
                        LinkedHashMap linkedHashMap = viewModelStore.f388a;
                        Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            xk1.A(str2, "key");
                            hu1 hu1Var = (hu1) linkedHashMap.get(str2);
                            xk1.x(hu1Var);
                            xk1.j(hu1Var, savedStateRegistry, eg1Var.getLifecycle());
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            savedStateRegistry.d();
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(dl1.h("Failed to instantiate ", str), e);
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(dl1.i("Class ", str, " wasn't found"), e3);
            }
        }
    }
}
