// sub_3437a0 at 0x3437a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3437a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_343a78:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_343864:
    stack_18 = xzr;
    x1 = &sub_343a90;
    x2 = sp + 0x18;
    stack_28[0] = x1; stack_28[1] = x2;
    sub_338090(sp + 0x28);
    x1 = stack_18;
    if (x1 == 0) {
        x0 += 0x5a0;
        sub_30bda0();
        sub_334430("", 0x36);
    }
    x1 = *(uint64_t*)0x6e58a8;
    if (x1 == 0) {
label_3438c8:
        x27 += 0x6d0;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = xzr;
label_3439fc:
        if (x0 >= x2) {
            x0 += 0x5a0;
            sub_30bda0();
            sub_334430("", 0x25);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(void*)(x1 + (x0 << 3));
            x27 = *(void*)(x3);
            x3 = *(void*)(x3 + 0x3578);
            if (x3 == 0) {
label_3439f8:
                x0 += 1;
                goto label_3439fc;
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        x0 = sub_355190();
        x1 = 0x7fffffffffffffff;
        if (x0 < x1) {
            x0 = sub_345240(x0);
            if (x0 == 0) {
label_3439d4:
                x0 += 0x5a0;
                sub_30bda0();
                sub_365130("", 0x19);
                goto label_3439f8;
            } else {
                stack_20 = x0;
                x0 += 0x5a8;
                x0 = sub_30b1f0();
                if (x0 != 0) {
                    x1 = *(uint64_t*)0x6bd5c0;
                    x1 -= 1;
                    *(uint64_t*)0x6bd5c0 = w1;
                }
                if (x0 == 0) {
                    x0 += 0x5a0;
                    sub_30bda0();
                    sub_365130("", 0x19);
                    goto label_3439d4;
                } else {
                    w1 = *(uint64_t*)0x6e55b0;
                    if (((w1 >> 0) & 1) == 0) {
                        x1 = 1;
                        x2 += 0x5f4;
                        while (true) {
                            __asm("ldaxr w3, [x2]");
                            x3 += x1;
                            __asm("stlxr w27, w3, [x2]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x1 = 1;
                        x2 += 0x5f4;
                        __asm("ldaddal w1, w3, [x2]");
                        x3 += x1;
                    }
                    x1 = 1;
                    *(void*)(x0 + 0x114) = w1;
                    x1 = x0 + 0x158;
                    x2 = stack_20;
                    sub_30b390(x1, x1, x2);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            goto label_3438c8;
        }
    }
    stack_40 = x30;
    stack_8 = x29;
    w1 = *(uint64_t*)0x6e55bd;
    if (((w1 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w1 = *(uint64_t*)0x6e55be;
        if (((w1 >> 0) & 1) != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 += 0x61c;
            w1 = *(uint64_t*)0x6e561c;
            if (w1 != 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w1 = *(uint64_t*)0x697346;
                if (((w1 >> 0) & 1) == 0) {
                    w1 = *(uint64_t*)0x6e55ad;
                    if (((w1 >> 0) & 1) == 0) {
                        x0 = xzr;
                    } else {
                        x1 += 0x620;
                        w1 = *(uint64_t*)0x6e5620;
                        if (w1 == 0) {
                            x0 = xzr;
                        } else {
                            x0 = 1;
                        }
                    }
                } else {
                    x0 = xzr;
                }
                x27 += 0x5c0;
                x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                x3 = *(uint64_t*)0x6bd5d4;
                x4 = *(uint64_t*)0x6bd5c8;
                x5 = *(uint64_t*)0x6bd5d8;
                x1 = x5 + x1;
                x1 += x2;
                x1 += x3;
                x1 = x4 - x1;
                if (w0 < w1) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    if (((w1 >> 31) & 1) != 0) {
                        x0 += 0x5a0;
                        sub_30bda0();
                        sub_365130("", 0x1e);
                        goto label_343a78;
                    } else {
                        goto label_343864;
                    }
                }
            }
        }
    }
}

