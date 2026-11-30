package com.omarea.vtools.activities;

import a.al;
import a.al0;
import a.am1;
import a.bd1;
import a.e8;
import a.ed1;
import a.ex0;
import a.ez;
import a.fc0;
import a.fd1;
import a.ff1;
import a.g8;
import a.gu1;
import a.gz;
import a.ho0;
import a.i8;
import a.j8;
import a.l8;
import a.le1;
import a.lx;
import a.nv1;
import a.p5;
import a.p8;
import a.q8;
import a.r8;
import a.s81;
import a.sd1;
import a.sg0;
import a.va1;
import a.vh;
import a.vp;
import a.w80;
import a.wr0;
import a.ww;
import a.xk1;
import a.y61;
import a.yc1;
import a.ym1;
import a.zc1;
import a.zf0;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurView;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.SearchInput;
import com.omarea.ui.SearchInputEditText;
import com.omarea.ui.TabBarView;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFiles;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityFiles extends p5 implements s81, al0 {
    public static final /* synthetic */ ex0[] C;
    public wr0 B;
    public yc1 y;
    public final gu1 d = xk1.o(this, R.id.top_bar);
    public final gu1 e = xk1.o(this, R.id.bottom_bar);
    public final gu1 f = xk1.o(this, R.id.breadcrumb_bar);
    public final gu1 g = xk1.o(this, R.id.btn_more);
    public final gu1 h = xk1.o(this, R.id.btn_delete);
    public final gu1 i = xk1.o(this, R.id.btn_copy);
    public final gu1 j = xk1.o(this, R.id.btn_move);
    public final gu1 k = xk1.o(this, R.id.btn_favorite);
    public final gu1 l = xk1.o(this, R.id.btn_sort);
    public final gu1 m = xk1.o(this, R.id.file_list_container);
    public final gu1 n = xk1.o(this, R.id.btn_paste);
    public final gu1 o = xk1.o(this, R.id.file_paste_path);
    public final gu1 p = xk1.o(this, R.id.file_paste_preview);
    public final gu1 q = xk1.o(this, R.id.file_paste_summary);
    public final gu1 r = xk1.o(this, R.id.list_files);
    public final gu1 s = xk1.o(this, R.id.search_bar);
    public final gu1 t = xk1.o(this, R.id.tab_bar);
    public final gu1 u = xk1.o(this, R.id.titlebar_buttons);
    public final gu1 v = xk1.o(this, R.id.titlebar_buttons2);
    public final ArrayList w = new ArrayList();
    public int x = -1;
    public final ym1 z = new ym1(new r8(this, 1));
    public final int A = 65401;

    static {
        va1 va1Var = new va1(ActivityFiles.class, "top_bar", "getTop_bar()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        C = new ex0[]{va1Var, new va1(ActivityFiles.class, "bottom_bar", "getBottom_bar()Landroid/widget/FrameLayout;"), new va1(ActivityFiles.class, "breadcrumb_bar", "getBreadcrumb_bar()Lcom/omarea/ui/files/BreadcrumbView;"), new va1(ActivityFiles.class, "btn_more", "getBtn_more()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "btn_delete", "getBtn_delete()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "btn_copy", "getBtn_copy()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "btn_move", "getBtn_move()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "btn_favorite", "getBtn_favorite()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "btn_sort", "getBtn_sort()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "file_list_container", "getFile_list_container()Lcom/omarea/ui/BlurView;"), new va1(ActivityFiles.class, "btn_paste", "getBtn_paste()Landroid/widget/Button;"), new va1(ActivityFiles.class, "file_paste_path", "getFile_paste_path()Landroid/widget/TextView;"), new va1(ActivityFiles.class, "file_paste_preview", "getFile_paste_preview()Landroid/widget/ImageView;"), new va1(ActivityFiles.class, "file_paste_summary", "getFile_paste_summary()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityFiles.class, "list_files", "getList_files()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityFiles.class, "search_bar", "getSearch_bar()Lcom/omarea/ui/SearchInput;"), new va1(ActivityFiles.class, "tab_bar", "getTab_bar()Lcom/omarea/ui/TabBarView;"), new va1(ActivityFiles.class, "titlebar_buttons", "getTitlebar_buttons()Landroid/widget/LinearLayout;"), new va1(ActivityFiles.class, "titlebar_buttons2", "getTitlebar_buttons2()Landroid/widget/LinearLayout;")};
    }

    public static final void p(ActivityFiles activityFiles, int i) {
        if (i < 0) {
            activityFiles.getClass();
            return;
        }
        ArrayList arrayList = activityFiles.w;
        if (i < arrayList.size()) {
            arrayList.remove(i);
            TabBarView B = activityFiles.B();
            if (i < 0) {
                B.getClass();
            } else if (i < B.getTabCount()) {
                B.n.removeViewAt(i);
                int i2 = B.i;
                if (i == i2) {
                    B.i = -1;
                } else if (i < i2) {
                    B.i = i2 - 1;
                }
                B.f();
            }
            if (arrayList.isEmpty()) {
                activityFiles.x = -1;
                activityFiles.C(sg0.f545a);
                return;
            }
            int i3 = activityFiles.x;
            if (i == i3) {
                activityFiles.x = -1;
                activityFiles.H(Math.min(i, xk1.m0(arrayList)));
            } else if (i < i3) {
                activityFiles.x = i3 - 1;
            }
        }
    }

    public static final void q(ActivityFiles activityFiles) {
        activityFiles.u();
        Iterator it = activityFiles.w.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                xk1.A1();
                throw null;
            }
            i8 i8Var = (i8) next;
            if (i == activityFiles.x) {
                i8Var.f238a.w();
                i8Var.c = false;
            } else {
                i8Var.c = true;
            }
            i = i2;
        }
    }

    public final SearchInput A() {
        return (SearchInput) this.s.a(C[15]);
    }

    public final TabBarView B() {
        return (TabBarView) this.t.a(C[16]);
    }

    public final void C(String str) {
        ArrayList arrayList = this.w;
        if (arrayList.size() >= B().getMaxTabs()) {
            return;
        }
        arrayList.add(new i8(this, str));
        final TabBarView B = B();
        String I = I(str);
        if (B.getTabCount() < B.g) {
            final LinearLayout linearLayout = new LinearLayout(B.getContext());
            final int i = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setPadding(B.b(14), 0, B.b(6), 0);
            TypedValue typedValue = new TypedValue();
            final int i2 = 1;
            B.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            Context context = B.getContext();
            int i3 = typedValue.resourceId;
            Object obj = gz.f201a;
            linearLayout.setBackground(ez.b(context, i3));
            TextView textView = new TextView(B.getContext());
            textView.setText(I);
            textView.setTextSize(14.0f);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxWidth(B.b(160));
            textView.setTextColor(B.c(android.R.attr.textColorSecondary));
            ImageView imageView = new ImageView(B.getContext());
            imageView.setImageResource(R.drawable.close_black);
            imageView.setColorFilter(B.c(android.R.attr.textColorSecondary));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int b = B.b(10);
            imageView.setPadding(b, b, b, b);
            linearLayout.addView(textView, B.h == 0 ? new LinearLayout.LayoutParams(-2, -2) : new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(B.b(32), B.b(32));
            layoutParams.setMarginStart(B.b(4));
            linearLayout.addView(imageView, layoutParams);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: a.an1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i;
                    LinearLayout linearLayout2 = linearLayout;
                    TabBarView tabBarView = B;
                    switch (i4) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            int i5 = TabBarView.o;
                            xk1.A(tabBarView, "this$0");
                            xk1.A(linearLayout2, "$tab");
                            wr0 wr0Var = tabBarView.c;
                            if (wr0Var != null) {
                                wr0Var.i(Integer.valueOf(tabBarView.n.indexOfChild(linearLayout2)));
                                break;
                            }
                            break;
                        default:
                            int i6 = TabBarView.o;
                            xk1.A(tabBarView, "this$0");
                            xk1.A(linearLayout2, "$tab");
                            wr0 wr0Var2 = tabBarView.d;
                            if (wr0Var2 != null) {
                                wr0Var2.i(Integer.valueOf(tabBarView.n.indexOfChild(linearLayout2)));
                                break;
                            }
                            break;
                    }
                }
            });
            imageView.setOnClickListener(new View.OnClickListener() { // from class: a.an1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i2;
                    LinearLayout linearLayout2 = linearLayout;
                    TabBarView tabBarView = B;
                    switch (i4) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            int i5 = TabBarView.o;
                            xk1.A(tabBarView, "this$0");
                            xk1.A(linearLayout2, "$tab");
                            wr0 wr0Var = tabBarView.c;
                            if (wr0Var != null) {
                                wr0Var.i(Integer.valueOf(tabBarView.n.indexOfChild(linearLayout2)));
                                break;
                            }
                            break;
                        default:
                            int i6 = TabBarView.o;
                            xk1.A(tabBarView, "this$0");
                            xk1.A(linearLayout2, "$tab");
                            wr0 wr0Var2 = tabBarView.d;
                            if (wr0Var2 != null) {
                                wr0Var2.i(Integer.valueOf(tabBarView.n.indexOfChild(linearLayout2)));
                                break;
                            }
                            break;
                    }
                }
            });
            B.n.addView(linearLayout, B.d());
            B.f();
            B.post(new lx(18, B));
        }
        H(xk1.m0(arrayList));
    }

    public final void D(LinearLayoutManager linearLayoutManager) {
        a layoutManager = z().getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int i = 0;
        int W0 = linearLayoutManager2 != null ? linearLayoutManager2.W0() : 0;
        View childAt = z().getChildAt(0);
        int top = childAt != null ? childAt.getTop() : 0;
        z().setLayoutManager(linearLayoutManager);
        if (linearLayoutManager2 != null) {
            z().post(new g8(linearLayoutManager, W0, top, i));
        }
    }

    public final void E(ff1 ff1Var, boolean z, wr0 wr0Var) {
        if (ff1Var == null) {
            y().setVisibility(8);
            return;
        }
        y().animate().cancel();
        y().setTranslationX(0.0f);
        y().setAlpha(1.0f);
        y().setVisibility(0);
        ex0[] ex0VarArr = C;
        ((TextView) this.o.a(ex0VarArr[11])).setText(getString(z ? R.string.fs_paste_move_one : R.string.fs_paste_copy_one, ff1Var.c));
        ex0 ex0Var = ex0VarArr[12];
        gu1 gu1Var = this.p;
        ((ImageView) gu1Var.a(ex0Var)).setImageResource(ff1Var.f154a ? R.drawable.folder : R.drawable.file);
        new zf0(getContext()).a2(ff1Var, (ImageView) gu1Var.a(ex0VarArr[12]));
        x().setOnClickListener(new vh(this, ff1Var, wr0Var, 9));
    }

    public final void F(final ArrayList arrayList, final boolean z) {
        y().animate().cancel();
        y().setTranslationX(0.0f);
        y().setAlpha(1.0f);
        y().setVisibility(0);
        int size = arrayList.size();
        ex0[] ex0VarArr = C;
        ((TextView) this.o.a(ex0VarArr[11])).setText(getString(z ? R.string.fs_paste_move_multi : R.string.fs_paste_copy_multi, ww.w2(arrayList), Integer.valueOf(size)));
        ((ImageView) this.p.a(ex0VarArr[12])).setImageResource(R.drawable.folder);
        x().setOnClickListener(new View.OnClickListener() { // from class: a.f8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                ex0[] ex0VarArr2 = ActivityFiles.C;
                ActivityFiles activityFiles = ActivityFiles.this;
                xk1.A(activityFiles, "this$0");
                List list = arrayList;
                xk1.A(list, "$files");
                al v = activityFiles.v();
                if (v == null || (str = v.r()) == null) {
                    str = "";
                }
                String str2 = str;
                boolean z2 = z;
                ym1 ym1Var = activityFiles.z;
                if (!z2) {
                    a80 a80Var = (a80) ym1Var.a();
                    a80Var.getClass();
                    int i = w80.f674a;
                    q30.K0(q30.b(za0.b), null, new j70(a80Var, list, str2, nv1.K(a80Var.f17a, null), null), 3);
                    return;
                }
                a80 a80Var2 = (a80) ym1Var.a();
                a80Var2.getClass();
                ed1 ed1Var = new ed1();
                int i2 = w80.f674a;
                ed1Var.c = nv1.K(a80Var2.f17a, null);
                q30.K0(q30.b(za0.b), null, new n70(a80Var2, list, str2, ed1Var, null), 3);
            }
        });
    }

    public final void H(int i) {
        TextView e;
        if (i == this.x || i < 0) {
            return;
        }
        ArrayList arrayList = this.w;
        if (i < arrayList.size()) {
            i8 i8Var = (i8) ww.z2(this.w, this.x);
            if (i8Var != null) {
                a layoutManager = z().getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    View childAt = z().getChildAt(0);
                    i8Var.b = new y61(Integer.valueOf(linearLayoutManager.W0()), Integer.valueOf(childAt != null ? childAt.getTop() : 0));
                }
            }
            this.x = i;
            TabBarView B = B();
            if (i >= 0 && i < B.getTabCount()) {
                B.i = i;
                int tabCount = B.getTabCount();
                for (int i2 = 0; i2 < tabCount; i2++) {
                    View childAt2 = B.n.getChildAt(i2);
                    LinearLayout linearLayout = childAt2 instanceof LinearLayout ? (LinearLayout) childAt2 : null;
                    if (linearLayout != null && (e = TabBarView.e(linearLayout)) != null) {
                        View childAt3 = linearLayout.getChildAt(1);
                        ImageView imageView = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                        if (i2 == B.i) {
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(B.b(18));
                            gradientDrawable.setColor(B.c(android.R.attr.colorBackground));
                            linearLayout.setBackground(gradientDrawable);
                            e.setTextColor(B.c(android.R.attr.textColorPrimary));
                            e.setTypeface(Typeface.DEFAULT_BOLD);
                            if (imageView != null) {
                                imageView.setAlpha(1.0f);
                            }
                        } else {
                            TypedValue typedValue = new TypedValue();
                            B.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                            Context context = B.getContext();
                            int i3 = typedValue.resourceId;
                            Object obj = gz.f201a;
                            linearLayout.setBackground(ez.b(context, i3));
                            e.setTextColor(B.c(android.R.attr.textColorSecondary));
                            e.setTypeface(Typeface.DEFAULT);
                            if (imageView != null) {
                                imageView.setAlpha(0.4f);
                            }
                        }
                    }
                }
                B.post(new le1(i, 3, B));
            }
            Object obj2 = arrayList.get(i);
            xk1.z(obj2, "tabs[index]");
            i8 i8Var2 = (i8) obj2;
            RecyclerView z = z();
            al alVar = i8Var2.f238a;
            z.setAdapter(alVar);
            if (i8Var2.c) {
                i8Var2.c = false;
                alVar.w();
            }
            String r = alVar.r();
            if (r != null) {
                w().setPath(r);
            }
            A().b();
            A().setKeyword(alVar.h);
            y61 y61Var = i8Var2.b;
            if (y61Var != null) {
                z().post(new vp(this, 25, y61Var));
            }
        }
    }

    public final String I(String str) {
        if (xk1.g(str, sg0.f545a)) {
            String string = getString(R.string.fs_external_storage);
            xk1.z(string, "getString(R.string.fs_external_storage)");
            return string;
        }
        if (str.length() > 1) {
            str = am1.F2(str, '/');
        }
        String B2 = am1.B2(str, '/', str);
        return B2.length() == 0 ? "/" : B2;
    }

    @Override // a.p5
    public final void autoLayout(Configuration configuration) {
        super.autoLayout(configuration);
        int i = 0;
        boolean z = (configuration == null ? getResources().getConfiguration() : configuration).orientation == 2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin);
        ex0[] ex0VarArr = C;
        ex0 ex0Var = ex0VarArr[1];
        gu1 gu1Var = this.e;
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) gu1Var.a(ex0Var)).getLayoutParams();
        xk1.y(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = B().getLayoutParams();
        xk1.y(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        ex0 ex0Var2 = ex0VarArr[9];
        gu1 gu1Var2 = this.m;
        ViewGroup.LayoutParams layoutParams5 = ((BlurView) gu1Var2.a(ex0Var2)).getLayoutParams();
        xk1.y(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        ViewGroup.LayoutParams layoutParams7 = w().getLayoutParams();
        xk1.y(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        ex0 ex0Var3 = ex0VarArr[0];
        gu1 gu1Var3 = this.d;
        ViewGroup.LayoutParams layoutParams9 = ((LinearLayout) gu1Var3.a(ex0Var3)).getLayoutParams();
        xk1.y(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        if (z) {
            B().setTabOrientation(1);
            layoutParams10.topMargin = 0;
            layoutParams2.width = t(160);
            layoutParams2.height = -1;
            layoutParams2.addRule(3, R.id.top_bar);
            layoutParams2.addRule(20);
            layoutParams2.addRule(12);
            layoutParams2.setMargins(dimensionPixelSize, t(4), 0, 0);
            layoutParams4.width = -1;
            layoutParams4.height = -1;
            layoutParams6.removeRule(2);
            layoutParams6.addRule(17, R.id.bottom_bar);
            layoutParams6.addRule(12);
            layoutParams8.removeRule(3);
            layoutParams8.leftMargin = t(200);
            layoutParams8.topMargin = t(16);
            layoutParams8.rightMargin = t(176);
        } else {
            B().setTabOrientation(0);
            layoutParams10.topMargin = t(28);
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams2.removeRule(3);
            layoutParams2.removeRule(20);
            layoutParams2.addRule(12);
            layoutParams2.setMargins(dimensionPixelSize, t(4), dimensionPixelSize, 0);
            layoutParams4.width = -1;
            layoutParams4.height = t(44);
            layoutParams6.removeRule(17);
            layoutParams6.removeRule(12);
            layoutParams6.addRule(2, R.id.bottom_bar);
            layoutParams8.addRule(3, R.id.layout_app_bar);
            layoutParams8.leftMargin = t(16);
            layoutParams8.topMargin = 0;
            layoutParams8.rightMargin = t(16);
        }
        ((LinearLayout) gu1Var3.a(ex0VarArr[0])).setLayoutParams(layoutParams10);
        ((FrameLayout) gu1Var.a(ex0VarArr[1])).setLayoutParams(layoutParams2);
        B().setLayoutParams(layoutParams4);
        ((BlurView) gu1Var2.a(ex0VarArr[9])).setLayoutParams(layoutParams6);
        w().setLayoutParams(layoutParams8);
        z().post(new e8(this, i));
    }

    @Override // a.al0
    public final void b(String str, wr0 wr0Var) {
        this.B = wr0Var;
        ActivityFileSelector.m.getClass();
        startActivityForResult(fc0.f(this, str), this.A);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "ev");
        SearchInput A = A();
        A.getClass();
        if (motionEvent.getAction() == 0 && A.i && !A.j) {
            Rect rect = new Rect();
            A.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                A.c();
                SearchInputEditText searchInputEditText = A.l;
                if (searchInputEditText == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText.clearFocus();
                if (A.i) {
                    A.b();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == this.A) {
            String stringExtra = (i2 != -1 || intent == null) ? null : intent.getStringExtra("file");
            wr0 wr0Var = this.B;
            if (wr0Var != null) {
                this.B = null;
                if (stringExtra != null) {
                    wr0Var.i(stringExtra);
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_files);
        setBackArrow();
        r();
        final int i = 2;
        this.y = new yc1(z(), new r8(this, i), new q8(this, i));
        final int i2 = 3;
        B().setOnTabAdded(new r8(this, i2));
        final int i3 = 4;
        B().setOnTabAddLongClicked(new r8(this, i3));
        B().setOnTabSelected(new l8(this, i3));
        final int i4 = 5;
        B().setOnTabClosed(new l8(this, i4));
        C(sg0.f545a);
        ex0[] ex0VarArr = C;
        ex0 ex0Var = ex0VarArr[3];
        gu1 gu1Var = this.g;
        final int i5 = 0;
        ((ImageView) gu1Var.a(ex0Var)).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i6 = 6;
                int i7 = i5;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i6));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) gu1Var.a(ex0VarArr[3])).setOnLongClickListener(new View.OnLongClickListener(this) { // from class: a.d8
            public final /* synthetic */ ActivityFiles b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                String r;
                int i6 = i5;
                ActivityFiles activityFiles = this.b;
                switch (i6) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        activityFiles.s(true);
                        return true;
                    default:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v = activityFiles.v();
                        if (v == null || (r = v.r()) == null) {
                            return false;
                        }
                        ym1 ym1Var = zk0.f770a;
                        String name = new File(r).getName();
                        xk1.z(name, "File(current).name");
                        zk0.b().edit().putString(r, name).apply();
                        fq fqVar = Scene.e;
                        String string = activityFiles.getString(R.string.fs_fav_added);
                        xk1.z(string, "getString(R.string.fs_fav_added)");
                        nv1.Y(string, 0);
                        return true;
                }
            }
        });
        ex0 ex0Var2 = ex0VarArr[7];
        gu1 gu1Var2 = this.k;
        final int i6 = 1;
        ((ImageView) gu1Var2.a(ex0Var2)).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i62 = 6;
                int i7 = i6;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i62));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) gu1Var2.a(ex0VarArr[7])).setOnLongClickListener(new View.OnLongClickListener(this) { // from class: a.d8
            public final /* synthetic */ ActivityFiles b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                String r;
                int i62 = i6;
                ActivityFiles activityFiles = this.b;
                switch (i62) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        activityFiles.s(true);
                        return true;
                    default:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v = activityFiles.v();
                        if (v == null || (r = v.r()) == null) {
                            return false;
                        }
                        ym1 ym1Var = zk0.f770a;
                        String name = new File(r).getName();
                        xk1.z(name, "File(current).name");
                        zk0.b().edit().putString(r, name).apply();
                        fq fqVar = Scene.e;
                        String string = activityFiles.getString(R.string.fs_fav_added);
                        xk1.z(string, "getString(R.string.fs_fav_added)");
                        nv1.Y(string, 0);
                        return true;
                }
            }
        });
        ((ImageView) this.l.a(ex0VarArr[8])).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i62 = 6;
                int i7 = i;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i62));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        A().setOnKeywordChanged(new l8(this, i6));
        A().setOnSubmit(new l8(this, i));
        ((ImageView) this.h.a(ex0VarArr[4])).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i62 = 6;
                int i7 = i2;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i62));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) this.i.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i62 = 6;
                int i7 = i3;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i62));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) this.j.a(ex0VarArr[6])).setOnClickListener(new View.OnClickListener(this) { // from class: a.c8
            public final /* synthetic */ ActivityFiles d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList;
                int i62 = 6;
                int i7 = i4;
                ActivityFiles activityFiles = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var = new t81(activityFiles, view, 0);
                        t81Var.d = activityFiles;
                        t81Var.a(R.menu.file_more);
                        t81Var.b();
                        xk1.C(t81Var);
                        al v = activityFiles.v();
                        if (v != null && v.A) {
                            t81Var.b.findItem(R.id.mode_select).setVisible(false);
                            break;
                        }
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        zk0.a(activityFiles, new l8(activityFiles, i62));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        xk1.z(view, "it");
                        t81 t81Var2 = new t81(activityFiles, view, 0);
                        t81Var2.d = activityFiles;
                        t81Var2.a(R.menu.file_sort);
                        t81Var2.b();
                        xk1.C(t81Var2);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v2 = activityFiles.v();
                        ArrayList<String> arrayList2 = v2 != null ? v2.B : null;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int i8 = w80.f674a;
                            String string = activityFiles.getString(R.string.file_delete_selected);
                            xk1.z(string, "getString(R.string.file_delete_selected)");
                            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                            for (String str : arrayList2) {
                                String substring = str.substring(am1.n2(str, "/", 6) + 1);
                                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                arrayList3.add(substring);
                            }
                            String B2 = ww.B2(arrayList3, "\n", null, null, null, 62);
                            if (B2.length() > 256) {
                                String substring2 = B2.substring(0, 256);
                                xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                B2 = substring2.concat("……");
                            }
                            nv1.j(activityFiles, string, B2, new vp(activityFiles, 24, arrayList2), null);
                            break;
                        } else {
                            fq fqVar = Scene.e;
                            String string2 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string2, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string2, 0);
                            break;
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v3 = activityFiles.v();
                        arrayList = v3 != null ? v3.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.addAll(arrayList);
                            activityFiles.F(arrayList4, false);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar2 = Scene.e;
                            String string3 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string3, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string3, 0);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFiles.C;
                        xk1.A(activityFiles, "this$0");
                        al v4 = activityFiles.v();
                        arrayList = v4 != null ? v4.B : null;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList);
                            activityFiles.F(arrayList5, true);
                            activityFiles.u();
                            break;
                        } else {
                            fq fqVar3 = Scene.e;
                            String string4 = activityFiles.getString(R.string.fs_no_files_selected);
                            xk1.z(string4, "getString(R.string.fs_no_files_selected)");
                            nv1.Y(string4, 0);
                            break;
                        }
                        break;
                }
            }
        });
        w().setOnNavigate(new l8(this, i2));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(this);
        final int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        final int scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity() * 8;
        final bd1 bd1Var = new bd1();
        final bd1 bd1Var2 = new bd1();
        final zc1 zc1Var = new zc1();
        final ed1 ed1Var = new ed1();
        y().setOnTouchListener(new View.OnTouchListener() { // from class: a.h8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                float f;
                float width;
                ex0[] ex0VarArr2 = ActivityFiles.C;
                bd1 bd1Var3 = bd1.this;
                xk1.A(bd1Var3, "$downX");
                bd1 bd1Var4 = bd1Var2;
                xk1.A(bd1Var4, "$downY");
                zc1 zc1Var2 = zc1Var;
                xk1.A(zc1Var2, "$dragging");
                ed1 ed1Var2 = ed1Var;
                xk1.A(ed1Var2, "$velocityTracker");
                ActivityFiles activityFiles = this;
                xk1.A(activityFiles, "this$0");
                int actionMasked = motionEvent.getActionMasked();
                int i7 = 1;
                if (actionMasked == 0) {
                    bd1Var3.c = motionEvent.getRawX();
                    bd1Var4.c = motionEvent.getRawY();
                    zc1Var2.c = false;
                    VelocityTracker obtain = VelocityTracker.obtain();
                    obtain.addMovement(motionEvent);
                    ed1Var2.c = obtain;
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float rawX = motionEvent.getRawX() - bd1Var3.c;
                        float rawY = motionEvent.getRawY() - bd1Var4.c;
                        if (!zc1Var2.c && Math.abs(rawX) > scaledTouchSlop && Math.abs(rawX) > Math.abs(rawY)) {
                            zc1Var2.c = true;
                        }
                        if (zc1Var2.c) {
                            view.setTranslationX(rawX);
                            view.setAlpha(xk1.E(1.0f - (Math.abs(rawX) / view.getWidth()), 0.2f, 1.0f));
                        }
                        VelocityTracker velocityTracker = (VelocityTracker) ed1Var2.c;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                    } else if (actionMasked == 3) {
                        VelocityTracker velocityTracker2 = (VelocityTracker) ed1Var2.c;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        ed1Var2.c = null;
                        view.animate().translationX(0.0f).alpha(1.0f).setDuration(180L).start();
                    }
                } else if (zc1Var2.c) {
                    float rawX2 = motionEvent.getRawX() - bd1Var3.c;
                    VelocityTracker velocityTracker3 = (VelocityTracker) ed1Var2.c;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                        velocityTracker3.computeCurrentVelocity(1000);
                        f = velocityTracker3.getXVelocity();
                    } else {
                        f = 0.0f;
                    }
                    VelocityTracker velocityTracker4 = (VelocityTracker) ed1Var2.c;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                    }
                    ed1Var2.c = null;
                    if (Math.abs(rawX2) > view.getWidth() * 0.35f || Math.abs(f) > scaledMinimumFlingVelocity) {
                        if (rawX2 == 0.0f) {
                            width = view.getWidth() * (f > 0.0f ? 1 : -1);
                        } else {
                            width = (rawX2 > 0.0f ? 1 : -1) * view.getWidth();
                        }
                        view.animate().translationX(width).alpha(0.0f).setDuration(180L).withEndAction(new e8(activityFiles, i7)).start();
                    } else {
                        view.animate().translationX(0.0f).alpha(1.0f).setDuration(180L).start();
                    }
                } else {
                    VelocityTracker velocityTracker5 = (VelocityTracker) ed1Var2.c;
                    if (velocityTracker5 != null) {
                        velocityTracker5.recycle();
                    }
                    ed1Var2.c = null;
                    Rect rect = new Rect();
                    activityFiles.x().getHitRect(rect);
                    if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        activityFiles.x().performClick();
                    }
                }
                return true;
            }
        });
        p5.autoLayout$default(this, null, 1, null);
        getOnBackPressedDispatcher().a(this, new ho0(this, 6));
    }

    @Override // a.s81
    public final boolean onMenuItemClick(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.mode_name) {
            al v = v();
            xk1.x(v);
            v.y(1);
        } else if (itemId == R.id.mode_size) {
            al v2 = v();
            xk1.x(v2);
            v2.y(2);
        } else if (itemId == R.id.mode_time) {
            al v3 = v();
            xk1.x(v3);
            v3.y(3);
        } else if (itemId == R.id.mode_type) {
            al v4 = v();
            xk1.x(v4);
            v4.y(4);
        } else if (itemId == R.id.mode_file || itemId == R.id.mode_folder) {
            s(menuItem.getItemId() == R.id.mode_folder);
        } else if (itemId == R.id.mode_stat) {
            Intent intent = new Intent(this, (Class<?>) ActivityFilesTreemap.class);
            al v5 = v();
            xk1.x(v5);
            intent.putExtra("dir", v5.r());
            startActivity(intent);
        } else if (itemId == R.id.mode_copy_path) {
            al v6 = v();
            xk1.x(v6);
            String r = v6.r();
            if (r == null) {
                r = "";
            }
            Object systemService = getContext().getSystemService("clipboard");
            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(r, r));
            Toast.makeText(getContext(), getContext().getString(R.string.apps_op_copied) + r, 1).show();
        } else if (itemId == R.id.mode_select) {
            al v7 = v();
            if (v7 != null) {
                v7.A = true;
                v7.f();
            }
            ex0[] ex0VarArr = C;
            ((LinearLayout) this.u.a(ex0VarArr[17])).setVisibility(8);
            ((LinearLayout) this.v.a(ex0VarArr[18])).setVisibility(0);
        }
        return onContextItemSelected(menuItem);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_files));
    }

    public final void r() {
        Integer valueOf = Integer.valueOf(z().getWidth());
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        int intValue = (valueOf != null ? valueOf.intValue() : getResources().getDisplayMetrics().widthPixels) / t(240);
        if (intValue < 1) {
            intValue = 1;
        }
        a layoutManager = z().getLayoutManager();
        if (intValue <= 1) {
            if (layoutManager == null || (layoutManager instanceof GridLayoutManager)) {
                D(new LinearLayoutManager(1));
                return;
            }
            return;
        }
        if (!(layoutManager instanceof GridLayoutManager)) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(intValue);
            gridLayoutManager.M = new j8(this, gridLayoutManager);
            D(gridLayoutManager);
        } else {
            GridLayoutManager gridLayoutManager2 = (GridLayoutManager) layoutManager;
            if (gridLayoutManager2.H != intValue) {
                gridLayoutManager2.z1(intValue);
            }
        }
    }

    public final void s(boolean z) {
        sd1 sd1Var = new sd1(".*[\\\\/:*?\"<>|].*");
        int i = w80.f674a;
        String string = z ? getString(R.string.fs_new_folder) : getString(R.string.fs_new_file);
        xk1.z(string, "if (isFolder) {\n        …s_new_file)\n            }");
        String string2 = getString(R.string.fs_input_file_name);
        xk1.z(string2, "getString(R.string.fs_input_file_name)");
        nv1.I(this, string, string2, "", new p8(sd1Var, this, z));
    }

    public final int t(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void u() {
        al v = v();
        if (v != null) {
            v.A = false;
            v.B.clear();
            v.f();
        }
        ex0[] ex0VarArr = C;
        ((LinearLayout) this.u.a(ex0VarArr[17])).setVisibility(0);
        ((LinearLayout) this.v.a(ex0VarArr[18])).setVisibility(8);
    }

    public final al v() {
        i8 i8Var = (i8) ww.z2(this.w, this.x);
        if (i8Var != null) {
            return i8Var.f238a;
        }
        return null;
    }

    public final BreadcrumbView w() {
        return (BreadcrumbView) this.f.a(C[2]);
    }

    public final Button x() {
        return (Button) this.n.a(C[10]);
    }

    public final BlurViewLinearLayout y() {
        return (BlurViewLinearLayout) this.q.a(C[13]);
    }

    public final RecyclerView z() {
        return (RecyclerView) this.r.a(C[14]);
    }
}
