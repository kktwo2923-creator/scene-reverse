package a;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class nr implements kz, n00, Serializable {
    public final kz c;

    public nr(kz kzVar) {
        this.c = kzVar;
    }

    public kz a(Object obj, kz kzVar) {
        xk1.A(kzVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final StackTraceElement c() {
        int i;
        String str;
        p30 p30Var = (p30) getClass().getAnnotation(p30.class);
        String str2 = null;
        if (p30Var == null) {
            return null;
        }
        int v = p30Var.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? p30Var.l()[i] : -1;
        hj1 hj1Var = q30.s;
        hj1 hj1Var2 = q30.r;
        if (hj1Var == null) {
            try {
                hj1 hj1Var3 = new hj1(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                q30.s = hj1Var3;
                hj1Var = hj1Var3;
            } catch (Exception unused2) {
                q30.s = hj1Var2;
                hj1Var = hj1Var2;
            }
        }
        if (hj1Var != hj1Var2) {
            Method method = hj1Var.f212a;
            Object invoke = method != null ? method.invoke(getClass(), new Object[0]) : null;
            if (invoke != null) {
                Method method2 = hj1Var.b;
                Object invoke2 = method2 != null ? method2.invoke(invoke, new Object[0]) : null;
                if (invoke2 != null) {
                    Method method3 = hj1Var.c;
                    Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
                    if (invoke3 instanceof String) {
                        str2 = (String) invoke3;
                    }
                }
            }
        }
        if (str2 == null) {
            str = p30Var.c();
        } else {
            str = str2 + '/' + p30Var.c();
        }
        return new StackTraceElement(str, p30Var.m(), p30Var.f(), i2);
    }

    public abstract Object e(Object obj);

    @Override // a.n00
    public final n00 f() {
        kz kzVar = this.c;
        if (kzVar instanceof n00) {
            return (n00) kzVar;
        }
        return null;
    }

    @Override // a.kz
    public final void j(Object obj) {
        kz kzVar = this;
        while (true) {
            nr nrVar = (nr) kzVar;
            kz kzVar2 = nrVar.c;
            xk1.x(kzVar2);
            try {
                obj = nrVar.e(obj);
                if (obj == m00.c) {
                    return;
                }
            } catch (Throwable th) {
                obj = xk1.R(th);
            }
            nrVar.k();
            if (!(kzVar2 instanceof nr)) {
                kzVar2.j(obj);
                return;
            }
            kzVar = kzVar2;
        }
    }

    public void k() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object c = c();
        if (c == null) {
            c = getClass().getName();
        }
        sb.append(c);
        return sb.toString();
    }
}
