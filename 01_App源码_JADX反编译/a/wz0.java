package a;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class wz0 implements View.OnTouchListener {
    public static final int t = ViewConfiguration.getTapTimeout();
    public final zq c;
    public final AccelerateInterpolator d;
    public final View e;
    public nx f;
    public final float[] g;
    public final float[] h;
    public final int i;
    public final int j;
    public final float[] k;
    public final float[] l;
    public final float[] m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final ListView s;

    public wz0(ListView listView) {
        zq zqVar = new zq();
        zqVar.e = Long.MIN_VALUE;
        zqVar.g = -1L;
        zqVar.f = 0L;
        this.c = zqVar;
        this.d = new AccelerateInterpolator();
        this.g = new float[]{0.0f, 0.0f};
        this.h = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = new float[]{0.0f, 0.0f};
        this.l = new float[]{0.0f, 0.0f};
        this.m = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.e = listView;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.m;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.l;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        this.i = 1;
        float[] fArr3 = this.h;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.g;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.k;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.j = t;
        zqVar.f775a = 500;
        zqVar.b = 500;
        this.s = listView;
    }

    public static float b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f, float f2, float f3, int i) {
        float f4;
        float interpolation;
        float b = b(this.g[i] * f2, 0.0f, this.h[i]);
        float c = c(f2 - f, b) - c(f, b);
        AccelerateInterpolator accelerateInterpolator = this.d;
        if (c < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c);
        } else {
            if (c <= 0.0f) {
                f4 = 0.0f;
                if (f4 != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.k[i];
                float f6 = this.l[i];
                float f7 = this.m[i];
                float f8 = f5 * f3;
                return f4 > 0.0f ? b(f4 * f8, f6, f7) : -b((-f4) * f8, f6, f7);
            }
            interpolation = accelerateInterpolator.getInterpolation(c);
        }
        f4 = b(interpolation, -1.0f, 1.0f);
        if (f4 != 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.i;
        if (i == 0 || i == 1) {
            if (f < f2) {
                return f >= 0.0f ? 1.0f - (f / f2) : (this.q && i == 1) ? 1.0f : 0.0f;
            }
            return 0.0f;
        }
        if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(View view, MotionEvent motionEvent) {
        int i;
        if (!this.r) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            e();
            return false;
        }
        this.p = true;
        this.n = false;
        float x = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.e;
        float a2 = a(x, width, view2.getWidth(), 0);
        float a3 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        zq zqVar = this.c;
        zqVar.c = a2;
        zqVar.d = a3;
        if (!this.q && f()) {
            if (this.f == null) {
                this.f = new nx(5, this);
            }
            this.q = true;
            this.o = true;
            if (this.n || (i = this.j) <= 0) {
                this.f.run();
            } else {
                nx nxVar = this.f;
                long j = i;
                WeakHashMap weakHashMap = qt1.f501a;
                ys1.n(view2, nxVar, j);
            }
            this.n = true;
        }
        return false;
    }

    public final void e() {
        int i = 0;
        if (this.o) {
            this.q = false;
            return;
        }
        zq zqVar = this.c;
        zqVar.getClass();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (currentAnimationTimeMillis - zqVar.e);
        int i3 = zqVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        zqVar.i = i;
        zqVar.h = zqVar.a(currentAnimationTimeMillis);
        zqVar.g = currentAnimationTimeMillis;
    }

    public final boolean f() {
        ListView listView;
        int count;
        zq zqVar = this.c;
        float f = zqVar.d;
        int abs = (int) (f / Math.abs(f));
        Math.abs(zqVar.c);
        if (abs == 0 || (count = (listView = this.s).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i = firstVisiblePosition + childCount;
        if (abs > 0) {
            if (i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (abs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final /* bridge */ /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
        d(view, motionEvent);
        return false;
    }
}
