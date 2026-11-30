package a;

import android.view.Choreographer;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.ScreenTest;

/* loaded from: classes.dex */
public final /* synthetic */ class na1 implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f407a;
    public final /* synthetic */ Object b;

    public /* synthetic */ na1(int i, Object obj) {
        this.f407a = i;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i;
        na1 na1Var;
        long j2;
        int i2;
        int i3 = this.f407a;
        Object obj = this.b;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((Runnable) obj).run();
                return;
            default:
                ScreenTest screenTest = (ScreenTest) obj;
                int i4 = ScreenTest.A;
                xk1.A(screenTest, "this$0");
                long j3 = screenTest.h;
                si1 si1Var = si1.n;
                na1 na1Var2 = screenTest.z;
                cr0 cr0Var = screenTest.r;
                if (j3 < 0) {
                    if (j < 0) {
                        cr0Var.getClass();
                    } else if (!cr0Var.o) {
                        cr0Var.k = j;
                        cr0Var.l = j;
                        cr0Var.n = 1;
                        cr0Var.o = true;
                        na1Var = na1Var2;
                    }
                    throw new IllegalArgumentException("Invalid start time".toString());
                }
                long j4 = j - j3;
                if (j4 <= 0) {
                    if (screenTest.d == si1Var && screenTest.isShown()) {
                        Choreographer.getInstance().postFrameCallback(na1Var2);
                        return;
                    }
                    return;
                }
                if (cr0Var.o) {
                    long j5 = cr0Var.l;
                    if (j > j5) {
                        long j6 = j - j5;
                        cr0Var.l = j;
                        while (true) {
                            i = cr0Var.d;
                            if (i > 0) {
                                long[] jArr = cr0Var.f84a;
                                int i5 = cr0Var.c;
                                if (jArr[i5 % jArr.length] < j - 1000000000) {
                                    cr0Var.e -= cr0Var.b[i5];
                                    cr0Var.c = (i5 + 1) % jArr.length;
                                    cr0Var.d = i - 1;
                                    na1Var2 = na1Var2;
                                    j4 = j4;
                                }
                            }
                        }
                        long j7 = j4;
                        na1Var = na1Var2;
                        long[] jArr2 = cr0Var.f84a;
                        if (i == jArr2.length) {
                            long[] jArr3 = new long[jArr2.length * 2];
                            long[] jArr4 = new long[cr0Var.b.length * 2];
                            for (int i6 = 0; i6 < i; i6++) {
                                int i7 = cr0Var.c + i6;
                                long[] jArr5 = cr0Var.f84a;
                                int length = i7 % jArr5.length;
                                jArr3[i6] = jArr5[length];
                                jArr4[i6] = cr0Var.b[length];
                            }
                            cr0Var.f84a = jArr3;
                            cr0Var.b = jArr4;
                            cr0Var.c = 0;
                        }
                        int i8 = cr0Var.c;
                        int i9 = cr0Var.d;
                        long[] jArr6 = cr0Var.f84a;
                        int length2 = (i8 + i9) % jArr6.length;
                        jArr6[length2] = j;
                        cr0Var.b[length2] = j6;
                        cr0Var.d = i9 + 1;
                        cr0Var.e += j6;
                        long j8 = (j - cr0Var.k) / 1000000000;
                        int i10 = 120;
                        if (j8 - cr0Var.m > 120) {
                            cr0Var.h = 0;
                            cr0Var.i = 0;
                            cr0Var.j = 0L;
                            cr0Var.m = j8 - 120;
                            cr0Var.n = 0;
                        }
                        while (true) {
                            long j9 = cr0Var.m;
                            if (j9 < j8) {
                                long j10 = j9 + 1;
                                long j11 = (j10 * 1000000000) + cr0Var.k;
                                int i11 = cr0Var.n;
                                int i12 = cr0Var.i;
                                int[] iArr = cr0Var.g;
                                if (i12 == i10) {
                                    long j12 = cr0Var.j;
                                    int i13 = cr0Var.h;
                                    j2 = j8;
                                    cr0Var.j = j12 - iArr[i13];
                                    i2 = 120;
                                    cr0Var.h = (i13 + 1) % 120;
                                    cr0Var.i = i12 - 1;
                                } else {
                                    j2 = j8;
                                    i2 = i10;
                                }
                                int i14 = cr0Var.h;
                                int i15 = cr0Var.i;
                                int i16 = (i14 + i15) % i2;
                                cr0Var.f[i16] = j11;
                                iArr[i16] = i11;
                                cr0Var.i = i15 + 1;
                                cr0Var.j += i11;
                                cr0Var.m = j10;
                                cr0Var.n = 0;
                                i10 = i2;
                                j8 = j2;
                            } else {
                                cr0Var.n++;
                                if (j7 < screenTest.l) {
                                    screenTest.l = j7;
                                }
                                if (j7 > screenTest.m) {
                                    screenTest.m = j7;
                                }
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("Frame times must be increasing".toString());
                screenTest.h = j;
                if (screenTest.i == 0) {
                    screenTest.i = j;
                }
                int i17 = screenTest.j + 1;
                screenTest.j = i17;
                long j13 = j - screenTest.i;
                if (j13 >= 500000000) {
                    screenTest.k = (i17 * 1.0E9f) / j13;
                    screenTest.j = 0;
                    screenTest.i = j;
                    screenTest.l = Long.MAX_VALUE;
                    screenTest.m = 0L;
                }
                screenTest.invalidate();
                if (screenTest.d == si1Var && screenTest.isShown()) {
                    Choreographer.getInstance().postFrameCallback(na1Var);
                    return;
                }
                return;
        }
    }
}
