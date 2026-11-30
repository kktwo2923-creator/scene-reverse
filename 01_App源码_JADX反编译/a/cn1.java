package a;

import android.app.Activity;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cn1 {

    /* renamed from: a, reason: collision with root package name */
    public final TabLayout f81a;
    public final Activity b;
    public final int c;
    public final ArrayList d;
    public final ArrayList e;
    public boolean f;
    public final bn1 g;

    public cn1(TabLayout tabLayout, ViewPager viewPager, Activity activity, oo0 oo0Var, int i) {
        xk1.A(activity, "activity");
        this.f81a = tabLayout;
        this.b = activity;
        this.c = i;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = new bn1(this, oo0Var);
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.a(new mn1(1, this));
    }

    public final void a(String str, Drawable drawable, tm0 tm0Var) {
        View inflate = LayoutInflater.from(this.b).inflate(this.c, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.ItemIcon);
        TextView textView = (TextView) inflate.findViewById(R.id.ItemTitle);
        this.e.size();
        textView.setText(str);
        if (this.e.size() != 0) {
            inflate.setAlpha(0.3f);
        }
        imageView.setImageDrawable(drawable);
        this.e.add(inflate);
        this.d.add(tm0Var);
        bn1 bn1Var = this.g;
        synchronized (bn1Var) {
            try {
                DataSetObserver dataSetObserver = bn1Var.b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bn1Var.f574a.notifyChanged();
        this.f = false;
    }
}
