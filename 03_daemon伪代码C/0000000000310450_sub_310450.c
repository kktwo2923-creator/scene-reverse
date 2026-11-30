// sub_310450 at 0x310450, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310450()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3106f0:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_31062c:
    stack_30 = x0;
    w3 = *(uint64_t*)0x6d9ea0;
    x3 += 3;
    *(void*)(x0 + 0x58) = w3;
    w3 = *(void*)(x0 + 0x60);
    *(void*)(x0 + 0x66) = w3;
    w3 = *(void*)(x0 + 0x60);
    x4 = *(void*)(x0 + 0x68);
    x5 = *(void*)(x0 + 0x20);
    __asm("lsl x5, x5, #0xd");
    x3 = stack_58;
    x0 += 0x960;
    sub_320c20(x0, x4 * x3, *(void*)(x3 + 16));
    x3 = stack_58;
    *(void*)(x3 + 16) = xzr;
    x3 = stack_38;
    x4 = stack_30;
    x5 = stack_40;
    *(void*)(x5 + (x3 << 3)) = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("ubfx x2, x1, #0x0, #0x8");
    if (x2 >= 0x88 /* unsigned */) {
label_3106e4:
        sub_36bea0(0x88);
        goto label_3106f0;
    }
    x3 = x0 + 0x30;
    x4 = *(void*)(x3 + (x2 << 3));
    w5 = *(void*)(x4 + 0x60);
    w6 = *(void*)(x4 + 0x32);
    if (w5 != w6) {
label_3106d4:
        sub_365130("", 0x28);
        goto label_3106e4;
    }
    __asm("ubfx x5, x1, #0x0, #0x8");
    if (w5 == 5) {
        x6 = x0 + 0x470;
        *(void*)(x6 + (x2 << 3)) = xzr;
    }
    x6 = x0 + 0x470;
    x6 = *(void*)(x6 + (x2 << 3));
    if (x6 != 0) {
label_3106c4:
        sub_365130("", 0x44);
        goto label_3106d4;
    }
    stack_58 = x0;
    stack_40 = x3;
    stack_38 = x2;
    x6 += 0xae0;
    if (x4 != x6) {
        w6 = *(void*)(x4 + 0x58);
        w7 = *(uint64_t*)0x6d9ea0;
        x7 += 3;
        if (w6 != w7) {
label_3106b4:
            sub_365130("lobals:bytes/gc/heap/frees:objectsscanstack - bad statusheadTailIndex overflowruntime.main not on m0set_crosscall2 missi...", 0x16);
            goto label_3106c4;
        } else {
            stack_60 = w1;
            stack_30 = x4;
            x3 += 0x40;
            sub_311100(x3 + (x2 << 8), x4, x2, x3, x4, w5);
            x0 += 0xdc0;
            x0 = sub_3307c0();
            x27 = *(void*)(x0);
            x2 = stack_30;
            w3 = *(void*)(x2 + 0x60);
            w4 = *(void*)(x2 + 0x66);
            x5 = x0 + 0x40;
            w6 = stack_60;
            __asm("ubfx x6, x6, #0x1, #0x7");
            __asm("sxtb x6, w6");
            x3 -= x4;
            x4 = x5 + (x6 << 3);
            w5 = *(uint64_t*)0x6e65b0;
            w6 = stack_24;
            if (((w5 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x1, [x4]");
                    x1 += x3;
                    __asm("stlxr w27, x1, [x4]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x3, x1, [x4]");
                x1 += x3;
            }
            stack_28 = x3;
            if (!(/* Ne */ flags)) {
                x1 = x0 + 0x28;
                x4 = stack_58;
                x5 = *(void*)(x4 + 0x28);
                w6 = *(uint64_t*)0x6e65b0;
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x6, [x1]");
                        x6 += x5;
                        __asm("stlxr w27, x6, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldaddal x5, x6, [x1]");
                    x6 += x5;
                }
                *(void*)(x4 + 0x28) = xzr;
            }
            x0 += 0xdc0;
            sub_330890();
            x1 = stack_30;
            x2 = *(void*)(x1 + 0x68);
            x3 = stack_28;
            x2 = x3 * x2;
            w3 = *(uint64_t*)0x6e65b0;
            if (((w3 >> 0) & 1) == 0) {
                x3 += 0xa88;
                while (true) {
                    __asm("ldaxr x4, [x3]");
                    x4 += x2;
                    __asm("stlxr w27, x4, [x3]");
                    if (x27 == 0) break;
                }
            } else {
                x3 += 0xa88;
                __asm("ldaddal x2, x4, [x3]");
                x4 += x2;
            }
            *(void*)(x1 + 0x66) = wzr;
            x2 = stack_38;
        }
    }
    x1 += 0x40;
    x0 = sub_310c40(x1 + (x2 << 8));
    if (x0 == 0) {
label_3106a4:
        sub_365130("", 13);
        goto label_3106b4;
    }
    w3 = *(void*)(x0 + 0x60);
    w4 = *(void*)(x0 + 0x32);
    if (w4 == w3) {
        sub_365130("rees:objectsscanstack - bad statusheadTailIndex overflowruntime.main not on m0set_crosscall2 missingbad g->status in rea...", 0x16);
        goto label_3106a4;
    }
    goto label_31062c;
}

