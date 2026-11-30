package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class fq1 implements s30 {

    /* renamed from: a, reason: collision with root package name */
    public final Toolbar f160a;
    public int b;
    public final View c;
    public Drawable d;
    public Drawable e;
    public final Drawable f;
    public final boolean g;
    public CharSequence h;
    public final CharSequence i;
    public final CharSequence j;
    public Window.Callback k;
    public boolean l;
    public l2 m;
    public final int n;
    public final Drawable o;

    public fq1(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.n = 0;
        this.f160a = toolbar;
        this.h = toolbar.getTitle();
        this.i = toolbar.getSubtitle();
        this.g = this.h != null;
        this.f = toolbar.getNavigationIcon();
        ql G = ql.G(toolbar.getContext(), null, mb1.f372a, R.attr.actionBarStyle);
        int i = 15;
        this.o = G.l(15);
        if (z) {
            CharSequence A = G.A(27);
            if (!TextUtils.isEmpty(A)) {
                this.g = true;
                this.h = A;
                if ((this.b & 8) != 0) {
                    Toolbar toolbar2 = this.f160a;
                    toolbar2.setTitle(A);
                    if (this.g) {
                        qt1.p(toolbar2.getRootView(), A);
                    }
                }
            }
            CharSequence A2 = G.A(25);
            if (!TextUtils.isEmpty(A2)) {
                this.i = A2;
                if ((this.b & 8) != 0) {
                    toolbar.setSubtitle(A2);
                }
            }
            Drawable l = G.l(20);
            if (l != null) {
                this.e = l;
                c();
            }
            Drawable l2 = G.l(17);
            if (l2 != null) {
                this.d = l2;
                c();
            }
            if (this.f == null && (drawable = this.o) != null) {
                this.f = drawable;
                int i2 = this.b & 4;
                Toolbar toolbar3 = this.f160a;
                if (i2 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(G.o(10, 0));
            int x = G.x(9, 0);
            if (x != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(x, (ViewGroup) toolbar, false);
                View view = this.c;
                if (view != null && (this.b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.c = inflate;
                if (inflate != null && (this.b & 16) != 0) {
                    toolbar.addView(inflate);
                }
                a(this.b | 16);
            }
            int layoutDimension = ((TypedArray) G.e).getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int j = G.j(7, -1);
            int j2 = G.j(3, -1);
            if (j >= 0 || j2 >= 0) {
                int max = Math.max(j, 0);
                int max2 = Math.max(j2, 0);
                toolbar.d();
                toolbar.v.a(max, max2);
            }
            int x2 = G.x(28, 0);
            if (x2 != 0) {
                Context context = toolbar.getContext();
                toolbar.n = x2;
                yo yoVar = toolbar.d;
                if (yoVar != null) {
                    yoVar.setTextAppearance(context, x2);
                }
            }
            int x3 = G.x(26, 0);
            if (x3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.o = x3;
                yo yoVar2 = toolbar.e;
                if (yoVar2 != null) {
                    yoVar2.setTextAppearance(context2, x3);
                }
            }
            int x4 = G.x(22, 0);
            if (x4 != 0) {
                toolbar.setPopupTheme(x4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.o = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.b = i;
        }
        G.K();
        if (R.string.abc_action_bar_up_description != this.n) {
            this.n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i3 = this.n;
                this.j = i3 != 0 ? toolbar.getContext().getString(i3) : null;
                b();
            }
        }
        this.j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new h1(this));
    }

    public final void a(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    b();
                }
                int i3 = this.b & 4;
                Toolbar toolbar = this.f160a;
                if (i3 != 0) {
                    Drawable drawable = this.f;
                    if (drawable == null) {
                        drawable = this.o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                c();
            }
            int i4 = i2 & 8;
            Toolbar toolbar2 = this.f160a;
            if (i4 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.h);
                    toolbar2.setSubtitle(this.i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f160a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.n);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.e;
            if (drawable == null) {
                drawable = this.d;
            }
        } else {
            drawable = this.d;
        }
        this.f160a.setLogo(drawable);
    }
}
