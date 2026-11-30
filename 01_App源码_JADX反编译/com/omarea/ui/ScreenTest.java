package com.omarea.ui;

import a.br0;
import a.cr0;
import a.dl1;
import a.hv;
import a.na1;
import a.si1;
import a.xk1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.ScreenTest;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ScreenTest extends View {
    public static final /* synthetic */ int A = 0;
    public final ArrayList c;
    public si1 d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public long h;
    public long i;
    public int j;
    public float k;
    public long l;
    public long m;
    public float n;
    public float o;
    public float p;
    public float q;
    public final cr0 r;
    public final Handler s;
    public Handler t;
    public volatile boolean u;
    public Bitmap v;
    public Bitmap w;
    public final AtomicBoolean x;
    public hv y;
    public final na1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenTest(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        si1 si1Var = si1.n;
        this.c = xk1.h(si1Var, si1.c, si1.d, si1.e, si1.f, si1.g, si1.h, si1.i, si1.j, si1.k, si1.l, si1.m);
        this.d = si1Var;
        this.e = new Paint();
        Paint paint = new Paint(1);
        paint.setTextSize(120.0f);
        this.f = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-16711936);
        paint2.setTextSize(56.0f);
        paint2.setTypeface(Typeface.MONOSPACE);
        this.g = paint2;
        this.h = -1L;
        this.l = Long.MAX_VALUE;
        this.n = 300.0f;
        this.o = 500.0f;
        this.p = 9.0f;
        this.q = 7.0f;
        this.r = new cr0();
        this.s = new Handler(Looper.getMainLooper());
        this.x = new AtomicBoolean(false);
        this.z = new na1(1, this);
    }

    public final float a(int i) {
        float f = i;
        float min = Math.min(0.42f * f, 300.0f * getResources().getDisplayMetrics().density);
        return (f - min) - Math.min(24.0f * getResources().getDisplayMetrics().density, 0.15f * min);
    }

    public final void b() {
        this.h = -1L;
        this.j = 0;
        this.i = 0L;
        this.l = Long.MAX_VALUE;
        this.m = 0L;
        cr0 cr0Var = this.r;
        cr0Var.c = 0;
        cr0Var.d = 0;
        cr0Var.e = 0.0d;
        cr0Var.h = 0;
        cr0Var.i = 0;
        cr0Var.j = 0L;
        cr0Var.m = 0L;
        cr0Var.n = 0;
        cr0Var.o = false;
        cr0Var.k = 0L;
        cr0Var.l = 0L;
        Choreographer choreographer = Choreographer.getInstance();
        na1 na1Var = this.z;
        choreographer.removeFrameCallback(na1Var);
        Choreographer.getInstance().postFrameCallback(na1Var);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.u = true;
        HandlerThread handlerThread = new HandlerThread("chart-render");
        handlerThread.start();
        this.t = new Handler(handlerThread.getLooper());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Looper looper;
        super.onDetachedFromWindow();
        Choreographer.getInstance().removeFrameCallback(this.z);
        this.u = false;
        Handler handler = this.t;
        if (handler != null && (looper = handler.getLooper()) != null) {
            looper.quitSafely();
        }
        this.t = null;
        Bitmap bitmap = this.v;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.v = null;
        Bitmap bitmap2 = this.w;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.w = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Bitmap bitmap;
        double d;
        Display.Mode mode;
        xk1.A(canvas, "canvas");
        this.e.reset();
        switch (this.d.ordinal()) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.e.setColor(-65536);
                break;
            case 1:
                this.e.setColor(-16711936);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                this.e.setColor(-16776961);
                break;
            case 3:
                this.e.setColor(-1);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                this.e.setColor(-16777216);
                break;
            case 5:
                this.e.setColor(-7829368);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                this.e.setColor(Color.argb(255, 40, 40, 40));
                break;
            case 7:
                this.e.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, canvas.getHeight(), new int[]{-1, -16777216}, (float[]) null, Shader.TileMode.CLAMP));
                break;
            case 8:
                this.e.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, canvas.getHeight(), new int[]{-16777216, -1}, (float[]) null, Shader.TileMode.CLAMP));
                break;
            case 9:
                this.e.setShader(new LinearGradient(0.0f, 0.0f, canvas.getWidth(), 0.0f, new int[]{-1, -16777216}, (float[]) null, Shader.TileMode.CLAMP));
                break;
            case 10:
                this.e.setShader(new LinearGradient(0.0f, 0.0f, canvas.getWidth(), 0.0f, new int[]{-16777216, -1}, (float[]) null, Shader.TileMode.CLAMP));
                break;
            case 11:
                this.e.setColor(-16777216);
                break;
        }
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.e);
        if (this.d == si1.n) {
            float f = 40.0f * getResources().getDisplayMetrics().density;
            float f2 = this.n;
            float f3 = this.p;
            float f4 = f2 + f3;
            this.n = f4;
            this.o += this.q;
            if ((f3 < 0.0f && f4 < 140.0f) || (f3 > 0.0f && f4 > canvas.getWidth() - 220)) {
                this.p = -this.p;
            }
            float f5 = this.q;
            if ((f5 < 0.0f && this.o < 400.0f + f) || (f5 > 0.0f && this.o > canvas.getHeight() - 220)) {
                this.q = -this.q;
            }
            canvas.drawText("🐞", this.n, this.o, this.f);
            Display display = getDisplay();
            float refreshRate = (display == null || (mode = display.getMode()) == null) ? 0.0f : mode.getRefreshRate();
            long j = this.l;
            float f6 = j == Long.MAX_VALUE ? 0.0f : j / 1000000.0f;
            canvas.drawText(dl1.m(new Object[]{Float.valueOf(this.k)}, 1, "measured: %.2f Hz", "format(format, *args)"), 60.0f, 120.0f + f, this.g);
            canvas.drawText(dl1.m(new Object[]{Float.valueOf(refreshRate)}, 1, "mode: %.2f Hz", "format(format, *args)"), 60.0f, 190.0f + f, this.g);
            canvas.drawText(dl1.m(new Object[]{Float.valueOf(f6), Float.valueOf(this.m / 1000000.0f)}, 2, "min/max: %.2f / %.2f ms", "format(format, *args)"), 60.0f, f + 260.0f, this.g);
            Bitmap bitmap2 = this.v;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                canvas.drawBitmap(bitmap2, 0.0f, a(canvas.getHeight()), (Paint) null);
            }
            Handler handler = this.t;
            if (!this.u || handler == null) {
                return;
            }
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            if (this.x.compareAndSet(false, true)) {
                final float a2 = a(height);
                int ceil = (int) Math.ceil(height - a2);
                Bitmap bitmap3 = this.w;
                if (bitmap3 == null || bitmap3.getWidth() != width || bitmap3.getHeight() != ceil) {
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    bitmap3 = Bitmap.createBitmap(width, ceil, Bitmap.Config.ARGB_8888);
                }
                this.w = null;
                cr0 cr0Var = this.r;
                int i3 = cr0Var.d;
                long[] jArr = new long[i3];
                long[] jArr2 = new long[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    long[] jArr3 = cr0Var.f84a;
                    int i5 = cr0Var.c;
                    jArr[i4] = jArr3[(i5 + i4) % jArr3.length];
                    long[] jArr4 = cr0Var.b;
                    jArr2[i4] = jArr4[(i5 + i4) % jArr4.length];
                }
                int i6 = cr0Var.i;
                long[] jArr5 = new long[i6];
                int[] iArr = new int[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = (cr0Var.h + i7) % 120;
                    jArr5[i7] = cr0Var.f[i8];
                    iArr[i7] = cr0Var.g[i8];
                }
                long j2 = cr0Var.l;
                int i9 = cr0Var.d;
                if (i9 == 0) {
                    bitmap = bitmap3;
                    i = width;
                    i2 = height;
                    d = 0.0d;
                } else {
                    i = width;
                    i2 = height;
                    bitmap = bitmap3;
                    d = (cr0Var.e / i9) / 1000000.0d;
                }
                int i10 = cr0Var.i;
                final br0 br0Var = new br0(i3, jArr, jArr2, i6, jArr5, iArr, j2, d, i10 == 0 ? 0.0d : cr0Var.j / i10);
                final float f7 = getResources().getDisplayMetrics().density;
                final Bitmap bitmap4 = bitmap;
                final int i11 = i;
                final int i12 = i2;
                handler.post(new Runnable() { // from class: a.ri1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i13 = ScreenTest.A;
                        ScreenTest screenTest = ScreenTest.this;
                        xk1.A(screenTest, "this$0");
                        br0 br0Var2 = br0Var;
                        xk1.A(br0Var2, "$snapshot");
                        if (screenTest.y == null) {
                            screenTest.y = new hv();
                        }
                        hv hvVar = screenTest.y;
                        xk1.x(hvVar);
                        float f8 = i11;
                        float f9 = i12;
                        Bitmap bitmap5 = bitmap4;
                        xk1.A(bitmap5, "bitmap");
                        float f10 = hvVar.r;
                        float f11 = f7;
                        float f12 = a2;
                        if (f8 != f10 || f9 != hvVar.s || f12 != hvVar.t || f11 != hvVar.u) {
                            hvVar.k = -1L;
                            hvVar.l = -1;
                            hvVar.r = f8;
                            hvVar.s = f9;
                            hvVar.t = f12;
                            hvVar.u = f11;
                        }
                        hvVar.v = f11;
                        Canvas canvas2 = hvVar.j;
                        canvas2.setBitmap(bitmap5);
                        canvas2.save();
                        canvas2.translate(0.0f, -f12);
                        float min = Math.min(0.42f * f9, 300.0f * hvVar.v);
                        float min2 = Math.min(24.0f * hvVar.v, 0.15f * min);
                        float f13 = (f9 - min) - min2;
                        Paint paint = hvVar.f223a;
                        paint.setColor(Color.rgb(20, 20, 20));
                        canvas2.drawRect(0.0f, f13, f8, f9, paint);
                        float f14 = 4.0f * hvVar.v;
                        float f15 = f13 + f14;
                        float f16 = (((f9 - min2) - f15) - f14) / 2;
                        hvVar.a(canvas2, br0Var2, f15, f16, false, f8);
                        hvVar.a(canvas2, br0Var2, f15 + f16, f16, true, f8);
                        canvas2.restore();
                        canvas2.setBitmap(null);
                        screenTest.s.post(new vp(screenTest, 8, bitmap5));
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer valueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            return true;
        }
        if (valueOf == null || valueOf.intValue() != 1) {
            return super.onTouchEvent(motionEvent);
        }
        si1 si1Var = this.d;
        ArrayList arrayList = this.c;
        Object obj = arrayList.get((arrayList.indexOf(si1Var) + 1) % arrayList.size());
        xk1.z(obj, "steps[index]");
        si1 si1Var2 = (si1) obj;
        this.d = si1Var2;
        if (si1Var2 == si1.n) {
            b();
        } else {
            Choreographer.getInstance().removeFrameCallback(this.z);
        }
        invalidate();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        xk1.A(view, "changedView");
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            Choreographer.getInstance().removeFrameCallback(this.z);
            return;
        }
        Object obj = this.c.get(0);
        xk1.z(obj, "steps[0]");
        si1 si1Var = (si1) obj;
        this.d = si1Var;
        if (si1Var == si1.n) {
            b();
        }
        invalidate();
    }
}
