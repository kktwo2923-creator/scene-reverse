package a;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ds1 extends es1 {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f115a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public final int k;
    public String l;

    public ds1() {
        this.f115a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.l = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ds1(ds1 ds1Var, nq nqVar) {
        bs1 bs1Var;
        this.f115a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.l = null;
        this.c = ds1Var.c;
        this.d = ds1Var.d;
        this.e = ds1Var.e;
        this.f = ds1Var.f;
        this.g = ds1Var.g;
        this.h = ds1Var.h;
        this.i = ds1Var.i;
        String str = ds1Var.l;
        this.l = str;
        this.k = ds1Var.k;
        if (str != null) {
            nqVar.put(str, this);
        }
        matrix.set(ds1Var.j);
        ArrayList arrayList = ds1Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ds1) {
                this.b.add(new ds1((ds1) obj, nqVar));
            } else {
                if (obj instanceof cs1) {
                    cs1 cs1Var = (cs1) obj;
                    cs1 cs1Var2 = new cs1(cs1Var);
                    cs1Var2.f = 0.0f;
                    cs1Var2.h = 1.0f;
                    cs1Var2.i = 1.0f;
                    cs1Var2.j = 0.0f;
                    cs1Var2.k = 1.0f;
                    cs1Var2.l = 0.0f;
                    cs1Var2.m = Paint.Cap.BUTT;
                    cs1Var2.n = Paint.Join.MITER;
                    cs1Var2.o = 4.0f;
                    cs1Var2.e = cs1Var.e;
                    cs1Var2.f = cs1Var.f;
                    cs1Var2.h = cs1Var.h;
                    cs1Var2.g = cs1Var.g;
                    cs1Var2.c = cs1Var.c;
                    cs1Var2.i = cs1Var.i;
                    cs1Var2.j = cs1Var.j;
                    cs1Var2.k = cs1Var.k;
                    cs1Var2.l = cs1Var.l;
                    cs1Var2.m = cs1Var.m;
                    cs1Var2.n = cs1Var.n;
                    cs1Var2.o = cs1Var.o;
                    bs1Var = cs1Var2;
                } else {
                    if (!(obj instanceof bs1)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    bs1Var = new bs1((bs1) obj);
                }
                this.b.add(bs1Var);
                Object obj2 = bs1Var.b;
                if (obj2 != null) {
                    nqVar.put(obj2, bs1Var);
                }
            }
        }
    }

    @Override // a.es1
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((es1) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // a.es1
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((es1) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.l;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }
}
