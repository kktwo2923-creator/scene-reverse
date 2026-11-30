package com.omarea.ui.fps;

import a.am1;
import a.dl1;
import a.ep1;
import a.fp1;
import a.gq1;
import a.h81;
import a.kv;
import a.kx;
import a.lv;
import a.mv;
import a.mz;
import a.q30;
import a.rt;
import a.ud0;
import a.vd0;
import a.xk1;
import a.yo1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ThreadCPUView extends View implements gq1 {
    public static final LruCache t = new LruCache(15);
    public final h81 c;
    public Float d;
    public List e;
    public boolean f;
    public kv g;
    public final mz h;
    public final Paint i;
    public final DashPathEffect j;
    public long k;
    public fp1 l;
    public Map m;
    public int n;
    public List o;
    public Map p;
    public final ArrayList q;
    public final ArrayList r;
    public Bitmap s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadCPUView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        ud0 ud0Var = ud0.c;
        this.e = ud0Var;
        this.h = new mz();
        this.i = new Paint();
        this.j = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.l = new fp1();
        vd0 vd0Var = vd0.c;
        this.m = vd0Var;
        this.o = ud0Var;
        this.p = vd0Var;
        new rt();
        this.q = rt.d();
        this.r = new kx(2).d();
        this.c = new h81(getContext());
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final ArrayList<String[]> getClusters() {
        return this.q;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.r;
    }

    public final long getSessionId() {
        return this.k;
    }

    public final kv getTooltipGroup() {
        return this.g;
    }

    @Override // a.gq1
    public Float getTooltipPosition() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d0, code lost:
    
        if (r5 < 0.0d) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0142, code lost:
    
        if (r5 == null) goto L48;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        double d;
        String str;
        String str2;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.s;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            long j = this.k;
            if (j < 1 || this.f) {
                return;
            }
            this.f = true;
            fp1 fp1Var = this.l;
            q30.K0(q30.b(za0.b), null, new yo1(j, fp1Var.f159a, fp1Var.a(), this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.s;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.d;
        if (f != null) {
            float floatValue = f.floatValue();
            if (this.e.isEmpty() || this.n < 1) {
                return;
            }
            float W = xk1.W(this, 1.0f);
            float f2 = W * 7.5f;
            float f3 = 10.0f * W;
            float f4 = 9.0f * W;
            float f5 = W * 0.0f;
            DashPathEffect dashPathEffect = mv.f389a;
            int e = mv.e(floatValue, f3, f3, getWidth(), this.n);
            if (e < 0 || e >= (i = this.n)) {
                return;
            }
            int i2 = i - 1;
            if (i2 < 1) {
                i2 = 1;
            }
            float width = ((float) ((e / 60.0f) * ((((getWidth() - f3) - f3) * 1.0d) / (i2 / 60.0d)))) + f3;
            Paint paint = this.i;
            mv.d(canvas, width, f5, getHeight() - f4, paint);
            RectF rectF = new RectF(f3, f5, getWidth() - f3, getHeight() - f4);
            Float a2 = lv.a(this);
            if (a2 != null) {
                f5 = a2.floatValue();
            }
            float f6 = f5;
            ep1 ep1Var = (ep1) this.p.get(this.o.get(e));
            if (ep1Var != null) {
                long j2 = ep1Var.e;
                d = j2 > 0 ? (ep1Var.g * 100.0d) / j2 : 0.0d;
            }
            d = 0.0d;
            String[] strArr = new String[6];
            Object[] objArr = new Object[1];
            objArr[0] = Double.valueOf(ep1Var != null ? ep1Var.i : 0.0d);
            String format = String.format("%5.1f%%", Arrays.copyOf(objArr, 1));
            xk1.z(format, "format(format, *args)");
            strArr[0] = "LOAD ".concat(format);
            String format2 = String.format("%5.1f%%", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            xk1.z(format2, "format(format, *args)");
            strArr[1] = "WAIT ".concat(format2);
            strArr[2] = dl1.h("PCNT ", am1.p2(String.valueOf(ep1Var != null ? ep1Var.h : 0L)));
            String str3 = "?";
            if (ep1Var != null) {
                int i3 = ep1Var.d;
                str = i3 == -1 ? "?" : String.valueOf(i3);
            }
            str = "?";
            strArr[3] = dl1.h(" CPU ", am1.p2(str));
            if (ep1Var != null && (str2 = ep1Var.c) != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    str3 = str2;
                }
            }
            strArr[4] = dl1.h("CPUS ", am1.p2(str3));
            this.h.getClass();
            strArr[5] = dl1.h("TIME ", am1.p2(mz.q(e / 60.0d)));
            mv.c(canvas, width, f6, rectF, xk1.E0(strArr), f2, paint, null, 0, 896);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        return lv.b(this, motionEvent, this.g);
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.g;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.g = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        this.d = f;
        invalidate();
    }
}
