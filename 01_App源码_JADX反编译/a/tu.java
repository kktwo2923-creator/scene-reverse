package a;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class tu extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu(Class cls, String str, int i) {
        super(cls, str);
        this.f597a = i;
    }

    public final Float a(View view) {
        switch (this.f597a) {
            case 5:
                return Float.valueOf(gv1.f198a.b0(view));
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            default:
                WeakHashMap weakHashMap = qt1.f501a;
                return Float.valueOf(zs1.e(view));
            case 7:
                return Float.valueOf(view.getLayoutParams().width);
            case 8:
                return Float.valueOf(view.getLayoutParams().height);
            case 9:
                WeakHashMap weakHashMap2 = qt1.f501a;
                return Float.valueOf(zs1.f(view));
        }
    }

    public final void b(wu wuVar, PointF pointF) {
        switch (this.f597a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                wuVar.getClass();
                wuVar.f690a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                wuVar.b = round;
                int i = wuVar.f + 1;
                wuVar.f = i;
                if (i == wuVar.g) {
                    gv1.a(wuVar.e, wuVar.f690a, round, wuVar.c, wuVar.d);
                    wuVar.f = 0;
                    wuVar.g = 0;
                    break;
                }
                break;
            default:
                wuVar.getClass();
                wuVar.c = Math.round(pointF.x);
                int round2 = Math.round(pointF.y);
                wuVar.d = round2;
                int i2 = wuVar.g + 1;
                wuVar.g = i2;
                if (wuVar.f == i2) {
                    gv1.a(wuVar.e, wuVar.f690a, wuVar.b, wuVar.c, round2);
                    wuVar.f = 0;
                    wuVar.g = 0;
                    break;
                }
                break;
        }
    }

    public final void c(View view, PointF pointF) {
        switch (this.f597a) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                gv1.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                break;
            case 3:
                gv1.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                break;
            default:
                int round = Math.round(pointF.x);
                int round2 = Math.round(pointF.y);
                gv1.a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
                break;
        }
    }

    public final void d(View view, Float f) {
        switch (this.f597a) {
            case 5:
                gv1.f198a.c0(view, f.floatValue());
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            default:
                WeakHashMap weakHashMap = qt1.f501a;
                zs1.k(view, zs1.f(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
                break;
            case 7:
                view.getLayoutParams().width = f.intValue();
                view.requestLayout();
                break;
            case 8:
                view.getLayoutParams().height = f.intValue();
                view.requestLayout();
                break;
            case 9:
                int intValue = f.intValue();
                int paddingTop = view.getPaddingTop();
                WeakHashMap weakHashMap2 = qt1.f501a;
                zs1.k(view, intValue, paddingTop, zs1.e(view), view.getPaddingBottom());
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f597a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            case 1:
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                break;
            case 3:
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                WeakHashMap weakHashMap = qt1.f501a;
                break;
        }
        return a((View) obj);
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f597a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                b((wu) obj, (PointF) obj2);
                break;
            case 1:
                b((wu) obj, (PointF) obj2);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                c((View) obj, (PointF) obj2);
                break;
            case 3:
                c((View) obj, (PointF) obj2);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                c((View) obj, (PointF) obj2);
                break;
            case 5:
                d((View) obj, (Float) obj2);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                WeakHashMap weakHashMap = qt1.f501a;
                at1.c((View) obj, (Rect) obj2);
                break;
            case 7:
                d((View) obj, (Float) obj2);
                break;
            case 8:
                d((View) obj, (Float) obj2);
                break;
            case 9:
                d((View) obj, (Float) obj2);
                break;
            default:
                d((View) obj, (Float) obj2);
                break;
        }
    }
}
