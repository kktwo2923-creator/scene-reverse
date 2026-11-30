// sub_322060 at 0x322060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322060()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_3223d8:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_3220f8:
    stack_30 = x6;
    x7 = stack_a0;
    __asm("lsr x8, x7, #0xd");
    x7 &= 0x1fff;
    x9 = x1 + 0x78;
    stack_70 = x9;
    x6 = *(void*)(x9 + (x6 << 3));
    x27 = *(void*)(x6);
    x5 &= 0x1fff;
    stack_28 = x5;
    __asm("cinc x3, x8, ne");
    sub_322570(x6 + (x5 << 7), stack_98, x4);
    if (x1 != 0) {
        stack_50 = x0;
        stack_38 = x1;
        x3 = stack_90;
        __asm("lsl x3, x3, #0x16");
        x3 += (x0 << 13);
        stack_58 = x3;
        x3 = stack_30;
        x4 = stack_70;
        x3 = *(void*)(x4 + (x3 << 3));
        x27 = *(void*)(x3);
        x4 = stack_28;
        x3 += (x4 << 7);
        sub_32dad0(x3, x0, x1);
        x3 = 1;
        sub_32ad80(stack_88, stack_58, stack_38, x3, x3);
        x3 = stack_88;
        x27 = x3 + 0x10000;
        sub_30bda0(*(void*)(x27 + 0x118));
        x3 = stack_88;
        x27 = x3 + 0x10000;
        w4 = *(void*)(x27 + 0x131);
        if (((w4 >> 0) & 1) == 0) {
            x0 = stack_58;
            x2 = x0;
            x4 = stack_38;
            x5 = xzr - (x4 << 13);
            stack_48 = x5;
            w6 = *(uint64_t*)0x6e65b0;
            if (((w6 >> 0) & 1) == 0) {
                x6 += 0xa98;
                while (true) {
                    __asm("ldaxr x7, [x6]");
                    x7 += x5;
                    __asm("stlxr w27, x7, [x6]");
                    if (x27 == 0) break;
                }
            } else {
                x6 += 0xa98;
                __asm("ldaddal x5, x7, [x6]");
                x7 += x5;
            }
            __asm("lsl x1, x4, #0xd");
            sub_312fe0(x2);
            x2 = stack_38;
            __asm("lsl x1, x2, #0xd");
            x0 += 0xa78;
            sub_330740(x0, x1);
            x0 += 0xa80;
            sub_330740(x0, stack_48);
            x0 += 0xdc0;
            x0 = sub_3307c0();
            x27 = *(void*)(x0);
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                x1 = stack_48;
                while (true) {
                    __asm("ldaxr x2, [x0]");
                    x2 += x1;
                    __asm("stlxr w27, x2, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                x1 = stack_48;
                __asm("ldaddal x1, x2, [x0]");
                x2 += x1;
            }
            x1 = x0 + 8;
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = stack_68;
                while (true) {
                    __asm("ldaxr x3, [x1]");
                    x3 += x2;
                    __asm("stlxr w27, x3, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x2 = stack_68;
                __asm("ldaddal x2, x3, [x1]");
                x3 += x2;
            }
            x0 += 0xdc0;
            sub_330890();
            x3 = stack_88;
        }
        x27 = x3 + 0x10000;
        sub_30b8d0(*(void*)(x27 + 0x118));
        x1 = stack_88;
        x27 = x1 + 0x10000;
        x2 = *(void*)(x27 + 0x78);
        x3 = stack_58;
        if (x2 > x3 /* unsigned */) {
            x27 = x1 + 0x10000;
            *(void*)(x27 + 0x78) = x3;
        }
        x2 = stack_38;
        __asm("lsl x3, x2, #0xd");
        stack_60 = x3;
        x3 = stack_30;
        x4 = stack_70;
        x3 = *(void*)(x4 + (x3 << 3));
        x27 = *(void*)(x3);
        x4 = stack_28;
        sub_32d400(x3 + (x4 << 7), stack_50);
        sub_32ad80(stack_88, stack_58, stack_38, 1, xzr);
        x3 = stack_30;
        x4 = stack_70;
        x3 = *(void*)(x4 + (x3 << 3));
        x27 = *(void*)(x3);
        x4 = stack_28;
        x3 += (x4 << 7);
        sub_32d2d0(x3 + 0x40, stack_50, stack_38);
        x3 = stack_88;
        x27 = x3 + 0x10000;
        sub_30bda0(*(void*)(x27 + 0x118));
        x0 = stack_60;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = stack_88;
        x5 = stack_90;
label_322390:
        x2 = 0x100b8;
        sub_322e30(x1 + x2, x5);
        x2 = stack_88;
        x27 = x2 + 0x10000;
        sub_30bda0(*(void*)(x27 + 0x118));
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    stack_90 = x1;
    x27 = *(void*)(x0);
    x1 = *(uint64_t*)0x6e6748;
    __asm("lsr x1, x1, #0xd");
    x27 = x0 + 0x10000;
    sub_30b8d0(*(void*)(x27 + 0x118), x1, x2, x3);
    x1 = stack_88;
    x2 = *(void*)(x1 + 0x60)[0]; x3 = *(void*)(x1 + 0x60)[1];
    x4 = stack_40;
    x5 = 1;
    __asm("csel x4, x5, x4, eq");
    x5 = stack_90;
    if (x5 >= x3 /* unsigned */) {
label_3223d0:
        sub_36bea0();
        goto label_3223d8;
    }
    x6 = *(void*)(x2 + (x5 << 3));
    if (((x6 >> 63) & 1) == 0) {
        __asm("ubfx x6, x6, #0x15, #0x15");
    } else {
        x6 = 0x200000;
    }
    if (x6 < x4 /* unsigned */) {
        goto label_322390;
    } else {
        __asm("lsr x6, x5, #0xd");
        if (x6 >= 0x2000 /* unsigned */) {
            sub_36bea0(0x2000);
            goto label_3223d0;
        } else {
            goto label_3220f8;
        }
    }
}

