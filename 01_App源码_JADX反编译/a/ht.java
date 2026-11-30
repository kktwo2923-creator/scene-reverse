package a;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.omarea.krscript.model.ShellHandlerBase;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ht {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f221a;
    public int b;
    public boolean c;
    public final Runnable d;
    public final /* synthetic */ pz e;

    public ht(BottomSheetBehavior bottomSheetBehavior) {
        this.f221a = 0;
        this.e = bottomSheetBehavior;
        this.d = new nx(10, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht(BottomSheetBehavior bottomSheetBehavior, int i) {
        this(bottomSheetBehavior);
        this.f221a = 0;
    }

    public ht(SideSheetBehavior sideSheetBehavior) {
        this.f221a = 1;
        this.e = sideSheetBehavior;
        this.d = new lx(5, this);
    }

    public final void a(int i) {
        int i2 = this.f221a;
        Runnable runnable = this.d;
        pz pzVar = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) pzVar;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        View view = (View) bottomSheetBehavior.U.get();
                        WeakHashMap weakHashMap = qt1.f501a;
                        ys1.m(view, runnable);
                        this.c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) pzVar;
                WeakReference weakReference2 = sideSheetBehavior.o;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        View view2 = (View) sideSheetBehavior.o.get();
                        WeakHashMap weakHashMap2 = qt1.f501a;
                        ys1.m(view2, runnable);
                        this.c = true;
                        break;
                    }
                }
                break;
        }
    }
}
