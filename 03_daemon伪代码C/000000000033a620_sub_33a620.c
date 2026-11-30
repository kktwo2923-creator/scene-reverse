// sub_33a620 at 0x33a620, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33a620()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_33a9b8:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_33a900:
    x0 += 0x5a0;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, *(uint64_t*)0x6bd6a8);
        *(void*)(x25) = x1;
    }
    *(uint64_t*)0x6bd6a8 = xzr;
    x0 += 0x5a0;
    sub_30bda0();
    x1 = stack_50;
    x2 = *(void*)(x1 + 0x108);
    x3 = x2 - 1;
    *(void*)(x1 + 0x108) = w3;
    if (w2 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    stack_98 = x0;
    stack_68 = x28;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    x2 = stack_68;
    x2 = *(void*)(x2 + 0x30);
    x0 += 0x5a0;
    sub_30b8d0(x0, x1, x2);
    x1 = *(uint64_t*)0x6bd6b0;
    if (w1 != 0) {
label_33a9a4:
        sub_365130("PointWait != 0schedule: spinning with local workruntime: g is running but p is notinvalid timer channel: no capacitytoo ...", 0x22);
        goto label_33a9b8;
    }
    x0 = *(uint64_t*)0x6e5630;
    x0 -= 1;
    *(uint64_t*)0x6bd6b0 = w0;
    w0 = *(uint64_t*)0x6e5aa0;
    if (w0 != 0) {
        x0 = sub_36bbd0(*(uint64_t*)0x6bd6a8);
        x1 = stack_98;
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x0;
    } else {
        x1 = stack_98;
    }
    *(uint64_t*)0x6bd6a8 = x1;
    x27 += 0x6d0;
    x0 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x3 = stack_80;
    x4 = xzr;
    while (true) {
        if (x4 >= x2) {
            break;
        } else {
            x5 = *(void*)(x0 + (x4 << 3));
            if (x3 == x5) {
                x6 = 1;
            } else {
                x27 = *(void*)(x5);
                x6 = 0x3560;
                x5 += x6;
                x6 = 1;
                *(void*)(x5) = w6;
            }
            x4 += 1;
            continue;
        }
        break;
    }
    sub_3446f0();
    x0 = *(uint64_t*)0x6bd5e8;
    while (true) {
        if (x0 == 0) {
            break;
        } else {
            x1 = 0x3560;
            x1 = x0 + x1;
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = 1;
                while (true) {
                    __asm("ldaxr w27, [x1]");
                    if (w27 != w2) {
                        break;
                    } else {
                        __asm("stlxr w27, wzr, [x1]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x3, eq");
            } else {
                x2 = 1;
                __asm("sxtw x27, w2");
                __asm("casal w27, wzr, [x1]");
                __asm("cset x3, eq");
            }
            if (((w3 >> 0) & 1) != 0) {
                x26 = stack_98;
                (*x1)(x0, *(void*)(x26));
                x1 = *(uint64_t*)0x6bd6b0;
                x1 -= 1;
                *(uint64_t*)0x6bd6b0 = w1;
                x0 = stack_60;
                x2 = 1;
            }
            x0 = *(void*)(x0 + 8);
            continue;
        }
        break;
    }
    x1 = *(uint64_t*)0x6bd6b0;
    x0 += 0x5a0;
    sub_30bda0(x0, w1);
    x26 = stack_98;
    (*x1)(stack_80, *(void*)(x26));
    x27 += 0x6d0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_48 = x2;
    stack_78 = x1;
    x0 = xzr;
    while (true) {
        if (x0 >= x2) {
            break;
        } else {
            x3 = *(void*)(x1 + (x0 << 3));
            x27 = *(void*)(x3);
            x4 = 0x3560;
            x4 = x3 + x4;
            w4 = *(void*)(x4);
            if (w4 == 1) {
                stack_40 = x0;
                stack_58 = x3;
                sub_344330(x3);
                if (((w4 >> 0) & 1) != 0) {
                    stack_38 = w3;
                    x5 = x3 | 0x1000;
                    sub_344550(x0, x1, x2, x3, xzr, w5);
                    sub_338e20(stack_70, stack_34, stack_38);
                    sub_33c0c0(stack_58);
                }
                x0 = stack_40;
                x1 = stack_78;
                x2 = stack_48;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x2 = stack_3c;
    if (w2 > 0) {
        while (true) {
            x0 += 0x6b8;
            x0 = sub_30b680(x0, 0x186a0);
            if (((w0 >> 0) & 1) == 0) {
                sub_3446f0();
                continue;
            } else {
                break;
            }
            break;
        }
        *(uint64_t*)0x6bd6b8 = xzr;
    }
    x2 = *(uint64_t*)0x6bd6b0;
    if (w2 != 0) {
label_33a994:
        sub_365130("", 0x12);
        goto label_33a9a4;
    }
    x27 += 0x6d0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    while (true) {
        if (x0 >= x3) {
            break;
        } else {
            x4 = *(void*)(x2 + (x0 << 3));
            x27 = *(void*)(x4);
            w4 = *(void*)(x4 + 0x3560);
            if (w4 == 0) {
                x0 += 1;
                continue;
            } else {
                goto label_33a8fc;
            }
        }
        break;
    }
    goto label_33a900;
    sub_365130("", 0x1a);
    goto label_33a994;
}

