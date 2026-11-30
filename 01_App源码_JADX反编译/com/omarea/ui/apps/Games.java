package com.omarea.ui.apps;

import a.cb1;
import a.ex0;
import a.fd1;
import a.fq;
import a.ga1;
import a.gu1;
import a.ii;
import a.kh1;
import a.n1;
import a.nv1;
import a.q30;
import a.rs0;
import a.ta1;
import a.va1;
import a.wb1;
import a.ws0;
import a.xk1;
import a.za0;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.apps.Games;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class Games extends LinearLayout {
    public static final /* synthetic */ ex0[] l;
    public final gu1 c;
    public final gu1 d;
    public final gu1 e;
    public final gu1 f;
    public final gu1 g;
    public final gu1 h;
    public final rs0 i;
    public final String j;
    public final ta1 k;

    static {
        va1 va1Var = new va1(Games.class, "fast_share", "getFast_share()Landroid/widget/ImageButton;");
        fd1.f150a.getClass();
        l = new ex0[]{va1Var, new va1(Games.class, "games", "getGames()Landroidx/recyclerview/widget/RecyclerView;"), new va1(Games.class, "lock", "getLock()Landroid/widget/CheckBox;"), new va1(Games.class, "remote_play", "getRemote_play()Landroid/widget/ImageButton;"), new va1(Games.class, "sort", "getSort()Landroid/widget/ImageButton;"), new va1(Games.class, "sort_confirm", "getSort_confirm()Landroid/widget/ImageButton;")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Games(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.c = xk1.p(this, R.id.fast_share);
        this.d = xk1.p(this, R.id.games);
        this.e = xk1.p(this, R.id.lock);
        this.f = xk1.p(this, R.id.remote_play);
        this.g = xk1.p(this, R.id.sort);
        this.h = xk1.p(this, R.id.sort_confirm);
        this.i = new rs0();
        this.j = "sorted_packages";
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.b);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.NavItem)");
        final int i = 1;
        LayoutInflater.from(context).inflate(R.layout.layout_games, (ViewGroup) this, true);
        obtainStyledAttributes.recycle();
        g(null);
        h();
        this.k = new ta1((Activity) context, null);
        final int i2 = 0;
        getSort().setOnClickListener(new View.OnClickListener(this) { // from class: a.ms0
            public final /* synthetic */ Games d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                Games games = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        Games.c(games, view);
                        break;
                    case 1:
                        Games.b(games, view);
                        break;
                    default:
                        Games.d(games, view);
                        break;
                }
            }
        });
        getSort_confirm().setOnClickListener(new View.OnClickListener(this) { // from class: a.ms0
            public final /* synthetic */ Games d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                Games games = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        Games.c(games, view);
                        break;
                    case 1:
                        Games.b(games, view);
                        break;
                    default:
                        Games.d(games, view);
                        break;
                }
            }
        });
        CheckBox lock = getLock();
        fq fqVar = Scene.e;
        lock.setChecked(nv1.t("games_visible", true));
        final int i3 = 2;
        getLock().setOnClickListener(new View.OnClickListener(this) { // from class: a.ms0
            public final /* synthetic */ Games d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                Games games = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        Games.c(games, view);
                        break;
                    case 1:
                        Games.b(games, view);
                        break;
                    default:
                        Games.d(games, view);
                        break;
                }
            }
        });
        getGames().setVisibility(getLock().isChecked() ? 0 : 8);
        getSort().setVisibility(getGames().getVisibility());
        getRemote_play().setOnClickListener(new View.OnClickListener() { // from class: a.ns0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                Context context2 = context;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr = Games.l;
                        xk1.A(context2, "$context");
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("com.fastshare.remoteplay", "com.fastshare.remoteplay.ui.ConnectActivity"));
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            break;
                        } catch (Exception unused) {
                            fq fqVar2 = Scene.e;
                            String string = context2.getString(R.string.fs_remote_play);
                            xk1.z(string, "context.getString(R.string.fs_remote_play)");
                            nv1.Y(string, 0);
                            context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                            return;
                        }
                    default:
                        ex0[] ex0VarArr2 = Games.l;
                        xk1.A(context2, "$context");
                        context2.startActivity(new Intent(context2, (Class<?>) ActivityFastShare.class));
                        break;
                }
            }
        });
        getFast_share().setOnClickListener(new View.OnClickListener() { // from class: a.ns0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                Context context2 = context;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr = Games.l;
                        xk1.A(context2, "$context");
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("com.fastshare.remoteplay", "com.fastshare.remoteplay.ui.ConnectActivity"));
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            break;
                        } catch (Exception unused) {
                            fq fqVar2 = Scene.e;
                            String string = context2.getString(R.string.fs_remote_play);
                            xk1.z(string, "context.getString(R.string.fs_remote_play)");
                            nv1.Y(string, 0);
                            context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                            return;
                        }
                    default:
                        ex0[] ex0VarArr2 = Games.l;
                        xk1.A(context2, "$context");
                        context2.startActivity(new Intent(context2, (Class<?>) ActivityFastShare.class));
                        break;
                }
            }
        });
    }

    public static void a(Games games, AppInfo appInfo) {
        xk1.A(games, "this$0");
        xk1.A(appInfo, "$appInfo");
        Context context = games.getContext();
        xk1.z(context, "context");
        xk1.z(context.getResources().getStringArray(R.array.config_games_blacklist), "context.resources.getStr…y.config_games_blacklist)");
        xk1.x(context.getPackageManager());
        SharedPreferences sharedPreferences = context.getSharedPreferences("games", 0);
        xk1.x(sharedPreferences);
        String packageName = appInfo.getPackageName();
        xk1.A(packageName, "app");
        sharedPreferences.edit().putBoolean(packageName, false).apply();
        ii iiVar = (ii) games.getGames().getAdapter();
        if (iiVar != null) {
            iiVar.g.remove(appInfo);
            iiVar.j.remove(appInfo);
            iiVar.f();
        }
    }

    public static void b(Games games, View view) {
        xk1.A(games, "this$0");
        rs0 rs0Var = games.i;
        rs0Var.f519a = false;
        wb1 adapter = games.getGames().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppGrid2");
        ii iiVar = (ii) adapter;
        StringBuilder sb = new StringBuilder();
        for (AppInfo appInfo : iiVar.l ? iiVar.g : iiVar.j) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(appInfo.getPackageName());
        }
        games.getShortConfig().edit().clear().putString(games.j, sb.toString()).apply();
        iiVar.q(rs0Var.f519a);
        games.getSort().setVisibility(0);
        view.setVisibility(8);
        games.getLock().setVisibility(0);
    }

    public static void c(Games games, View view) {
        xk1.A(games, "this$0");
        games.getSort_confirm().setVisibility(0);
        view.setVisibility(8);
        games.getLock().setVisibility(8);
        rs0 rs0Var = games.i;
        rs0Var.f519a = true;
        wb1 adapter = games.getGames().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppGrid2");
        ((ii) adapter).q(rs0Var.f519a);
    }

    public static void d(Games games, View view) {
        xk1.A(games, "this$0");
        xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
        boolean isChecked = ((CompoundButton) view).isChecked();
        fq fqVar = Scene.e;
        nv1.O("games_visible", isChecked);
        games.getGames().setVisibility(isChecked ? 0 : 8);
        games.getSort().setVisibility(games.getGames().getVisibility());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r0.booleanValue() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(Games games, AppInfo appInfo) {
        games.getClass();
        if (appInfo.enabled.booleanValue()) {
            Boolean bool = appInfo.suspended;
            xk1.z(bool, "appInfo.suspended");
        }
        String packageName = appInfo.getPackageName();
        ga1 ga1Var = kh1.m;
        ga1.v(packageName);
        appInfo.enabled = Boolean.TRUE;
        appInfo.suspended = Boolean.FALSE;
        ii iiVar = (ii) games.getGames().getAdapter();
        if (iiVar != null) {
            iiVar.f();
        }
        kh1 kh1Var = kh1.p;
        if (kh1Var != null) {
            kh1Var.m(appInfo.getPackageName());
        }
        Context context = games.getContext();
        xk1.z(context, "this.context");
        n1 n1Var = new n1(context, 2);
        String packageName2 = appInfo.getPackageName();
        xk1.A(packageName2, "packageName");
        try {
            n1Var.p(n1Var.b.getPackageManager().getLaunchIntentForPackage(packageName2));
        } catch (Exception unused) {
        }
    }

    private final ImageButton getFast_share() {
        return (ImageButton) this.c.a(l[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getGames() {
        return (RecyclerView) this.d.a(l[1]);
    }

    private final CheckBox getLock() {
        return (CheckBox) this.e.a(l[2]);
    }

    private final ImageButton getRemote_play() {
        return (ImageButton) this.f.a(l[3]);
    }

    private final SharedPreferences getShortConfig() {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("apps_sort", 0);
        xk1.z(sharedPreferences, "context.getSharedPrefere…t\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    private final ImageButton getSort() {
        return (ImageButton) this.g.a(l[4]);
    }

    private final ImageButton getSort_confirm() {
        return (ImageButton) this.h.a(l[5]);
    }

    public final void g(Configuration configuration) {
        if (configuration == null) {
            configuration = getResources().getConfiguration();
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.games);
        int i = configuration.orientation == 2 ? 6 : 4;
        a layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).z1(i);
        } else if (recyclerView != null) {
            getContext();
            recyclerView.setLayoutManager(new GridLayoutManager(i));
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.height = xk1.W(this, configuration.orientation == 2 ? 150.0f : 230.0f);
        recyclerView.setLayoutParams(layoutParams);
    }

    public final void h() {
        q30.K0(q30.b(za0.b), null, new ws0(getShortConfig(), this, null), 3);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g(configuration);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (z) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.5f);
        }
    }
}
