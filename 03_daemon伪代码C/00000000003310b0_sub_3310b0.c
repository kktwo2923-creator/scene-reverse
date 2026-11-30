// sub_3310b0 at 0x3310b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3310b0(int64_t x2)
{
    stack_20 = x30;
    stack_8 = x29;
    stack_14 = wzr;
    if (w2 == 0x72) {
label_3310d0:
        x27 = *(void*)(x1);
        while (true) {
            x3 = x1 + 0x20;
            x4 = *(void*)(x3);
            if (x4 == 1) {
                goto label_331254;
            } else {
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    x5 = 1;
                    while (true) {
                        __asm("ldaxr x27, [x3]");
                        if (x27 != x4) {
                            break;
                        } else {
                            __asm("stlxr w27, x5, [x3]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    x5 = 1;
                    x27 = x4;
                    __asm("casal x27, x5, [x3]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) == 0) {
                    continue;
                } else {
                    goto label_331230;
                }
                break;
            }
            break;
        }
label_33125c:
        x3 = x4;
    } else {
        if (w2 != 0xe9) {
            x3 = xzr;
        } else {
            goto label_3310d0;
        }
    }
    if (w2 == 0x77) {
label_3310ec:
        x27 = *(void*)(x1);
        while (true) {
            x2 = x1 + 0x28;
            x4 = *(void*)(x2);
            if (x4 == 1) {
                goto label_3311cc;
            } else {
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    x5 = 1;
                    while (true) {
                        __asm("ldaxr x27, [x2]");
                        if (x27 != x4) {
                            break;
                        } else {
                            __asm("stlxr w27, x5, [x2]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    x5 = 1;
                    x27 = x4;
                    __asm("casal x27, x5, [x2]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) == 0) {
                    continue;
                } else {
                    goto label_3311a8;
                }
                break;
            }
            break;
        }
label_3311d0:
        x1 = x4;
    } else {
        if (w2 != 0xe9) {
            x1 = xzr;
        } else {
            goto label_3310ec;
        }
    }
    if (x3 != 0) {
        x2 = *(void*)(x0);
        *(void*)(x3 + 0xa0) = x2;
        *(void*)(x0) = x3;
        x2 = *(void*)(x0 + 8);
        x2 += 1;
        *(void*)(x0 + 8) = w2;
    }
    if (x1 != 0) {
        x2 = *(void*)(x0);
        *(void*)(x1 + 0xa0) = x2;
        *(void*)(x0) = x1;
        x1 = *(void*)(x0 + 8);
        x1 += 1;
        *(void*)(x0 + 8) = w1;
    }
    x0 = stack_14;
    return x0;
label_3311a8:
    if (x4 != 2) {
        if (x4 != 0) {
            x1 = stack_14;
            x1 -= 1;
            stack_14 = w1;
        }
    } else {
        x4 = xzr;
    }
    goto label_3311d0;
label_3311cc:
    x4 = xzr;
    goto label_3311d0;
label_331230:
    if (x4 != 2) {
        if (x4 != 0) {
            x3 = stack_14;
            x3 -= 1;
            stack_14 = w3;
        }
    } else {
        x4 = xzr;
    }
    goto label_33125c;
label_331254:
    x5 = 1;
    x4 = xzr;
    goto label_33125c;
}

