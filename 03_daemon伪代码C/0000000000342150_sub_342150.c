// sub_342150 at 0x342150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_342150()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3422e4:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
label_342288:
    x1 += (x3 << 2);
    __asm("mvn x0, x0");
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w3, [x1]");
            x2 = x3 & x0;
            __asm("stlxr w27, w2, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("mvn x27, x0");
        __asm("ldclral w27, w2, [x1]");
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    stack_30 = w1;
    x27 = *(void*)(x0);
    *(void*)(x0 + 0x1258) = w1;
    x2 = 3;
    *(void*)(x0)[0] = w1; *(void*)(x0)[1] = w2;
    x2 = 0x80;
    x27 = x0 + 0x9b8;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = x2;
    x2 = x0 + 0x9c8;
    x3 = x0 + 0x80;
    x4 = 0x2550;
    x4 = x0 + x4;
    w5 = *(uint64_t*)0x6e6aa0;
    if (w5 != 0) {
        sub_36bbf0(x0, x1, x2, x3, x4, *(void*)(x0 + 0x9b0), *(void*)(x0 + 0x68));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x5;
        *(void*)(x25 + 16)[0] = x3; *(void*)(x25 + 16)[1] = x6;
    }
    stack_28 = x0;
    x1 = 0x20;
    *(void*)(x0 + 0x68)[0] = x3; *(void*)(x0 + 0x68)[1] = xzr;
    sub_330a50(x4, x1, x2);
    x1 = stack_28;
    x2 = *(void*)(x1 + 0x38);
    if (x2 == 0) {
        x0 = stack_30;
        if (w0 != 0) {
            x0 = sub_310300();
            x1 = stack_28;
            *(void*)(x1 + 0x38) = x0;
            x0 = stack_30;
        } else {
            x2 = *(uint64_t*)0x6e6820;
            if (x2 == 0) {
label_3422d0:
                sub_365130("", 15);
                goto label_3422e4;
            } else {
                *(void*)(x1 + 0x38) = x2;
            }
        }
    } else {
        x0 = stack_30;
    }
    x27 += 0x710;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    __asm("sbfx x3, x0, #0x1f, #0x1");
    x3 = x0 + ((uint64_t)x3 >> 27);
    __asm("sbfx x4, x3, #0x5, #0x1b");
    x0 -= (x4 << 5);
    if (((w0 >> 31) & 1) != 0) {
label_3422cc:
        sub_3331a0();
        goto label_3422d0;
    }
    __asm("sbfx x3, x3, #0x5, #0x1b");
    x4 = 1;
    __asm("lsl x0, x4, x0");
    if (x2 <= x3 /* unsigned */) {
label_3422c8:
        sub_36bea0();
        goto label_3422cc;
    }
    x1 += (x3 << 2);
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w4, [x1]");
            x2 = x4 | x0;
            __asm("stlxr w27, w2, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldsetal w0, w2, [x1]");
    }
    x27 += 0x6f0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    if (x2 <= x3 /* unsigned */) {
        sub_36bea0();
        goto label_3422c8;
    }
    goto label_342288;
}

