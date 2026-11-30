// sub_323c20 at 0x323c20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323c20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_323ea8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_323cc8:
    x1 = stack_40;
    x1 = *(void*)(x1 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 -= 1;
    *(void*)(x1 + 0x108) = w2;
    x0 = -1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_40 = x28;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    while (true) {
        x1 += 0xbb4;
        w2 = *(uint64_t*)0x6b9bb4;
        if (((w2 >> 31) & 1) != 0) {
            goto label_323cac;
        } else {
            x3 = x2 + 1;
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x1]");
                    if (w27 != w2) {
                        break;
                    } else {
                        __asm("stlxr w27, w3, [x1]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x4, eq");
            } else {
                __asm("sxtw x27, w2");
                __asm("casal w27, w3, [x1]");
                __asm("cset x4, eq");
            }
            if (((w4 >> 0) & 1) == 0) {
                continue;
            } else {
                goto label_323ca0;
            }
            break;
        }
        break;
    }
label_323cb4:
    stack_28 = w1;
    __asm("cset x1, eq");
    stack_2c = w1;
    if (((w2 >> 31) & 1) == 0) {
        while (true) {
            x0 += 0xd60;
            x0 = sub_323590();
            if (x0 == 0) {
                goto label_323db4;
            } else {
                x2 = x0 + 0x63;
                w2 = *(void*)(x2);
                __asm("ubfx x2, x2, #0x0, #0x8");
                if (w2 == 1) {
                    x0 = sub_323b40(sp + 0x28, x0);
                    stack_30 = x0;
                    if (((w1 >> 0) & 1) == 0) {
                        continue;
                    } else {
                        goto label_323d48;
                    }
                } else {
                    w2 = *(void*)(x0 + 0x58);
                    w3 = stack_28;
                    if (w3 == w2) {
                        continue;
                    } else {
                        x3 += 3;
                        if (w2 != w3) break;
                        continue;
                    }
                }
            }
        }
        sub_365130("", 0x1f);
        goto label_323ea8;
    } else {
        goto label_323cc8;
    }
label_323ca0:
    w1 = *(uint64_t*)0x6d8ea0;
    goto label_323cb4;
label_323cac:
    w1 = *(uint64_t*)0x6d8ea0;
    goto label_323cb4;
label_323d48:
    x2 = *(void*)(x0 + 0x20);
    x0 = sub_324040(sp + 0x30, xzr, x2);
    if (((w0 >> 0) & 1) == 0) {
        x3 = xzr;
    } else {
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 = stack_38;
            x4 += 0xef0;
            while (true) {
                __asm("ldaxr x5, [x4]");
                x5 += x3;
                __asm("stlxr w27, x5, [x4]");
                if (x27 == 0) break;
            }
        } else {
            x3 = stack_38;
            x4 += 0xef0;
            __asm("ldaddal x3, x5, [x4]");
            x5 += x3;
        }
    }
    x4 = xzr;
label_323e14:
    x0 += 0xbb4;
    sub_323760(x0, stack_28, stack_2c, x3, w4);
    w0 = stack_27;
    if (((w0 >> 0) & 1) != 0) {
        x1 = *(uint64_t*)0x6e60d8;
        if (w1 > 0) {
            x0 += 0x3b0;
            sub_3699f0(x0);
        }
        x1 = 1;
        x2 += 0xa58;
        *(uint64_t*)0x6baa58 = w1;
    }
    x1 = stack_40;
    x1 = *(void*)(x1 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 -= 1;
    *(void*)(x1 + 0x108) = w2;
    x0 = stack_38;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    while (true) {
label_323db4:
        x3 += 0xbb4;
        w4 = *(uint64_t*)0x6b9bb4;
        if (((w4 >> 31) & 1) != 0) {
            break;
        } else {
            x5 = x4 | -0x80000000;
            w6 = *(uint64_t*)0x6e55b0;
            if (((w6 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x3]");
                    if (w27 != w4) {
                        break;
                    } else {
                        __asm("stlxr w27, w5, [x3]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x6, eq");
            } else {
                __asm("sxtw x27, w4");
                __asm("casal w27, w5, [x3]");
                __asm("cset x6, eq");
            }
            if (((w6 >> 0) & 1) != 0) break;
            continue;
        }
        break;
    }
    __asm("cset x4, eq");
    x3 = -1;
    goto label_323e14;
}

