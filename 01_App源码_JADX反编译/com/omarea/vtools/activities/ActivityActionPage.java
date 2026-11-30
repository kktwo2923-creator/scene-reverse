package com.omarea.vtools.activities;

import a.am1;
import a.aw1;
import a.ex0;
import a.fc0;
import a.fd1;
import a.gu1;
import a.h3;
import a.j71;
import a.k3;
import a.l90;
import a.mz;
import a.nt;
import a.nv1;
import a.p5;
import a.q30;
import a.ta1;
import a.va1;
import a.vp;
import a.w51;
import a.xk1;
import a.za0;
import a.zj;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.PageNode;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityActionPage extends p5 {
    public static final /* synthetic */ ex0[] o;
    public boolean f;
    public PageNode h;
    public j71 k;
    public ArrayList n;
    public final gu1 d = xk1.o(this, R.id.action_page_fab);
    public final ta1 e = new ta1(this, null);
    public final Handler g = new Handler(Looper.getMainLooper());
    public String i = "";
    public final h3 j = new h3(this);
    public final int l = 65400;
    public final int m = 65300;

    static {
        va1 va1Var = new va1(ActivityActionPage.class, "action_page_fab", "getAction_page_fab()Lcom/google/android/material/floatingactionbutton/FloatingActionButton;");
        fd1.f150a.getClass();
        o = new ex0[]{va1Var};
    }

    public static final void p(ActivityActionPage activityActionPage, String str) {
        activityActionPage.g.post(new vp(activityActionPage, 11, str));
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        if (i == this.l) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            j71 j71Var = this.k;
            if (j71Var != null) {
                if (data != null) {
                    try {
                        str = nv1.C(this, data);
                    } catch (Exception unused) {
                        str = null;
                    }
                    j71 j71Var2 = this.k;
                    if (j71Var2 != null) {
                        j71Var2.a(str);
                    }
                } else {
                    j71Var.a(null);
                }
            }
            this.k = null;
        } else if (i == this.m) {
            String stringExtra = (intent == null || i2 != -1) ? null : intent.getStringExtra("file");
            j71 j71Var3 = this.k;
            if (j71Var3 != null) {
                j71Var3.a(stringExtra);
            }
            this.k = null;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        PageNode pageNode;
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.activity_action_page);
        setBackArrow();
        Intent intent = getIntent();
        if (intent.getExtras() != null && (extras = intent.getExtras()) != null && (extras.containsKey("page") || extras.containsKey("shortcutId"))) {
            if (extras.containsKey("page")) {
                pageNode = (PageNode) extras.getSerializable("page");
            } else {
                String str2 = extras.getString("shortcutId");
                xk1.A(str2, "shortcutId");
                pageNode = (PageNode) new w51(this, 0).d(str2);
            }
            if (pageNode != null) {
                if (extras.containsKey("autoRunItemId")) {
                    str = extras.getString("autoRunItemId");
                } else {
                    str = "";
                }
                this.i = str;
                if (pageNode.getActivity().length() > 0 && new w51(this, pageNode.getActivity()).k()) {
                    finish();
                    return;
                }
                if (pageNode.getOnlineHtmlPage().length() > 0) {
                    try {
                        Intent intent2 = new Intent(this, (Class<?>) ActionPageOnline.class);
                        intent2.addFlags(268435456);
                        intent2.putExtra("config", pageNode.getOnlineHtmlPage());
                        startActivity(intent2);
                    } catch (Exception unused) {
                    }
                }
                if (pageNode.getTitle().length() > 0) {
                    setTitle(pageNode.getTitle());
                }
                this.h = pageNode;
            } else {
                Toast.makeText(this, "页面信息无效", 0).show();
                finish();
            }
        }
        PageNode pageNode2 = this.h;
        if (pageNode2 == null) {
            xk1.C1("currentPageConfig");
            throw null;
        }
        if (pageNode2.getPageConfigPath().length() == 0) {
            PageNode pageNode3 = this.h;
            if (pageNode3 == null) {
                xk1.C1("currentPageConfig");
                throw null;
            }
            if (pageNode3.getPageConfigSh().length() == 0) {
                setResult(2);
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (this.n == null) {
            Context applicationContext = getApplicationContext();
            xk1.z(applicationContext, "applicationContext");
            PageNode pageNode = this.h;
            ArrayList<PageMenuOption> arrayList = null;
            if (pageNode == null) {
                xk1.C1("currentPageConfig");
                throw null;
            }
            if (pageNode.getPageMenuOptionsSh().length() > 0) {
                String N = q30.N(applicationContext, pageNode.getPageMenuOptionsSh(), pageNode);
                if (!xk1.g(N, "error")) {
                    xk1.z(N, "result");
                    for (String str : am1.w2(N, new String[]{"\n"}, 0, 6)) {
                        PageMenuOption pageMenuOption = new PageMenuOption(pageNode.getPageConfigPath());
                        if (am1.d2(str, "|")) {
                            List w2 = am1.w2(str, new String[]{"|"}, 0, 6);
                            pageMenuOption.setKey((String) w2.get(0));
                            pageMenuOption.setTitle((String) w2.get(1));
                        } else {
                            pageMenuOption.setKey(str);
                            pageMenuOption.setTitle(str);
                        }
                    }
                }
            } else if (pageNode.getPageMenuOptions() != null) {
                arrayList = pageNode.getPageMenuOptions();
            }
            this.n = arrayList;
        }
        ArrayList arrayList2 = this.n;
        if (arrayList2 != null && menu != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ArrayList arrayList3 = this.n;
                xk1.x(arrayList3);
                Object obj = arrayList3.get(i);
                xk1.z(obj, "menuOptions!![i]");
                PageMenuOption pageMenuOption2 = (PageMenuOption) obj;
                if (pageMenuOption2.isFab()) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) this.d.a(o[0]);
                    floatingActionButton.setVisibility(0);
                    floatingActionButton.setOnClickListener(new zj(this, 13, pageMenuOption2));
                    if (xk1.g(pageMenuOption2.getType(), "file") && pageMenuOption2.getIconPath().length() == 0) {
                        floatingActionButton.setImageDrawable(getDrawable(R.drawable.kr_folder));
                    } else if (pageMenuOption2.getIconPath().length() > 0) {
                        Context context = floatingActionButton.getContext();
                        xk1.z(context, "context");
                        Drawable J = nv1.J(context, pageMenuOption2, false);
                        if (J != null) {
                            floatingActionButton.setImageDrawable(J);
                        } else {
                            floatingActionButton.setImageDrawable(getDrawable(R.drawable.kr_fab));
                        }
                    } else {
                        floatingActionButton.setImageDrawable(getDrawable(R.drawable.kr_fab));
                    }
                } else {
                    menu.add(-1, i, i, pageMenuOption2.getTitle());
                }
            }
        }
        return true;
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        if (isTaskRoot()) {
            p5.excludeFromRecent$default(this, false, 1, null);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return false;
        }
        xk1.x(arrayList);
        Object obj = arrayList.get(menuItem.getItemId());
        xk1.z(obj, "menuOptions!![item.itemId]");
        s((PageMenuOption) obj);
        return true;
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f) {
            return;
        }
        q30.K0(q30.b(za0.b), null, new k3(this, this, null), 3);
    }

    public final boolean q(j71 j71Var) {
        if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 2);
            Toast.makeText(this, getString(R.string.kr_write_external_storage), 1).show();
            return false;
        }
        try {
            int d = j71Var.d();
            int i = this.m;
            if (d == 1) {
                ActivityFileSelector.m.getClass();
                startActivityForResult(fc0.f(this, null), i);
            } else {
                String c = j71Var.c();
                if (c != null && c.length() != 0) {
                    Intent intent = new Intent(this, (Class<?>) ActivityFileSelector.class);
                    intent.putExtra("extension", c);
                    ActivityFileSelector.m.getClass();
                    intent.putExtra("mode", 0);
                    startActivityForResult(intent, i);
                }
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                String b = j71Var.b();
                if (b != null) {
                    intent2.setType(b);
                } else {
                    intent2.setType("*/*");
                }
                intent2.addCategory("android.intent.category.OPENABLE");
                startActivityForResult(intent2, this.l);
            }
            this.k = j71Var;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void r(PageMenuOption pageMenuOption, HashMap hashMap) {
        vp vpVar = new vp(pageMenuOption, 12, this);
        boolean z = getThemeMode().f553a;
        mz mzVar = l90.A0;
        nt ntVar = new nt(5);
        PageNode pageNode = this.h;
        if (pageNode == null) {
            xk1.C1("currentPageConfig");
            throw null;
        }
        String pageHandlerSh = pageNode.getPageHandlerSh();
        mzVar.getClass();
        l90 h = mz.h(pageMenuOption, ntVar, vpVar, pageHandlerSh, hashMap, z);
        h.W(getSupportFragmentManager(), "");
        h.V(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0069, code lost:
    
        finish();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r0.equals("exit") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r0.equals("reload") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (r0.equals("finish") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r0.equals("refresh") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0042, code lost:
    
        recreate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.equals("close") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(PageMenuOption pageMenuOption) {
        String type = pageMenuOption.getType();
        switch (type.hashCode()) {
            case -1274442605:
                break;
            case -934641255:
                break;
            case 3127582:
                break;
            case 3143036:
                if (type.equals("file")) {
                    q(new aw1(pageMenuOption, this));
                    break;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("state", pageMenuOption.getKey());
                hashMap.put("menu_id", pageMenuOption.getKey());
                r(pageMenuOption, hashMap);
                break;
            case 94756344:
                break;
            case 1085444827:
                break;
            default:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("state", pageMenuOption.getKey());
                hashMap2.put("menu_id", pageMenuOption.getKey());
                r(pageMenuOption, hashMap2);
                break;
        }
    }
}
