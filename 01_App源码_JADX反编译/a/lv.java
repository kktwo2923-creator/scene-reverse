package a;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class lv {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f360a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();
    public static final WeakHashMap c = new WeakHashMap();
    public static final WeakHashMap d = new WeakHashMap();
    public static final WeakHashMap e = new WeakHashMap();

    public static final Float a(gq1 gq1Var) {
        xk1.A(gq1Var, "<this>");
        return (Float) b.get(gq1Var.getChartView());
    }

    public static final boolean b(gq1 gq1Var, MotionEvent motionEvent, kv kvVar) {
        Runnable runnable;
        xk1.A(gq1Var, "<this>");
        xk1.A(motionEvent, "event");
        View chartView = gq1Var.getChartView();
        int action = motionEvent.getAction();
        WeakHashMap weakHashMap = e;
        WeakHashMap weakHashMap2 = f360a;
        WeakHashMap weakHashMap3 = c;
        WeakHashMap weakHashMap4 = d;
        if (action == 0) {
            weakHashMap2.put(chartView, new y61(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY())));
            weakHashMap3.remove(chartView);
            weakHashMap.put(chartView, Boolean.valueOf(gq1Var.getTooltipPosition() != null));
            Runnable runnable2 = (Runnable) weakHashMap4.remove(chartView);
            if (runnable2 != null) {
                chartView.removeCallbacks(runnable2);
            }
            yc0 yc0Var = new yc0(chartView, gq1Var, kvVar, 7);
            weakHashMap4.put(chartView, yc0Var);
            chartView.postDelayed(yc0Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                y61 y61Var = (y61) weakHashMap2.get(chartView);
                if (y61Var != null) {
                    String str = (String) weakHashMap3.get(chartView);
                    float abs = Math.abs(motionEvent.getX() - ((Number) y61Var.c).floatValue());
                    float abs2 = Math.abs(motionEvent.getY() - ((Number) y61Var.d).floatValue());
                    if (weakHashMap3.get(chartView) == null) {
                        float scaledTouchSlop = ViewConfiguration.get(chartView.getContext()).getScaledTouchSlop();
                        if ((abs > scaledTouchSlop || abs2 > scaledTouchSlop) && (runnable = (Runnable) weakHashMap4.remove(chartView)) != null) {
                            chartView.removeCallbacks(runnable);
                        }
                    }
                    if (str != null) {
                        int hashCode = str.hashCode();
                        if (hashCode != -1984141450) {
                            if (hashCode != 143756103) {
                                if (hashCode == 1387629604 && str.equals("horizontal")) {
                                    if (abs2 > abs + 80.0f) {
                                        weakHashMap3.put(chartView, "vertical");
                                        ViewParent parent = chartView.getParent();
                                        if (parent != null) {
                                            parent.requestDisallowInterceptTouchEvent(false);
                                        }
                                    } else {
                                        ViewParent parent2 = chartView.getParent();
                                        if (parent2 != null) {
                                            parent2.requestDisallowInterceptTouchEvent(true);
                                        }
                                        float E = xk1.E(motionEvent.getX(), 0.0f, chartView.getWidth());
                                        gq1Var.setTooltipPosition(Float.valueOf(E));
                                        c(gq1Var, Float.valueOf(motionEvent.getY()));
                                        if (kvVar != null) {
                                            kvVar.c(gq1Var, Float.valueOf(E));
                                        }
                                    }
                                }
                            } else if (str.equals("longpress")) {
                                ViewParent parent3 = chartView.getParent();
                                if (parent3 != null) {
                                    parent3.requestDisallowInterceptTouchEvent(true);
                                }
                                float E2 = xk1.E(motionEvent.getX(), 0.0f, chartView.getWidth());
                                gq1Var.setTooltipPosition(Float.valueOf(E2));
                                c(gq1Var, Float.valueOf(motionEvent.getY()));
                                if (kvVar != null) {
                                    kvVar.c(gq1Var, Float.valueOf(E2));
                                }
                            }
                        } else if (str.equals("vertical")) {
                            if (abs > abs2 + 80.0f) {
                                weakHashMap3.put(chartView, "horizontal");
                                ViewParent parent4 = chartView.getParent();
                                if (parent4 != null) {
                                    parent4.requestDisallowInterceptTouchEvent(true);
                                }
                                float E3 = xk1.E(motionEvent.getX(), 0.0f, chartView.getWidth());
                                gq1Var.setTooltipPosition(Float.valueOf(E3));
                                c(gq1Var, Float.valueOf(motionEvent.getY()));
                                if (kvVar != null) {
                                    kvVar.c(gq1Var, Float.valueOf(E3));
                                }
                            } else {
                                ViewParent parent5 = chartView.getParent();
                                if (parent5 != null) {
                                    parent5.requestDisallowInterceptTouchEvent(false);
                                }
                            }
                        }
                    }
                    if (abs > abs2 + 12.0f) {
                        weakHashMap3.put(chartView, "horizontal");
                        ViewParent parent6 = chartView.getParent();
                        if (parent6 != null) {
                            parent6.requestDisallowInterceptTouchEvent(true);
                        }
                        float E4 = xk1.E(motionEvent.getX(), 0.0f, chartView.getWidth());
                        gq1Var.setTooltipPosition(Float.valueOf(E4));
                        c(gq1Var, Float.valueOf(motionEvent.getY()));
                        if (kvVar != null) {
                            kvVar.c(gq1Var, Float.valueOf(E4));
                        }
                    } else if (abs2 > abs + 12.0f) {
                        weakHashMap3.put(chartView, "vertical");
                        ViewParent parent7 = chartView.getParent();
                        if (parent7 != null) {
                            parent7.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        Runnable runnable3 = (Runnable) weakHashMap4.remove(chartView);
        if (runnable3 != null) {
            chartView.removeCallbacks(runnable3);
        }
        boolean z = motionEvent.getAction() == 1 && weakHashMap3.get(chartView) == null && xk1.g(weakHashMap.get(chartView), Boolean.TRUE);
        weakHashMap2.remove(chartView);
        weakHashMap3.remove(chartView);
        weakHashMap.remove(chartView);
        ViewParent parent8 = chartView.getParent();
        if (parent8 != null) {
            parent8.requestDisallowInterceptTouchEvent(false);
        }
        if (z) {
            gq1Var.setTooltipPosition(null);
            c(gq1Var, null);
            if (kvVar != null) {
                Iterator it = kvVar.f331a.iterator();
                while (it.hasNext()) {
                    ((gq1) it.next()).setTooltipPosition(null);
                }
            }
        }
        return true;
    }

    public static final void c(gq1 gq1Var, Float f) {
        xk1.A(gq1Var, "<this>");
        View chartView = gq1Var.getChartView();
        WeakHashMap weakHashMap = b;
        if (f != null) {
            weakHashMap.put(chartView, f);
        } else {
            weakHashMap.remove(chartView);
        }
    }
}
