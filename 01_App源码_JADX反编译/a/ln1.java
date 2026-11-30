package a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ln1 extends LinearLayout {
    public static final /* synthetic */ int n = 0;
    public in1 c;
    public TextView d;
    public ImageView e;
    public View f;
    public jr g;
    public View h;
    public TextView i;
    public ImageView j;
    public Drawable k;
    public int l;
    public final /* synthetic */ TabLayout m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln1(TabLayout tabLayout, Context context) {
        super(context);
        this.m = tabLayout;
        this.l = 2;
        f(context);
        int i = tabLayout.g;
        WeakHashMap weakHashMap = qt1.f501a;
        zs1.k(this, i, tabLayout.h, tabLayout.i, tabLayout.j);
        setGravity(17);
        setOrientation(!tabLayout.F ? 1 : 0);
        setClickable(true);
        gt1.d(this, o81.b(getContext(), 1002));
    }

    private jr getBadge() {
        return this.g;
    }

    private jr getOrCreateBadge() {
        if (this.g == null) {
            this.g = new jr(getContext());
        }
        c();
        jr jrVar = this.g;
        if (jrVar != null) {
            return jrVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a(View view) {
        if (this.g == null || view == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        jr jrVar = this.g;
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        jrVar.setBounds(rect);
        jrVar.e(view, null);
        WeakReference weakReference = jrVar.o;
        if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
            WeakReference weakReference2 = jrVar.o;
            (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(jrVar);
        } else {
            view.getOverlay().add(jrVar);
        }
        this.f = view;
    }

    public final void b() {
        if (this.g != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f;
            if (view != null) {
                jr jrVar = this.g;
                if (jrVar != null) {
                    WeakReference weakReference = jrVar.o;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = jrVar.o;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                    } else {
                        view.getOverlay().remove(jrVar);
                    }
                }
                this.f = null;
            }
        }
    }

    public final void c() {
        in1 in1Var;
        if (this.g != null) {
            if (this.h != null) {
                b();
                return;
            }
            ImageView imageView = this.e;
            if (imageView != null && (in1Var = this.c) != null && in1Var.f251a != null) {
                if (this.f == imageView) {
                    d(imageView);
                    return;
                } else {
                    b();
                    a(this.e);
                    return;
                }
            }
            TextView textView = this.d;
            if (textView == null || this.c == null) {
                b();
            } else if (this.f == textView) {
                d(textView);
            } else {
                b();
                a(this.d);
            }
        }
    }

    public final void d(View view) {
        jr jrVar = this.g;
        if (jrVar == null || view != this.f) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        jrVar.setBounds(rect);
        jrVar.e(view, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(drawableState)) {
            invalidate();
            this.m.invalidate();
        }
    }

    public final void e() {
        boolean z;
        g();
        in1 in1Var = this.c;
        if (in1Var != null) {
            TabLayout tabLayout = in1Var.f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            if (selectedTabPosition != -1 && selectedTabPosition == in1Var.d) {
                z = true;
                setSelected(z);
            }
        }
        z = false;
        setSelected(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.graphics.drawable.RippleDrawable] */
    public final void f(Context context) {
        TabLayout tabLayout = this.m;
        int i = tabLayout.v;
        if (i != 0) {
            Drawable V = q30.V(context, i);
            this.k = V;
            if (V != null && V.isStateful()) {
                this.k.setState(getDrawableState());
            }
        } else {
            this.k = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        if (tabLayout.p != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = tabLayout.p;
            int a2 = we1.a(colorStateList, we1.c);
            int[] iArr = we1.b;
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{we1.d, iArr, StateSet.NOTHING}, new int[]{a2, we1.a(colorStateList, iArr), we1.a(colorStateList, we1.f676a)});
            boolean z = tabLayout.J;
            if (z) {
                gradientDrawable = null;
            }
            gradientDrawable = new RippleDrawable(colorStateList2, gradientDrawable, z ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.q(this, gradientDrawable);
        tabLayout.invalidate();
    }

    public final void g() {
        int i;
        ViewParent parent;
        in1 in1Var = this.c;
        View view = in1Var != null ? in1Var.e : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.h;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.h);
                }
                addView(view);
            }
            this.h = view;
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.e.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.i = textView2;
            if (textView2 != null) {
                this.l = ko1.b(textView2);
            }
            this.j = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.h;
            if (view3 != null) {
                removeView(view3);
                this.h = null;
            }
            this.i = null;
            this.j = null;
        }
        if (this.h == null) {
            if (this.e == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.omarea.vtools.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.e = imageView2;
                addView(imageView2, 0);
            }
            if (this.d == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.omarea.vtools.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.d = textView3;
                addView(textView3);
                this.l = ko1.b(this.d);
            }
            TextView textView4 = this.d;
            TabLayout tabLayout = this.m;
            textView4.setTextAppearance(tabLayout.k);
            if (!isSelected() || (i = tabLayout.m) == -1) {
                this.d.setTextAppearance(tabLayout.l);
            } else {
                this.d.setTextAppearance(i);
            }
            ColorStateList colorStateList = tabLayout.n;
            if (colorStateList != null) {
                this.d.setTextColor(colorStateList);
            }
            h(this.d, this.e, true);
            c();
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new kn1(this, imageView3));
            }
            TextView textView5 = this.d;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new kn1(this, textView5));
            }
        } else {
            TextView textView6 = this.i;
            if (textView6 != null || this.j != null) {
                h(textView6, this.j, false);
            }
        }
        if (in1Var == null || TextUtils.isEmpty(in1Var.c)) {
            return;
        }
        setContentDescription(in1Var.c);
    }

    public int getContentHeight() {
        View[] viewArr = {this.d, this.e, this.h};
        int i = 0;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                i2 = z ? Math.min(i2, view.getTop()) : view.getTop();
                i = z ? Math.max(i, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return i - i2;
    }

    public int getContentWidth() {
        View[] viewArr = {this.d, this.e, this.h};
        int i = 0;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                i = z ? Math.max(i, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return i - i2;
    }

    public in1 getTab() {
        return this.c;
    }

    public final void h(TextView textView, ImageView imageView, boolean z) {
        Drawable drawable;
        in1 in1Var = this.c;
        Drawable mutate = (in1Var == null || (drawable = in1Var.f251a) == null) ? null : drawable.mutate();
        TabLayout tabLayout = this.m;
        if (mutate != null) {
            ib0.h(mutate, tabLayout.o);
            PorterDuff.Mode mode = tabLayout.s;
            if (mode != null) {
                ib0.i(mutate, mode);
            }
        }
        in1 in1Var2 = this.c;
        CharSequence charSequence = in1Var2 != null ? in1Var2.b : null;
        if (imageView != null) {
            if (mutate != null) {
                imageView.setImageDrawable(mutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (z3) {
                this.c.getClass();
            } else {
                z2 = false;
            }
            textView.setText(z3 ? charSequence : null);
            textView.setVisibility(z2 ? 0 : 8);
            if (z3) {
                setVisibility(0);
            }
        } else {
            z2 = false;
        }
        if (z && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int M = (z2 && imageView.getVisibility() == 0) ? (int) q30.M(getContext(), 8) : 0;
            if (tabLayout.F) {
                if (M != f11.b(marginLayoutParams)) {
                    f11.g(marginLayoutParams, M);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (M != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = M;
                f11.g(marginLayoutParams, 0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        in1 in1Var3 = this.c;
        CharSequence charSequence2 = in1Var3 != null ? in1Var3.c : null;
        if (!z3) {
            charSequence = charSequence2;
        }
        hq1.a(this, charSequence);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        jr jrVar = this.g;
        if (jrVar != null && jrVar.isVisible()) {
            CharSequence contentDescription = getContentDescription();
            StringBuilder sb = new StringBuilder();
            sb.append((Object) contentDescription);
            sb.append(", ");
            jr jrVar2 = this.g;
            Object obj = null;
            if (jrVar2.isVisible()) {
                lr lrVar = jrVar2.g;
                boolean a2 = lrVar.a();
                kr krVar = lrVar.b;
                if (!a2) {
                    obj = krVar.o;
                } else if (krVar.p != 0 && (context = (Context) jrVar2.c.get()) != null) {
                    int c = jrVar2.c();
                    int i = jrVar2.j;
                    obj = c <= i ? context.getResources().getQuantityString(krVar.p, jrVar2.c(), Integer.valueOf(jrVar2.c())) : context.getString(krVar.q, Integer.valueOf(i));
                }
            }
            sb.append(obj);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, this.c.d, 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) g0.g.f167a);
        }
        h0.a(accessibilityNodeInfo).putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.omarea.vtools.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        TabLayout tabLayout = this.m;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(tabLayout.w, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.d != null) {
            float f = tabLayout.t;
            int i3 = this.l;
            ImageView imageView = this.e;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.d;
                if (textView != null && textView.getLineCount() > 1) {
                    f = tabLayout.u;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.d.getTextSize();
            int lineCount = this.d.getLineCount();
            int b = ko1.b(this.d);
            if (f != textSize || (b >= 0 && i3 != b)) {
                if (tabLayout.E == 1 && f > textSize && lineCount == 1) {
                    Layout layout = this.d.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.d.setTextSize(0, f);
                this.d.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean performClick = super.performClick();
        if (this.c == null) {
            return performClick;
        }
        if (!performClick) {
            playSoundEffect(0);
        }
        in1 in1Var = this.c;
        TabLayout tabLayout = in1Var.f;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.h(in1Var, true);
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.d;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.h;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(in1 in1Var) {
        if (in1Var != this.c) {
            this.c = in1Var;
            e();
        }
    }
}
