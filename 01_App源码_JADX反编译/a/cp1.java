package a;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class cp1 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(cp1.class, "_size");
    private volatile int _size;

    /* renamed from: a, reason: collision with root package name */
    public je0[] f82a;

    public final void a(je0 je0Var) {
        je0Var.d((ke0) this);
        je0[] je0VarArr = this.f82a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (je0VarArr == null) {
            je0VarArr = new je0[4];
            this.f82a = je0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= je0VarArr.length) {
            Object[] copyOf = Arrays.copyOf(je0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            xk1.z(copyOf, "copyOf(this, newSize)");
            je0VarArr = (je0[]) copyOf;
            this.f82a = je0VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        je0VarArr[i] = je0Var;
        je0Var.d = i;
        c(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final je0 b(int i) {
        Object[] objArr = this.f82a;
        xk1.x(objArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i2 = (i - 1) / 2;
            if (i > 0) {
                je0 je0Var = objArr[i];
                xk1.x(je0Var);
                Object obj = objArr[i2];
                xk1.x(obj);
                if (je0Var.compareTo(obj) < 0) {
                    d(i, i2);
                    c(i2);
                }
            }
            while (true) {
                int i3 = i * 2;
                int i4 = i3 + 1;
                if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f82a;
                xk1.x(objArr2);
                int i5 = i3 + 2;
                if (i5 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i5];
                    xk1.x(comparable);
                    Object obj2 = objArr2[i4];
                    xk1.x(obj2);
                }
                i5 = i4;
                Comparable comparable2 = objArr2[i];
                xk1.x(comparable2);
                Comparable comparable3 = objArr2[i5];
                xk1.x(comparable3);
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                d(i, i5);
                i = i5;
            }
        }
        je0 je0Var2 = objArr[atomicIntegerFieldUpdater.get(this)];
        xk1.x(je0Var2);
        je0Var2.d(null);
        je0Var2.d = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return je0Var2;
    }

    public final void c(int i) {
        while (i > 0) {
            je0[] je0VarArr = this.f82a;
            xk1.x(je0VarArr);
            int i2 = (i - 1) / 2;
            je0 je0Var = je0VarArr[i2];
            xk1.x(je0Var);
            je0 je0Var2 = je0VarArr[i];
            xk1.x(je0Var2);
            if (je0Var.compareTo(je0Var2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        je0[] je0VarArr = this.f82a;
        xk1.x(je0VarArr);
        je0 je0Var = je0VarArr[i2];
        xk1.x(je0Var);
        je0 je0Var2 = je0VarArr[i];
        xk1.x(je0Var2);
        je0VarArr[i] = je0Var;
        je0VarArr[i2] = je0Var2;
        je0Var.d = i;
        je0Var2.d = i2;
    }
}
