// sub_333f30 at 0x333f30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333f30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_334184:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    w4 = *(void*)(x1 + 0x2b);
    if (w4 > 4 /* unsigned */) {
        x4 = x1 + 0x2b;
        x5 = *(void*)(x2 + 0x140);
        w6 = *(void*)(x1 + 0x1c);
        __asm("ubfiz x6, x6, #0x2, #0x20");
        x6 += 0x11;
        w4 = *(void*)(x4 + x6);
        x6 = x4;
        x5 = x6 + x5;
        wzr = w4 + 1;
        __asm("cset x4, eq");
        x4 -= 1;
        x4 = x5 & x4;
    } else {
        x4 = xzr;
    }
    if (x4 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w5 = *(void*)(x1 + 12);
        if (w5 == 0) {
label_334170:
            sub_365130(" memory: %wresolve .kconfig: %wfixing up kfuncs: %wkernel member %s: %wprogram %s not foundperf event close: %wpath cann...", 0x13);
            goto label_334184;
        } else {
            x5 = xzr;
            x6 = xzr;
            while (true) {
                w7 = *(void*)(x4);
                x8 = x7;
                x4 += 1;
                if (w8 < 0x80 /* unsigned */) {
                    goto label_333ff0;
                } else {
                    x7 &= 0x7f;
                    x8 = x5 & 0x1f;
                    __asm("lsl x7, x7, x8");
                    x5 += 7;
                    x6 += x7;
                    if (x5 > 0x1c) break;
                    continue;
                }
            }
label_33415c:
            x0 += 0x60;
            x1 += 0x490;
            sub_364d90();
            goto label_334170;
        }
    }
label_333ff0:
    if (((x5 >> 63) & 1) != 0) {
label_334158:
        sub_3331a0();
        goto label_33415c;
    } else {
        __asm("lsl x7, x8, x5");
        x8 = x3;
        __asm("csel x5, x7, xzr, lo");
        x5 = x6 + x5;
        x3 -= x5;
        w5 = *(void*)(x3);
        if (w5 == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x5 = xzr;
            x6 = xzr;
            while (true) {
                w7 = *(void*)(x4);
                x9 = x7;
                if (w9 < 0x80 /* unsigned */) {
                    goto label_334070;
                } else {
                    x7 &= 0x7f;
                    x9 = x5 & 0x1f;
                    __asm("lsl x7, x7, x9");
                    x5 += 7;
                    x6 += x7;
                    if (x5 <= 0x1c) {
                        x4 += 1;
                        continue;
                    } else {
                        break;
                    }
                }
            }
label_334144:
            x0 += 0x60;
            x1 += 0x490;
            sub_364d90();
            goto label_334158;
        }
    }
label_334070:
    if (((x5 >> 63) & 1) != 0) {
        sub_3331a0();
        goto label_334144;
    } else {
        stack_58 = x0;
        stack_40 = x8;
        stack_38 = x3;
        stack_30 = x1;
        stack_28 = x5;
        __asm("lsl x3, x9, x5");
        stack_24 = w3;
        w3 = *(void*)(x1);
        x4 = *(void*)(x1 + 4);
        x5 = 0x7cd0b7fd;
        w4 *= w5;
        x0 = sub_351f50(x2, x3 ^ x4, x2, x3, x4, x5, w6);
        x2 = stack_30;
        w2 = *(void*)(x2 + 12);
        x2 += x0;
        x3 = stack_58;
        *(void*)(x3 + 0x40) = x2;
        x2 = stack_28;
        w2 = stack_24;
        __asm("csel x2, x2, xzr, lo");
        w4 = stack_20;
        x2 = x4 + x2;
        w4 = *(uint64_t*)0x6e6aa0;
        if (w4 != 0) {
            sub_36bbd0(x0, *(void*)(x3 + 0x48));
            x4 = stack_38;
            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
        } else {
            x4 = stack_38;
        }
        *(void*)(x3 + 0x48) = x4;
        w1 = w2;
        x2 = stack_40;
        x1 = x2 - x1;
        w2 = *(uint64_t*)0x6e6aa0;
        if (w2 != 0) {
            sub_36bbd0(x0, x1, *(void*)(x3 + 0x50));
            *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
        }
        *(void*)(x3 + 0x50) = x1;
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

