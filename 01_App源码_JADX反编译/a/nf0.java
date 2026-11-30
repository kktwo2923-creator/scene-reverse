package a;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class nf0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nf0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cc, code lost:
    
        if (r2 > 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        vc1 vc1Var;
        int i4 = this.c;
        Object obj = this.d;
        switch (i4) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                rf0 rf0Var = (rf0) obj;
                int i5 = rf0Var.A;
                ValueAnimator valueAnimator = rf0Var.z;
                if (i5 == 1) {
                    valueAnimator.cancel();
                } else if (i5 != 2) {
                }
                rf0Var.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            case 1:
                aw0 aw0Var = (aw0) obj;
                if (aw0Var.c != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = aw0Var.B;
                    long j2 = j == Long.MIN_VALUE ? 0L : currentTimeMillis - j;
                    androidx.recyclerview.widget.a layoutManager = aw0Var.q.getLayoutManager();
                    if (aw0Var.A == null) {
                        aw0Var.A = new Rect();
                    }
                    layoutManager.n(aw0Var.c.f642a, aw0Var.A);
                    if (layoutManager.o()) {
                        int i6 = (int) (aw0Var.j + aw0Var.h);
                        int paddingLeft = (i6 - aw0Var.A.left) - aw0Var.q.getPaddingLeft();
                        float f = aw0Var.h;
                        if ((f < 0.0f && paddingLeft < 0) || (f > 0.0f && (paddingLeft = ((aw0Var.c.f642a.getWidth() + i6) + aw0Var.A.right) - (aw0Var.q.getWidth() - aw0Var.q.getPaddingRight())) > 0)) {
                            i = paddingLeft;
                            if (layoutManager.p()) {
                                int i7 = (int) (aw0Var.k + aw0Var.i);
                                int paddingTop = (i7 - aw0Var.A.top) - aw0Var.q.getPaddingTop();
                                float f2 = aw0Var.i;
                                if (f2 < 0.0f && paddingTop < 0) {
                                    i2 = paddingTop;
                                } else if (f2 > 0.0f) {
                                    i2 = ((aw0Var.c.f642a.getHeight() + i7) + aw0Var.A.bottom) - (aw0Var.q.getHeight() - aw0Var.q.getPaddingBottom());
                                    break;
                                }
                                if (i != 0) {
                                    yv0 yv0Var = aw0Var.m;
                                    RecyclerView recyclerView = aw0Var.q;
                                    int width = aw0Var.c.f642a.getWidth();
                                    aw0Var.q.getWidth();
                                    i = yv0Var.e(recyclerView, width, i, j2);
                                }
                                i3 = i;
                                if (i2 != 0) {
                                    yv0 yv0Var2 = aw0Var.m;
                                    RecyclerView recyclerView2 = aw0Var.q;
                                    int height = aw0Var.c.f642a.getHeight();
                                    aw0Var.q.getHeight();
                                    i2 = yv0Var2.e(recyclerView2, height, i2, j2);
                                }
                                if (i3 != 0 && i2 == 0) {
                                    aw0Var.B = Long.MIN_VALUE;
                                    break;
                                } else {
                                    if (aw0Var.B == Long.MIN_VALUE) {
                                        aw0Var.B = currentTimeMillis;
                                    }
                                    aw0Var.q.scrollBy(i3, i2);
                                    vc1Var = aw0Var.c;
                                    if (vc1Var != null) {
                                        aw0Var.o(vc1Var);
                                    }
                                    aw0Var.q.removeCallbacks(aw0Var.r);
                                    RecyclerView recyclerView3 = aw0Var.q;
                                    WeakHashMap weakHashMap = qt1.f501a;
                                    ys1.m(recyclerView3, this);
                                    break;
                                }
                            }
                            i2 = 0;
                            if (i != 0) {
                            }
                            i3 = i;
                            if (i2 != 0) {
                            }
                            if (i3 != 0) {
                            }
                            if (aw0Var.B == Long.MIN_VALUE) {
                            }
                            aw0Var.q.scrollBy(i3, i2);
                            vc1Var = aw0Var.c;
                            if (vc1Var != null) {
                            }
                            aw0Var.q.removeCallbacks(aw0Var.r);
                            RecyclerView recyclerView32 = aw0Var.q;
                            WeakHashMap weakHashMap2 = qt1.f501a;
                            ys1.m(recyclerView32, this);
                        }
                    }
                    i = 0;
                    if (layoutManager.p()) {
                    }
                    i2 = 0;
                    if (i != 0) {
                    }
                    i3 = i;
                    if (i2 != 0) {
                    }
                    if (i3 != 0) {
                    }
                    if (aw0Var.B == Long.MIN_VALUE) {
                    }
                    aw0Var.q.scrollBy(i3, i2);
                    vc1Var = aw0Var.c;
                    if (vc1Var != null) {
                    }
                    aw0Var.q.removeCallbacks(aw0Var.r);
                    RecyclerView recyclerView322 = aw0Var.q;
                    WeakHashMap weakHashMap22 = qt1.f501a;
                    ys1.m(recyclerView322, this);
                }
                break;
            default:
                ((StaggeredGridLayoutManager) obj).N0();
                break;
        }
    }
}
